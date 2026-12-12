package org.genspectrum.lapis.rhydb

import org.genspectrum.lapis.config.RhyDbVersion
import org.genspectrum.lapis.logging.RequestIdContext
import org.genspectrum.lapis.request.Order
import org.genspectrum.lapis.request.OrderByField
import org.genspectrum.lapis.request.OrderBySpec
import org.genspectrum.lapis.request.SequencePositionField
import org.genspectrum.lapis.request.toOrderBySpec
import org.genspectrum.lapis.response.AggregationData
import org.genspectrum.lapis.response.DetailsData
import org.genspectrum.lapis.response.InsertionData
import org.genspectrum.lapis.response.MostCommonAncestorData
import org.genspectrum.lapis.response.MutationData
import org.genspectrum.lapis.response.PhyloSubtreeData
import org.genspectrum.lapis.response.SequenceData
import org.genspectrum.lapis.scheduler.DataVersionCacheInvalidator
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.containsInAnyOrder
import org.hamcrest.Matchers.containsString
import org.hamcrest.Matchers.equalTo
import org.hamcrest.Matchers.hasSize
import org.hamcrest.Matchers.`is`
import org.hamcrest.Matchers.nullValue
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import org.mockserver.client.MockServerClient
import org.mockserver.integration.ClientAndServer
import org.mockserver.matchers.Times
import org.mockserver.model.HttpError
import org.mockserver.model.HttpRequest.request
import org.mockserver.model.HttpResponse
import org.mockserver.model.HttpResponse.response
import org.mockserver.model.MediaType
import org.mockserver.model.MediaType.parse
import org.mockserver.verify.VerificationTimes
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import tools.jackson.databind.node.DoubleNode
import tools.jackson.databind.node.IntNode
import tools.jackson.databind.node.NullNode
import tools.jackson.databind.node.StringNode
import java.time.Duration
import java.time.LocalDate
import java.util.concurrent.TimeUnit

private const val MOCK_SERVER_PORT = 1080

private const val REQUEST_ID_VALUE = "someRequestId"

private const val DATA_VERSION_HEADER = "data-version"

@SpringBootTest(properties = ["rhydb.url=http://localhost:$MOCK_SERVER_PORT"])
class RhyDbClientTest(
    @param:Autowired private val underTest: RhyDbClient,
    @param:Autowired private val requestIdContext: RequestIdContext,
    @param:Autowired private val dataVersion: DataVersion,
) {
    private lateinit var mockServer: ClientAndServer

    private lateinit var someQuery: RhyDbQuery<*>

    private var counter = 0

    private val columnName = "test_column"

    @BeforeEach
    fun setup() {
        mockServer = ClientAndServer.startClientAndServer(MOCK_SERVER_PORT)
        requestIdContext.requestId = REQUEST_ID_VALUE

        someQuery = RhyDbQuery(
            RhyDbAction.aggregated(),
            StringEquals("theColumn", "a value that is different for each test method: $counter"),
        )
        counter++
    }

    @AfterEach
    fun stopServer() {
        mockServer.stop()
    }

    @Test
    fun `GIVEN server returns aggregated response THEN response can be deserialized`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf("count" to 6L, "division" to "Aargau"),
                            mapOf("count" to 8L, "division" to "Basel-Land"),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(RhyDbAction.aggregated(), StringEquals("theColumn", "theValue"))
        val result = sendQuery(query)

        assertThat(
            result,
            equalTo(
                listOf(
                    AggregationData(6, mapOf("division" to StringNode("Aargau"))),
                    AggregationData(8, mapOf("division" to StringNode("Basel-Land"))),
                ),
            ),
        )
    }

    @ParameterizedTest
    @MethodSource("getMutationActions")
    fun `GIVEN server returns mutations response THEN response can be deserialized`(action: RhyDbAction<MutationData>) {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf(
                                "mutationFrom" to "C",
                                "mutationTo" to "T",
                                "sequenceName" to "main",
                                "position" to 3037,
                                "proportion" to 1.0,
                                "coverage" to 100,
                                "count" to 51,
                            ),
                            mapOf(
                                "mutationFrom" to "C",
                                "mutationTo" to "T",
                                "sequenceName" to "main",
                                "position" to 14408,
                                "proportion" to 1.0,
                                "coverage" to 101,
                                "count" to 52,
                            ),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(action, StringEquals("theColumn", "theValue"))
        val result = sendQuery(query)

        assertThat(result, hasSize(2))
        assertThat(
            result,
            containsInAnyOrder(
                MutationData(
                    count = 51,
                    proportion = 1.0,
                    sequenceName = "main",
                    mutationFrom = "C",
                    mutationTo = "T",
                    position = 3037,
                    coverage = 100,
                ),
                MutationData(
                    count = 52,
                    proportion = 1.0,
                    sequenceName = "main",
                    mutationFrom = "C",
                    mutationTo = "T",
                    position = 14408,
                    coverage = 101,
                ),
            ),
        )
    }

    @Test
    fun `GIVEN server returns sequence data THEN response can be deserialized`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf("primaryKey" to "key1", "someSequenceName" to "ABCD"),
                            mapOf("primaryKey" to "key2", "someSequenceName" to "DEFG"),
                            mapOf("primaryKey" to "key3", "someSequenceName" to null),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(
            RhyDbAction.genomicSequence(SequenceType.ALIGNED, listOf("someSequenceName")),
            StringEquals("theColumn", "theValue"),
        )
        val result = sendQuery(query)

        assertThat(result, hasSize(3))
        assertThat(
            result,
            containsInAnyOrder(
                SequenceData(mapOf("primaryKey" to StringNode("key1"), "someSequenceName" to StringNode("ABCD"))),
                SequenceData(mapOf("primaryKey" to StringNode("key2"), "someSequenceName" to StringNode("DEFG"))),
                SequenceData(mapOf("primaryKey" to StringNode("key3"), "someSequenceName" to NullNode.instance)),
            ),
        )
    }

    @Test
    fun `GIVEN server returns unaligned sequence data THEN response can be deserialized`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf("primaryKey" to "key1", "unaligned_someSequenceName" to "ABCD"),
                            mapOf("primaryKey" to "key2", "unaligned_someSequenceName" to "DEFG"),
                            mapOf("primaryKey" to "key3", "unaligned_someSequenceName" to null),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(
            RhyDbAction.genomicSequence(SequenceType.UNALIGNED, listOf("unaligned_someSequenceName")),
            StringEquals("theColumn", "theValue"),
        )
        val result = sendQuery(query)

        assertThat(result, hasSize(3))
        assertThat(
            result,
            containsInAnyOrder(
                SequenceData(mapOf("primaryKey" to StringNode("key1"), "someSequenceName" to StringNode("ABCD"))),
                SequenceData(mapOf("primaryKey" to StringNode("key2"), "someSequenceName" to StringNode("DEFG"))),
                SequenceData(mapOf("primaryKey" to StringNode("key3"), "someSequenceName" to NullNode.instance)),
            ),
        )
    }

    @Test
    fun `GIVEN server returns details response THEN response can be deserialized`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf(
                                "age" to 50,
                                "country" to "Switzerland",
                                "date" to "2021-02-23",
                                "pango_lineage" to "B.1.1.7",
                                "qc_value" to 0.95,
                            ),
                            mapOf(
                                "age" to 54,
                                "country" to "Switzerland",
                                "date" to "2021-03-19",
                                "pango_lineage" to "B.1.1.7",
                                "qc_value" to 0.94,
                            ),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(RhyDbAction.details(), StringEquals("theColumn", "theValue"))
        val result = sendQuery(query)

        assertThat(result, hasSize(2))
        assertThat(
            result,
            containsInAnyOrder(
                DetailsData(
                    mapOf(
                        "age" to IntNode(50),
                        "country" to StringNode("Switzerland"),
                        "date" to StringNode("2021-02-23"),
                        "pango_lineage" to StringNode("B.1.1.7"),
                        "qc_value" to DoubleNode(0.95),
                    ),
                ),
                DetailsData(
                    mapOf(
                        "age" to IntNode(54),
                        "country" to StringNode("Switzerland"),
                        "date" to StringNode("2021-03-19"),
                        "pango_lineage" to StringNode("B.1.1.7"),
                        "qc_value" to DoubleNode(0.94),
                    ),
                ),
            ),
        )
    }

    @Test
    fun `GIVEN server returns date32 column THEN dates are converted to ISO-8601 strings and nulls remain null`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf("date" to LocalDate.of(2021, 2, 23), "label" to "A"),
                            mapOf("date" to LocalDate.of(2021, 3, 19), "label" to "B"),
                            mapOf("date" to null, "label" to "C"),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(RhyDbAction.details(), StringEquals("theColumn", "theValue"))
        val result = sendQuery(query)

        assertThat(result, hasSize(3))
        assertThat(
            result,
            containsInAnyOrder(
                DetailsData(mapOf("date" to StringNode("2021-02-23"), "label" to StringNode("A"))),
                DetailsData(mapOf("date" to StringNode("2021-03-19"), "label" to StringNode("B"))),
                DetailsData(mapOf("date" to NullNode.instance, "label" to StringNode("C"))),
            ),
        )
    }

    @Test
    fun `GIVEN server returns most recent common ancestor response THEN response can be deserialized`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf(
                                "mrcaNode" to "node",
                                "missingNodeCount" to 5,
                                "missingFromTree" to "node1,node2,node3,node4,node5",
                            ),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(
            RhyDbAction.mostRecentCommonAncestor(
                phyloTreeField = "phyloTreeField",
                printNodesNotInTree = true,
            ),
            StringEquals("theColumn", "theValue"),
        )
        val result = sendQuery(query)

        assertThat(result, hasSize(1))
        assertThat(
            result[0],
            `is`(
                MostCommonAncestorData(
                    mrcaNode = "node",
                    missingNodeCount = 5,
                    missingFromTree = "node1,node2,node3,node4,node5",
                ),
            ),
        )
    }

    @Test
    fun `GIVEN server returns phylo subtree response THEN response can be deserialized`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf(
                                "subtreeNewick" to "(A,B);",
                                "missingNodeCount" to 2,
                                "missingFromTree" to "node1,node2",
                            ),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(
            RhyDbAction.phyloSubtree(
                phyloTreeField = "phyloTreeField",
                printNodesNotInTree = true,
            ),
            StringEquals("theColumn", "theValue"),
        )
        val result = sendQuery(query)

        assertThat(result, hasSize(1))
        assertThat(
            result[0],
            `is`(
                PhyloSubtreeData(
                    subtreeNewick = "(A,B);",
                    missingNodeCount = 2,
                    missingFromTree = "node1,node2",
                ),
            ),
        )
    }

    @ParameterizedTest
    @MethodSource("getInsertionActions")
    fun `GIVEN server returns insertions response THEN response can be deserialized`(
        action: RhyDbAction<InsertionData>,
    ) {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
                .withBody(
                    buildArrowIpcStream(
                        listOf(
                            mapOf(
                                "count" to 1,
                                "insertedSymbols" to "SGE",
                                "position" to 143,
                                "sequenceName" to "S",
                            ),
                            mapOf(
                                "count" to 2,
                                "insertedSymbols" to "EPE",
                                "position" to 214,
                                "sequenceName" to "S",
                            ),
                        ),
                    ),
                ),
        )

        val query = RhyDbQuery(action, True)
        val result = sendQuery(query)

        assertThat(result, hasSize(2))
        assertThat(
            result,
            containsInAnyOrder(
                InsertionData(
                    1,
                    "SGE",
                    143,
                    "S",
                ),
                InsertionData(
                    2,
                    "EPE",
                    214,
                    "S",
                ),
            ),
        )
    }

    @Test
    fun `GIVEN server returns error in unexpected format THEN throws exception`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(MediaType.APPLICATION_JSON_UTF_8)
                .withStatusCode(432)
                .withBody("""{"unexpectedKey":  "some unexpected message"}"""),
        )

        val exception = assertThrows<RhyDbException> { sendQuery(someQuery) }

        assertThat(exception.statusCode, equalTo(500))
        assertThat(
            exception.message,
            equalTo("""Unexpected error from RhyDB: {"unexpectedKey":  "some unexpected message"}"""),
        )
    }

    @Test
    fun `GIVEN server returns RHYDB error THEN throws exception with details and response code`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(MediaType.APPLICATION_JSON_UTF_8)
                .withStatusCode(432)
                .withBody("""{"error":  "Test Error", "message": "test message with details"}"""),
        )

        val exception = assertThrows<RhyDbException> { sendQuery(someQuery) }
        assertThat(exception.statusCode, equalTo(432))
        assertThat(exception.message, equalTo("Error from RhyDB: test message with details"))
    }

    @Test
    fun `GIVEN server returns unexpected 200 response THEN throws exception`() {
        expectQueryRequestAndRespondWith(
            response()
                .withContentType(MediaType.APPLICATION_JSON_UTF_8)
                .withStatusCode(200)
                .withBody("""{"unexpectedField":  "some message"}"""),
        )

        val exception = assertThrows<RuntimeException> { sendQuery(someQuery) }
        assertThat(exception.message, containsString("Could not parse Arrow IPC response from RhyDB"))
    }

    @Test
    fun `GIVEN server returns 503 with Retry-After header THEN throws exception with retryAfter value`() {
        val retryAfterValue = "60"
        val errorMessage = "test message with details"

        expectQueryRequestAndRespondWith(
            response()
                .withStatusCode(503)
                .withHeader("Retry-After", retryAfterValue)
                .withBody("""{"error":  "Test Error", "message": "$errorMessage"}"""),
        )

        val exception = assertThrows<RhyDbUnavailableException> { sendQuery(someQuery) }

        assertThat(exception.message, `is`("RhyDB is currently unavailable: $errorMessage"))
        assertThat(exception.retryAfter, `is`(retryAfterValue))
    }

    @Test
    fun `GIVEN server returns 503 without Retry-After header THEN throws exception`() {
        val errorMessage = "test message with details"

        expectQueryRequestAndRespondWith(
            response()
                .withStatusCode(503)
                .withBody("""{"error":  "Test Error", "message": "$errorMessage"}"""),
        )

        val exception = assertThrows<RhyDbUnavailableException> { sendQuery(someQuery) }

        assertThat(exception.message, `is`("RhyDB is currently unavailable: $errorMessage"))
        assertThat(exception.retryAfter, `is`(nullValue()))
    }

    @ParameterizedTest
    @MethodSource("getQueriesThatShouldNotBeCached")
    fun `GIVEN an action that should not be cached WHEN I send the same request twice THEN server is called twice`(
        query: RhyDbQuery<*>,
    ) {
        val errorMessage = "make this fail so that we see a difference on the second call"

        expectQueryRequestAndRespondWith(
            emptyArrowResponse(),
            Times.exactly(1),
        )
        expectQueryRequestAndRespondWith(
            response()
                .withStatusCode(500)
                .withBody(errorMessage),
            Times.exactly(1),
        )

        sendQuery(query)

        val exception = assertThrows<RhyDbException> { sendQuery(query) }
        assertThat(exception.message, containsString(errorMessage))
    }

    @ParameterizedTest
    @MethodSource("getQueriesThatShouldBeCached")
    fun `GIVEN an action that should be cached WHEN I send the same request twice THEN second time is cached`(
        query: RhyDbQuery<*>,
    ) {
        expectQueryRequestAndRespondWith(
            emptyArrowResponse(),
            Times.once(),
        )

        val result1 = sendQuery(query)
        val result2 = sendQuery(query)

        assertThat(result1, `is`(result2))
    }

    @Test
    fun `GIVEN an action that should be cached WHEN I send request twice THEN data version is populated`() {
        val dataVersionValue = "someDataVersion"
        expectInfoCallAndReturnDataVersion(
            dataVersion = dataVersionValue,
            rhydbVersion = "1.2.3",
        )

        expectQueryRequestAndRespondWith(
            emptyArrowResponse()
                .withHeader(DATA_VERSION_HEADER, dataVersionValue),
            Times.once(),
        )

        val query = queriesThatShouldBeCached[0]

        assertThat(dataVersion.dataVersion, `is`(nullValue()))
        sendQuery(query)
        assertThat(dataVersion.dataVersion, `is`(dataVersionValue))

        dataVersion.dataVersion = null
        sendQuery(query)
        assertThat(dataVersion.dataVersion, `is`(dataVersionValue))
    }

    @Test
    fun `GIVEN a cacheable action with randomize=true THEN is not cached`() {
        val errorMessage = "This error should appear"
        expectQueryRequestAndRespondWith(
            emptyArrowResponse(),
            Times.once(),
        )
        expectQueryRequestAndRespondWith(
            response()
                .withStatusCode(500)
                .withBody(errorMessage),
            Times.once(),
        )

        val orderByRandom = OrderByField(
            ORDER_BY_RANDOM_FIELD_NAME,
            Order.ASCENDING,
        )
        val query = RhyDbQuery(RhyDbAction.mutations(orderByFields = listOf(orderByRandom).toOrderBySpec()), True)
        assertThat(query.action.cacheable, `is`(true))

        val result = sendQuery(query)
        assertThat(result, hasSize(0))

        val exception = assertThrows<RhyDbException> { sendQuery(query) }
        assertThat(exception.message, containsString(errorMessage))
    }

    @Test
    fun `GIVEN a cacheable action with randomize with seed THEN is cached`() {
        expectQueryRequestAndRespondWith(
            emptyArrowResponse(),
            Times.once(),
        )

        val query = RhyDbQuery(RhyDbAction.mutations(orderByFields = OrderBySpec.Random(123)), True)
        assertThat(query.action.cacheable, `is`(true))

        val result1 = sendQuery(query)
        val result2 = sendQuery(query)

        assertThat(result1, `is`(result2))
    }

    @Test
    fun `get lineage definition`() {
        expectLineageDefinitionRequestAndRespondWith(
            """
                A: {}
                A.1:
                  parents:
                  - A
                B:
                  aliases:
                  - A.1.1
                  parents:
                  - A.1
            """.trimIndent(),
        )

        val actual = underTest.getLineageDefinition(columnName)

        assertThat(
            actual,
            equalTo(
                mapOf(
                    "A" to LineageNode(parents = null, aliases = null),
                    "A.1" to LineageNode(parents = listOf("A"), aliases = null),
                    "B" to LineageNode(parents = listOf("A.1"), aliases = listOf("A.1.1")),
                ),
            ),
        )
    }

    @Test
    fun `GIVEN RhyDB returns empty lineage definition file THEN returns empty object`() {
        expectLineageDefinitionRequestAndRespondWith("")

        val actual = underTest.getLineageDefinition(columnName)

        assertThat(actual, equalTo(emptyMap()))
    }

    @Test
    fun `GIVEN RhyDB returns invalid lineage definition file THEN returns appropriate error`() {
        expectLineageDefinitionRequestAndRespondWith("not an object")

        val exception = assertThrows<RuntimeException> { underTest.getLineageDefinition(columnName) }
        assertThat(exception.message, containsString("Failed to parse lineage definition from RhyDB: "))
    }

    private fun expectLineageDefinitionRequestAndRespondWith(lineageDefinition: String) {
        MockServerClient("localhost", MOCK_SERVER_PORT)
            .`when`(
                request()
                    .withMethod("GET")
                    .withPath("/lineageDefinition/$columnName")
                    .withHeader("X-Request-Id", REQUEST_ID_VALUE),
            )
            .respond(
                response()
                    .withStatusCode(200)
                    .withBody(lineageDefinition),
            )
    }

    private fun <R> sendQuery(query: RhyDbQuery<R>): List<R> = underTest.sendQuery(query).use { it.toList() }

    companion object {
        @JvmStatic
        val mutationActions = listOf(
            RhyDbAction.mutations(),
            RhyDbAction.aminoAcidMutations(),
        )

        @JvmStatic
        val insertionActions = listOf(
            RhyDbAction.nucleotideInsertions(),
            RhyDbAction.aminoAcidInsertions(),
        )

        @JvmStatic
        val queriesThatShouldNotBeCached = listOf(
            RhyDbQuery(RhyDbAction.details(), True),
            RhyDbQuery(RhyDbAction.genomicSequence(SequenceType.ALIGNED, listOf("sequenceName")), True),
            RhyDbQuery(RhyDbAction.genomicSequence(SequenceType.UNALIGNED, listOf("sequenceName")), True),
            RhyDbQuery(
                RhyDbAction.aggregated(
                    groupByFields = listOf("date"),
                    sequencePositionFields = (1..420).map { SequencePositionField("main", it) },
                ),
                True,
            ),
        )

        @JvmStatic
        val queriesThatShouldBeCached = listOf(
            RhyDbQuery(RhyDbAction.aggregated(), True),
            RhyDbQuery(RhyDbAction.mutations(), True),
            RhyDbQuery(RhyDbAction.aminoAcidMutations(), True),
            RhyDbQuery(RhyDbAction.nucleotideInsertions(), True),
            RhyDbQuery(RhyDbAction.aminoAcidInsertions(), True),
        )
    }
}

@SpringBootTest(properties = ["rhydb.url=http://localhost:$MOCK_SERVER_PORT"])
class RhyDbClientAndCacheInvalidatorTest(
    @param:Autowired private val rhyDbClient: RhyDbClient,
    @param:Autowired private val dataVersionCacheInvalidator: DataVersionCacheInvalidator,
    @param:Autowired private val requestIdContext: RequestIdContext,
    @param:Autowired private val dataVersion: DataVersion,
    @param:Autowired private val rhydbVersion: RhyDbVersion,
) {
    private lateinit var mockServer: ClientAndServer

    val someQuery = RhyDbQuery(RhyDbAction.mutations(), True)
    val firstDataVersion = "1"
    val secondDataVersion = "2"

    @BeforeEach
    fun setup() {
        mockServer = ClientAndServer.startClientAndServer(MOCK_SERVER_PORT)
        requestIdContext.requestId = REQUEST_ID_VALUE
    }

    @AfterEach
    fun stopServer() {
        mockServer.stop()
    }

    @Test
    fun `GIVEN there is a new data version WHEN the cache invalidator checks THEN the cache should be cleared`() {
        expectInfoCallAndReturnDataVersion(
            dataVersion = firstDataVersion,
            rhydbVersion = "1.2.3",
            times = Times.once(),
        )
        dataVersionCacheInvalidator.invalidateRhyDbCache()

        assertThatResultIsCachedOnSecondRequest()
        assertThat(rhydbVersion.version, `is`("1.2.3"))

        expectInfoCallAndReturnDataVersion(
            dataVersion = secondDataVersion,
            rhydbVersion = "2.3.4",
            times = Times.once(),
        )
        dataVersionCacheInvalidator.invalidateRhyDbCache()

        assertThatCacheIsNotHit()
        assertThat(rhydbVersion.version, `is`("2.3.4"))
    }

    @Test
    fun `GIVEN RHYDB is restarting WHEN the cache invalidator checks THEN the cache should be cleared`() {
        expectInfoCallAndReturnDataVersion(
            dataVersion = firstDataVersion,
            rhydbVersion = "1.2.3",
            times = Times.once(),
        )
        dataVersionCacheInvalidator.invalidateRhyDbCache()

        assertThatResultIsCachedOnSecondRequest()

        expectInfoCallThatReturnsRhyDbUnavailable()
        dataVersionCacheInvalidator.invalidateRhyDbCache()

        assertThatCacheIsNotHit()
        assertThat(rhydbVersion.version, `is`(nullValue()))
    }

    private fun assertThatResultIsCachedOnSecondRequest() {
        expectQueryRequestAndRespondWith(
            emptyArrowResponse()
                .withHeader(DATA_VERSION_HEADER, firstDataVersion),
            Times.once(),
        )

        rhyDbClient.sendQuery(someQuery).use { it.toList() }
        rhyDbClient.sendQuery(someQuery).use { it.toList() }
        assertThat(dataVersion.dataVersion, `is`(firstDataVersion))
    }

    private fun assertThatCacheIsNotHit() {
        val errorMessage = "This error should appear"
        expectQueryRequestAndRespondWith(
            response()
                .withStatusCode(500)
                .withHeader(DATA_VERSION_HEADER, secondDataVersion)
                .withBody(errorMessage),
            Times.once(),
        )

        val exception = assertThrows<RhyDbException> { rhyDbClient.sendQuery(someQuery).toList() }
        assertThat(exception.message, containsString(errorMessage))
    }

    @Test
    fun `GIVEN RhyDB answers info too slowly THEN throws RhyDbTimeoutException naming the timeout`() {
        MockServerClient("localhost", MOCK_SERVER_PORT)
            .`when`(request().withMethod("GET").withPath("/info"))
            .respond(
                response()
                    .withStatusCode(200)
                    .withHeader(DATA_VERSION_HEADER, "1234")
                    .withBody("""{"version": "1.2.3"}""")
                    .withDelay(TimeUnit.MILLISECONDS, 500),
            )

        val exception = assertThrows<RhyDbTimeoutException> { rhyDbClient.callInfo(Duration.ofMillis(50)) }

        assertThat(exception.message, containsString("Timed out"))
        assertThat(exception.message, containsString("/info"))
    }

    @Test
    fun `GIVEN connection breaks before headers on first query attempt THEN retries once and returns result`() {
        val query = RhyDbQuery(RhyDbAction.details(), True)

        MockServerClient("localhost", MOCK_SERVER_PORT)
            .`when`(queryRequest(), Times.once())
            .error(HttpError.error().withDropConnection(true))
        MockServerClient("localhost", MOCK_SERVER_PORT)
            .`when`(queryRequest(), Times.once())
            .respond(emptyArrowResponse())

        val result = rhyDbClient.sendQuery(query).use { it.toList() }

        assertThat(result, hasSize(0))
        mockServer.verify(queryRequest(), VerificationTimes.exactly(2))
    }

    @Test
    fun `GIVEN connection always breaks before headers THEN retries exactly once and then fails`() {
        val query = RhyDbQuery(RhyDbAction.details(), True)

        MockServerClient("localhost", MOCK_SERVER_PORT)
            .`when`(queryRequest())
            .error(HttpError.error().withDropConnection(true))

        assertThrows<RuntimeException> { rhyDbClient.sendQuery(query).use { it.toList() } }

        mockServer.verify(queryRequest(), VerificationTimes.exactly(2))
    }

    @Test
    fun `GIVEN RhyDB answers info too slowly THEN does not retry and throws RhyDbTimeoutException`() {
        MockServerClient("localhost", MOCK_SERVER_PORT)
            .`when`(request().withMethod("GET").withPath("/info"))
            .respond(
                response()
                    .withStatusCode(200)
                    .withHeader(DATA_VERSION_HEADER, "1234")
                    .withBody("""{"version": "1.2.3"}""")
                    .withDelay(TimeUnit.MILLISECONDS, 500),
            )

        assertThrows<RhyDbTimeoutException> { rhyDbClient.callInfo(Duration.ofMillis(50)) }

        mockServer.verify(
            request().withMethod("GET").withPath("/info").withHeader("X-Request-Id", REQUEST_ID_VALUE),
            VerificationTimes.exactly(1),
        )
    }

    private fun queryRequest() =
        request()
            .withMethod("POST")
            .withPath("/query")

    private fun expectInfoCallThatReturnsRhyDbUnavailable() {
        MockServerClient("localhost", MOCK_SERVER_PORT)
            .`when`(
                request()
                    .withMethod("GET")
                    .withPath("/info"),
                Times.once(),
            )
            .respond(
                response()
                    .withStatusCode(503)
                    .withBody("""{"error":  "Test Error", "message": "currently not available"}"""),
            )
    }
}

@SpringBootTest(properties = ["rhydb.url=http://localhost:$MOCK_SERVER_PORT", "rhydb.table=other table"])
class RhyDbClientWithConfiguredTableTest(
    @param:Autowired private val underTest: RhyDbClient,
    @param:Autowired private val requestIdContext: RequestIdContext,
) {
    private lateinit var mockServer: ClientAndServer

    @BeforeEach
    fun setup() {
        mockServer = ClientAndServer.startClientAndServer(MOCK_SERVER_PORT)
        requestIdContext.requestId = REQUEST_ID_VALUE
    }

    @AfterEach
    fun stopServer() {
        mockServer.stop()
    }

    @Test
    fun `GIVEN rhydb table is configured THEN queries that table`() {
        expectQueryRequestAndRespondWith(emptyArrowResponse())

        underTest.sendQuery(RhyDbQuery(RhyDbAction.aggregated(), True)).use { it.toList() }

        mockServer.verify(
            request()
                .withPath("/query")
                .withBody(""""other table".filter(true).group(by:={}, aggs:={"count":=count()})"""),
        )
    }
}

private fun expectQueryRequestAndRespondWith(
    httpResponse: HttpResponse,
    times: Times = Times.unlimited(),
) {
    MockServerClient("localhost", MOCK_SERVER_PORT)
        .`when`(
            request()
                .withMethod("POST")
                .withPath("/query")
                .withContentType(MediaType.TEXT_PLAIN)
                .withHeader("X-Request-Id", REQUEST_ID_VALUE)
                .withHeader("Accept", ARROW_STREAM_MEDIA_TYPE),
            times,
        )
        .respond(httpResponse)
}

private fun emptyArrowResponse() =
    response()
        .withStatusCode(200)
        .withContentType(parse(ARROW_STREAM_MEDIA_TYPE))
        .withBody(buildArrowIpcStream(emptyList()))

private fun expectInfoCallAndReturnDataVersion(
    dataVersion: String,
    rhydbVersion: String,
    times: Times = Times.unlimited(),
) {
    MockServerClient("localhost", MOCK_SERVER_PORT)
        .`when`(
            request()
                .withMethod("GET")
                .withPath("/info"),
            times,
        )
        .respond(
            response()
                .withStatusCode(200)
                .withHeader(DATA_VERSION_HEADER, dataVersion)
                .withBody(
                    """
                        {
                            "version": "$rhydbVersion"
                        }
                    """.trimIndent(),
                ),
        )
}
