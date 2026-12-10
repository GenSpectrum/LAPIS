package org.genspectrum.lapis.model

import io.mockk.MockKAnnotations
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.slot
import io.mockk.verify
import org.genspectrum.lapis.config.DatabaseMetadata
import org.genspectrum.lapis.config.MetadataType
import org.genspectrum.lapis.config.ReferenceGenome
import org.genspectrum.lapis.config.ReferenceGenomeSchema
import org.genspectrum.lapis.config.ReferenceSequence
import org.genspectrum.lapis.config.ReferenceSequenceSchema
import org.genspectrum.lapis.controller.BadRequestException
import org.genspectrum.lapis.controller.mutationData
import org.genspectrum.lapis.controller.mutationProportionsRequest
import org.genspectrum.lapis.controller.sequenceFiltersRequest
import org.genspectrum.lapis.databaseConfig
import org.genspectrum.lapis.request.AggregatedFiltersRequest
import org.genspectrum.lapis.request.CommonSequenceFilters
import org.genspectrum.lapis.request.ComputedField
import org.genspectrum.lapis.request.DetailsFiltersRequest
import org.genspectrum.lapis.request.LineageWithSublineagesField
import org.genspectrum.lapis.request.MutationsField
import org.genspectrum.lapis.request.Order
import org.genspectrum.lapis.request.OrderByField
import org.genspectrum.lapis.request.OrderBySpec
import org.genspectrum.lapis.request.PlainField
import org.genspectrum.lapis.request.ScalarFunction
import org.genspectrum.lapis.request.SequenceFiltersRequest
import org.genspectrum.lapis.request.converter.CaseInsensitiveFieldsCleaner
import org.genspectrum.lapis.request.toOrderBySpec
import org.genspectrum.lapis.response.AggregationData
import org.genspectrum.lapis.response.DetailsData
import org.genspectrum.lapis.response.ExplicitlyNullable
import org.genspectrum.lapis.response.InsertionData
import org.genspectrum.lapis.response.InsertionResponse
import org.genspectrum.lapis.response.MutationData
import org.genspectrum.lapis.response.MutationResponse
import org.genspectrum.lapis.response.SequenceData
import org.genspectrum.lapis.rhydb.RhyDbAction
import org.genspectrum.lapis.rhydb.RhyDbClient
import org.genspectrum.lapis.rhydb.RhyDbQuery
import org.genspectrum.lapis.rhydb.SequenceType
import org.genspectrum.lapis.rhydb.True
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.equalTo
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import tools.jackson.databind.node.NullNode
import tools.jackson.databind.node.StringNode
import java.util.stream.Stream

private val someMutationData = MutationData(
    count = 1234,
    coverage = 2345,
    proportion = 0.1234,
    sequenceName = "sequenceName",
    mutationFrom = "A",
    mutationTo = "B",
    position = 1234,
)

val someInsertionData = InsertionData(
    count = 42,
    insertedSymbols = "ABCD",
    position = 1234,
    sequenceName = "sequenceName",
)

class RhyDbQueryModelTest {
    @MockK
    lateinit var rhyDbClientMock: RhyDbClient

    @MockK
    lateinit var referenceGenomeSchemaMock: ReferenceGenomeSchema

    @MockK
    lateinit var rhyDbFilterExpressionMapperMock: RhyDbFilterExpressionMapper

    private lateinit var underTest: RhyDbQueryModel

    private val testDatabaseConfig = databaseConfig(
        metadata = listOf(
            DatabaseMetadata(name = "accession", type = MetadataType.STRING),
            DatabaseMetadata(name = "age", type = MetadataType.INT),
            DatabaseMetadata(name = "qc", type = MetadataType.FLOAT),
            DatabaseMetadata(name = "isBoolean", type = MetadataType.BOOLEAN),
            DatabaseMetadata(name = "date", type = MetadataType.DATE),
            DatabaseMetadata(name = "primaryKey", type = MetadataType.STRING),
        ),
        primaryKey = "primaryKey",
    )

    private val fastaHeaderTemplateParser = FastaHeaderTemplateParser(
        caseInsensitiveFieldsCleaner = CaseInsensitiveFieldsCleaner(
            databaseConfig = testDatabaseConfig,
        ),
    )

    private val referenceGenome = ReferenceGenome(
        nucleotideSequences = listOf(
            ReferenceSequence(name = "someSequenceName", sequence = "ACGT"),
            ReferenceSequence(name = "otherSequenceName", sequence = "TTGA"),
        ),
        genes = listOf(ReferenceSequence(name = "someGene", sequence = "MKV")),
    )

    @BeforeEach
    fun setup() {
        MockKAnnotations.init(this)
        underTest = RhyDbQueryModel(
            rhyDbClient = rhyDbClientMock,
            rhyDbFilterExpressionMapper = rhyDbFilterExpressionMapperMock,
            referenceGenomeSchema = referenceGenomeSchemaMock,
            referenceGenome = referenceGenome,
            fastaHeaderTemplateParser = fastaHeaderTemplateParser,
            databaseConfig = testDatabaseConfig,
        )
    }

    @Test
    fun `aggregate calls the RHYDB client with an aggregated action`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<AggregationData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns true

        underTest.getAggregated(
            AggregatedFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                OrderBySpec.EMPTY,
            ),
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(RhyDbAction.aggregated(emptyList()), True),
            )
        }
    }

    @Test
    fun `GIVEN no fields specified THEN getDetails uses all metadata fields`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<DetailsData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        underTest.getDetails(
            DetailsFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                OrderBySpec.EMPTY,
            ),
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(
                    RhyDbAction.details(
                        listOf("accession", "age", "qc", "isBoolean", "date", "primaryKey"),
                    ),
                    True,
                ),
            )
        }
    }

    @Test
    fun `GIVEN fields specified THEN getDetails uses only those fields`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<DetailsData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        underTest.getDetails(
            DetailsFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                listOf(PlainField("accession"), PlainField("date")),
                OrderBySpec.EMPTY,
            ),
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(
                    RhyDbAction.details(listOf("accession", "date")),
                    True,
                ),
            )
        }
    }

    @Test
    fun `computeNucleotideMutationProportions calls the RHYDB client with a mutations action`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<MutationData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns true

        underTest.computeNucleotideMutationProportions(mutationProportionsRequest(minProportion = 0.5))

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(RhyDbAction.mutations(0.5), True),
            )
        }
    }

    @Test
    fun `computeNucleotideMutationProportions ignores the segmentName if singleSegmentedSequenceFeature is enabled`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<MutationData>>()) } returns Stream.of(someMutationData)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns true

        val result = underTest.computeNucleotideMutationProportions(mutationProportionsRequest()).toList()

        val expectedMutation =
            MutationResponse(
                mutation = "A1234B",
                count = 1234,
                coverage = 2345,
                proportion = 0.1234,
                sequenceName = ExplicitlyNullable(null),
                mutationFrom = "A",
                mutationTo = "B",
                position = 1234,
            )
        assertThat(result, equalTo(listOf(expectedMutation)))
    }

    @Test
    fun `GIVEN singleSegmented and fields = position WHEN get nuc mutations THEN sequence name is null`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<MutationData>>()) } returns
            Stream.of(mutationData(position = 123))
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns true

        val result =
            underTest.computeNucleotideMutationProportions(
                mutationProportionsRequest(fields = listOf(MutationsField.POSITION)),
            )
                .toList()

        val expectedMutation =
            MutationResponse(
                mutation = null,
                count = null,
                coverage = null,
                proportion = null,
                sequenceName = null,
                mutationFrom = null,
                mutationTo = null,
                position = 123,
            )
        assertThat(result, equalTo(listOf(expectedMutation)))
    }

    @Test
    fun `GIVEN singleSegmented and fields=sequenceName WHEN get nuc mutations THEN has explicit null sequence name`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<MutationData>>()) } returns Stream.of(
            mutationData(
                sequenceName = "sequenceName",
            ),
        )
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns true

        val result = underTest.computeNucleotideMutationProportions(
            mutationProportionsRequest(fields = listOf(MutationsField.SEQUENCE_NAME)),
        ).toList()

        val expectedMutation = MutationResponse(
            mutation = null,
            count = null,
            coverage = null,
            proportion = null,
            sequenceName = ExplicitlyNullable(null),
            mutationFrom = null,
            mutationTo = null,
            position = null,
        )
        assertThat(result, equalTo(listOf(expectedMutation)))
    }

    @Test
    fun `GIVEN multiSegmented and fields = mutation WHEN get nuc mutations THEN sequence name is null`() {
        every {
            rhyDbClientMock.sendQuery(
                match<RhyDbQuery<MutationData>> {
                    when (val action = it.action) {
                        is RhyDbAction.MutationsAction -> action.fields.contains(MutationsField.SEQUENCE_NAME.value)
                        else -> false
                    }
                },
            )
        } returns Stream.of(
            mutationData(
                sequenceName = "sequenceName",
                position = 1234,
                mutationFrom = "A",
                mutationTo = "B",
            ),
        )
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns false

        val result = underTest.computeNucleotideMutationProportions(
            mutationProportionsRequest(fields = listOf(MutationsField.MUTATION)),
        ).toList()

        val expectedMutation = MutationResponse(
            mutation = "sequenceName:A1234B",
            count = null,
            coverage = null,
            proportion = null,
            sequenceName = null,
            mutationFrom = null,
            mutationTo = null,
            position = null,
        )
        assertThat(result, equalTo(listOf(expectedMutation)))
    }

    @Test
    fun `computeNucleotideMutationProportions includes segmentName if singleSegmentedSequenceFeature is not enabled`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<MutationData>>()) } returns Stream.of(someMutationData)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns false

        val result = underTest.computeNucleotideMutationProportions(mutationProportionsRequest()).toList()

        val expectedMutation = MutationResponse(
            mutation = "sequenceName:A1234B",
            count = 1234,
            coverage = 2345,
            proportion = 0.1234,
            sequenceName = ExplicitlyNullable("sequenceName"),
            mutationFrom = "A",
            mutationTo = "B",
            position = 1234,
        )
        assertThat(result, equalTo(listOf(expectedMutation)))
    }

    @Test
    fun `computeAminoAcidMutationsProportions returns the sequenceName with the position`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<MutationData>>()) } returns Stream.of(someMutationData)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        val result = underTest.computeAminoAcidMutationProportions(mutationProportionsRequest()).toList()

        val expectedMutation = MutationResponse(
            mutation = "sequenceName:A1234B",
            count = 1234,
            coverage = 2345,
            proportion = 0.1234,
            sequenceName = ExplicitlyNullable("sequenceName"),
            mutationFrom = "A",
            mutationTo = "B",
            position = 1234,
        )
        assertThat(result, equalTo(listOf(expectedMutation)))
    }

    @Test
    fun `GIVEN fields = mutation WHEN getting amino acid mutations THEN sequence name is null`() {
        every {
            rhyDbClientMock.sendQuery(
                match<RhyDbQuery<MutationData>> {
                    when (val action = it.action) {
                        is RhyDbAction.AminoAcidMutationsAction -> action.fields.contains(
                            MutationsField.SEQUENCE_NAME.value,
                        )

                        else -> false
                    }
                },
            )
        } returns Stream.of(
            mutationData(
                sequenceName = "sequenceName",
                position = 1234,
                mutationFrom = "A",
                mutationTo = "B",
            ),
        )
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        val result = underTest.computeAminoAcidMutationProportions(
            mutationProportionsRequest(fields = listOf(MutationsField.MUTATION)),
        ).toList()

        val expectedMutation = MutationResponse(
            mutation = "sequenceName:A1234B",
            count = null,
            coverage = null,
            proportion = null,
            sequenceName = null,
            mutationFrom = null,
            mutationTo = null,
            position = null,
        )
        assertThat(result, equalTo(listOf(expectedMutation)))
    }

    @Test
    fun `getNucleotideInsertions ignores the field sequenceName if the nucleotide sequence has one segment`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<InsertionData>>()) } returns Stream.of(someInsertionData)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns true

        val result = underTest.getNucleotideInsertions(
            SequenceFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                OrderBySpec.EMPTY,
            ),
        ).toList()

        val expectedInsertion = InsertionResponse(
            insertion = "ins_1234:ABCD",
            count = 42,
            insertedSymbols = "ABCD",
            position = 1234,
            sequenceName = null,
        )
        assertThat(result, equalTo(listOf(expectedInsertion)))
    }

    @Test
    fun `getNucleotideInsertions includes the segment name if the nucleotide sequence has multiple segments`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<InsertionData>>()) } returns Stream.of(someInsertionData)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns false

        val result = underTest.getNucleotideInsertions(
            SequenceFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                OrderBySpec.EMPTY,
            ),
        ).toList()

        val expectedInsertion = InsertionResponse(
            insertion = "ins_sequenceName:1234:ABCD",
            count = 42,
            insertedSymbols = "ABCD",
            position = 1234,
            sequenceName = "sequenceName",
        )
        assertThat(result, equalTo(listOf(expectedInsertion)))
    }

    @Test
    fun `GIVEN orderBy mutation WHEN computing nuc mutations THEN expands to component fields in order`() {
        val querySlot = slot<RhyDbQuery<MutationData>>()
        every { rhyDbClientMock.sendQuery(capture(querySlot)) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns true

        underTest.computeNucleotideMutationProportions(
            mutationProportionsRequest(
                orderByFields = listOf(OrderByField("mutation", Order.ASCENDING)).toOrderBySpec(),
            ),
        ).toList()

        val action = querySlot.captured.action as RhyDbAction.MutationsAction
        assertThat(
            action.orderByFields,
            equalTo(
                listOf(
                    OrderByField("sequenceName", Order.ASCENDING),
                    OrderByField("mutationFrom", Order.ASCENDING),
                    OrderByField("position", Order.ASCENDING),
                    OrderByField("mutationTo", Order.ASCENDING),
                ),
            ),
        )
    }

    @Test
    fun `GIVEN orderBy insertion WHEN computing nuc insertions THEN expands to component fields in order`() {
        val querySlot = slot<RhyDbQuery<InsertionData>>()
        every { rhyDbClientMock.sendQuery(capture(querySlot)) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.isSingleSegmented() } returns true

        underTest.getNucleotideInsertions(
            SequenceFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                listOf(OrderByField("insertion", Order.DESCENDING)).toOrderBySpec(),
            ),
        ).toList()

        val action = querySlot.captured.action as RhyDbAction.NucleotideInsertionsAction
        assertThat(
            action.orderByFields,
            equalTo(
                listOf(
                    OrderByField("sequenceName", Order.DESCENDING),
                    OrderByField("position", Order.DESCENDING),
                    OrderByField("insertedSymbols", Order.DESCENDING),
                ),
            ),
        )
    }

    @Test
    fun `getAminoAcidInsertions returns the sequenceName with the position`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<InsertionData>>()) } returns Stream.of(someInsertionData)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        val result = underTest.getAminoAcidInsertions(
            SequenceFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                OrderBySpec.EMPTY,
            ),
        ).toList()

        val expectedInsertion = InsertionResponse(
            insertion = "ins_sequenceName:1234:ABCD",
            count = 42,
            insertedSymbols = "ABCD",
            position = 1234,
            sequenceName = "sequenceName",
        )
        assertThat(result, equalTo(listOf(expectedInsertion)))
    }

    @Test
    fun `getGenomicSequence calls the RHYDB client with a sequence action`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.getNucleotideSequence("someSequenceName") } returns
            ReferenceSequenceSchema("someSequenceName")

        underTest.getGenomicSequence(
            sequenceFilters = SequenceFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                OrderBySpec.EMPTY,
            ),
            sequenceType = SequenceType.ALIGNED,
            sequenceNames = listOf("someSequenceName"),
            rawFastaHeaderTemplate = "{primaryKey}{date}{.segment}",
            sequenceSymbolType = SequenceSymbolType.NUCLEOTIDE,
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(
                    RhyDbAction.genomicSequence(
                        type = SequenceType.ALIGNED,
                        sequenceNames = listOf("someSequenceName"),
                        additionalFields = listOf("primaryKey", "date"),
                    ),
                    True,
                ),
            )
        }
    }

    @Test
    fun `GIVEN request with unaligned sequences WHEN getting genomic sequences THEN maps sequence names`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        referenceGenomeSchemaMock = ReferenceGenomeSchema(
            nucleotideSequences = listOf(ReferenceSequenceSchema("Segment1"), ReferenceSequenceSchema("Segment2")),
            genes = emptyList(),
        )
        underTest = RhyDbQueryModel(
            rhyDbClient = rhyDbClientMock,
            rhyDbFilterExpressionMapper = rhyDbFilterExpressionMapperMock,
            referenceGenomeSchema = referenceGenomeSchemaMock,
            referenceGenome = referenceGenome,
            fastaHeaderTemplateParser = fastaHeaderTemplateParser,
            databaseConfig = testDatabaseConfig,
        )

        underTest.getGenomicSequence(
            sequenceFilters = sequenceFiltersRequest(
                sequenceFilters = emptyMap(),
                orderByFields = listOf(
                    OrderByField(field = "primaryKey", order = Order.ASCENDING),
                    OrderByField(field = "segment1", order = Order.DESCENDING),
                ),
            ),
            sequenceType = SequenceType.UNALIGNED,
            sequenceNames = listOf("segment1", "segment2"),
            rawFastaHeaderTemplate = "{primaryKey}{date}{.segment}",
            sequenceSymbolType = SequenceSymbolType.NUCLEOTIDE,
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(
                    RhyDbAction.genomicSequence(
                        type = SequenceType.UNALIGNED,
                        sequenceNames = listOf("unaligned_Segment1", "unaligned_Segment2"),
                        additionalFields = listOf("primaryKey", "date"),
                        orderByFields = listOf(
                            OrderByField(field = "primaryKey", order = Order.ASCENDING),
                            OrderByField(field = "unaligned_Segment1", order = Order.DESCENDING),
                        ).toOrderBySpec(),
                    ),
                    True,
                ),
            )
        }
    }

    @Test
    fun `GIVEN includeReference WHEN getting genomic sequences THEN reference record is separate from samples`() {
        val sampleRecord = SequenceData(
            mapOf(
                "primaryKey" to StringNode("sample1"),
                "date" to StringNode("2024-01-01"),
                "someSequenceName" to StringNode("AAAA"),
                "otherSequenceName" to NullNode.instance,
            ),
        )
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) } returns Stream.of(sampleRecord)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.getNucleotideSequence(any()) } answers {
            ReferenceSequenceSchema(firstArg())
        }

        val result = underTest.getGenomicSequence(
            sequenceFilters = sequenceFiltersRequest(sequenceFilters = emptyMap()),
            sequenceType = SequenceType.UNALIGNED,
            sequenceNames = listOf("someSequenceName", "otherSequenceName"),
            rawFastaHeaderTemplate = "{primaryKey}|{date}|{.segment}",
            sequenceSymbolType = SequenceSymbolType.NUCLEOTIDE,
            includeReference = true,
        )

        val expectedReferenceRecord = SequenceData(
            mapOf(
                "primaryKey" to StringNode("reference"),
                "someSequenceName" to StringNode("ACGT"),
                "otherSequenceName" to StringNode("TTGA"),
            ),
        )
        assertThat(result.referenceRecord, equalTo(expectedReferenceRecord))
        assertThat(result.sequenceData.toList(), equalTo(listOf(sampleRecord)))
        assertThat(result.referenceFastaHeader("someSequenceName"), equalTo("reference|someSequenceName"))
        assertThat(result.referenceFastaHeader("otherSequenceName"), equalTo("reference|otherSequenceName"))
    }

    @Test
    fun `GIVEN includeReference AND no samples WHEN getting genomic sequences THEN only reference record`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.getNucleotideSequence(any()) } answers {
            ReferenceSequenceSchema(firstArg())
        }

        val result = underTest.getGenomicSequence(
            sequenceFilters = sequenceFiltersRequest(sequenceFilters = emptyMap()),
            sequenceType = SequenceType.ALIGNED,
            sequenceNames = listOf("someSequenceName"),
            rawFastaHeaderTemplate = "{primaryKey}",
            sequenceSymbolType = SequenceSymbolType.NUCLEOTIDE,
            includeReference = true,
        )

        assertThat(
            result.referenceRecord,
            equalTo(
                SequenceData(
                    mapOf(
                        "primaryKey" to StringNode("reference"),
                        "someSequenceName" to StringNode("ACGT"),
                    ),
                ),
            ),
        )
        assertThat(result.sequenceData.toList(), equalTo(emptyList()))
        assertThat(result.referenceFastaHeader("someSequenceName"), equalTo("reference"))
    }

    @Test
    fun `GIVEN includeReference AND amino acid sequences WHEN getting genomic sequences THEN uses gene sequence`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.getGene(any()) } answers { ReferenceSequenceSchema(firstArg()) }

        val result = underTest.getGenomicSequence(
            sequenceFilters = sequenceFiltersRequest(sequenceFilters = emptyMap()),
            sequenceType = SequenceType.ALIGNED,
            sequenceNames = listOf("someGene"),
            rawFastaHeaderTemplate = "{primaryKey}|{.gene}",
            sequenceSymbolType = SequenceSymbolType.AMINO_ACID,
            includeReference = true,
        )

        assertThat(
            result.referenceRecord,
            equalTo(
                SequenceData(
                    mapOf(
                        "primaryKey" to StringNode("reference"),
                        "someGene" to StringNode("MKV"),
                    ),
                ),
            ),
        )
    }

    @Test
    fun `GIVEN includeReference is false WHEN getting genomic sequences THEN no reference record`() {
        val sampleRecord = SequenceData(
            mapOf(
                "primaryKey" to StringNode("sample1"),
                "someSequenceName" to StringNode("AAAA"),
            ),
        )
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) } returns Stream.of(sampleRecord)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.getNucleotideSequence(any()) } answers {
            ReferenceSequenceSchema(firstArg())
        }

        val result = underTest.getGenomicSequence(
            sequenceFilters = sequenceFiltersRequest(sequenceFilters = emptyMap()),
            sequenceType = SequenceType.ALIGNED,
            sequenceNames = listOf("someSequenceName"),
            rawFastaHeaderTemplate = "{primaryKey}",
            sequenceSymbolType = SequenceSymbolType.NUCLEOTIDE,
            includeReference = false,
        )

        assertThat(result.referenceRecord, equalTo(null))
        assertThat(result.sequenceData.toList(), equalTo(listOf(sampleRecord)))
    }

    @Test
    fun `GIVEN includeReference WHEN closing the returned stream THEN closes the RhyDB stream`() {
        var closed = false
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) } returns
            Stream.empty<SequenceData>().onClose { closed = true }
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { referenceGenomeSchemaMock.getNucleotideSequence(any()) } answers {
            ReferenceSequenceSchema(firstArg())
        }

        underTest.getGenomicSequence(
            sequenceFilters = sequenceFiltersRequest(sequenceFilters = emptyMap()),
            sequenceType = SequenceType.ALIGNED,
            sequenceNames = listOf("someSequenceName"),
            rawFastaHeaderTemplate = "{primaryKey}",
            sequenceSymbolType = SequenceSymbolType.NUCLEOTIDE,
            includeReference = true,
        ).sequenceData.close()

        assertThat(closed, equalTo(true))
    }

    @ParameterizedTest
    @MethodSource("invalidSequenceNames")
    fun `GIVEN a name that is not a valid sequence of the requested type WHEN getting genomic sequences THEN throws`(
        sequenceName: String,
        sequenceSymbolType: SequenceSymbolType,
        expectedMessage: String,
    ) {
        referenceGenomeSchemaMock = ReferenceGenomeSchema(
            nucleotideSequences = listOf(ReferenceSequenceSchema("segment1"), ReferenceSequenceSchema("segment2")),
            genes = listOf(ReferenceSequenceSchema("gene1"), ReferenceSequenceSchema("gene2")),
        )
        underTest = RhyDbQueryModel(
            rhyDbClient = rhyDbClientMock,
            rhyDbFilterExpressionMapper = rhyDbFilterExpressionMapperMock,
            referenceGenomeSchema = referenceGenomeSchemaMock,
            referenceGenome = referenceGenome,
            fastaHeaderTemplateParser = fastaHeaderTemplateParser,
            databaseConfig = testDatabaseConfig,
        )

        val exception = assertThrows<BadRequestException> {
            underTest.getGenomicSequence(
                sequenceFilters = sequenceFiltersRequest(sequenceFilters = emptyMap()),
                sequenceType = SequenceType.ALIGNED,
                sequenceNames = listOf(sequenceName),
                rawFastaHeaderTemplate = "{primaryKey}",
                sequenceSymbolType = sequenceSymbolType,
            )
        }

        assertThat(exception.message, equalTo(expectedMessage))
        verify(exactly = 0) { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) }
    }

    @Test
    fun `GIVEN case-insensitive names WHEN getting genomic sequences THEN uses canonical names`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<SequenceData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        referenceGenomeSchemaMock = ReferenceGenomeSchema(
            nucleotideSequences = listOf(ReferenceSequenceSchema("Segment1")),
            genes = listOf(ReferenceSequenceSchema("Gene1")),
        )
        underTest = RhyDbQueryModel(
            rhyDbClient = rhyDbClientMock,
            rhyDbFilterExpressionMapper = rhyDbFilterExpressionMapperMock,
            referenceGenomeSchema = referenceGenomeSchemaMock,
            referenceGenome = referenceGenome,
            fastaHeaderTemplateParser = fastaHeaderTemplateParser,
            databaseConfig = testDatabaseConfig,
        )

        underTest.getGenomicSequence(
            sequenceFilters = sequenceFiltersRequest(sequenceFilters = emptyMap()),
            sequenceType = SequenceType.ALIGNED,
            sequenceNames = listOf("gEnE1"),
            rawFastaHeaderTemplate = "{primaryKey}",
            sequenceSymbolType = SequenceSymbolType.AMINO_ACID,
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(
                    RhyDbAction.genomicSequence(
                        type = SequenceType.ALIGNED,
                        sequenceNames = listOf("Gene1"),
                        additionalFields = listOf("primaryKey"),
                    ),
                    True,
                ),
            )
        }
    }

    @Test
    fun `getAggregated splits plain and computed fields into groupByFields and computedFields`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<AggregationData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        underTest.getAggregated(
            AggregatedFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                listOf(
                    PlainField("date"),
                    ComputedField("date", ScalarFunction.ISO_WEEK),
                ),
                OrderBySpec.EMPTY,
            ),
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(
                    RhyDbAction.aggregated(
                        groupByFields = listOf("date"),
                        computedFields = listOf(ComputedField("date", ScalarFunction.ISO_WEEK)),
                    ),
                    True,
                ),
            )
        }
    }

    @Test
    fun `getAggregated passes orderBy fields through unchanged for computed fields`() {
        val isoWeekField = ComputedField("date", ScalarFunction.ISO_WEEK)
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<AggregationData>>()) } returns Stream.empty()

        val orderByFields = OrderBySpec.ByFields(
            listOf(OrderByField(field = isoWeekField.outputColumnName, order = Order.ASCENDING)),
        )

        underTest.getAggregated(
            AggregatedFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                listOf(isoWeekField),
                orderByFields,
            ),
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(
                    RhyDbAction.aggregated(
                        groupByFields = emptyList(),
                        computedFields = listOf(isoWeekField),
                        orderByFields = orderByFields,
                    ),
                    True,
                ),
            )
        }
    }

    @Test
    fun `getAggregated splits plain and sublineage-inclusive lineage fields`() {
        every { rhyDbClientMock.sendQuery(any<RhyDbQuery<AggregationData>>()) } returns Stream.empty()
        every { rhyDbFilterExpressionMapperMock.map(any<CommonSequenceFilters>()) } returns True

        underTest.getAggregated(
            AggregatedFiltersRequest(
                emptyMap(),
                emptyList(),
                emptyList(),
                emptyList(),
                emptyList(),
                listOf(
                    PlainField("country"),
                    LineageWithSublineagesField("pangoLineage"),
                ),
                OrderBySpec.EMPTY,
            ),
        )

        verify {
            rhyDbClientMock.sendQuery(
                RhyDbQuery(
                    RhyDbAction.aggregated(
                        groupByFields = listOf("country"),
                        lineageFields = listOf(LineageWithSublineagesField("pangoLineage")),
                    ),
                    True,
                ),
            )
        }
    }

    companion object {
        @JvmStatic
        fun invalidSequenceNames() =
            Stream.of(
                Arguments.of(
                    "primaryKey",
                    SequenceSymbolType.NUCLEOTIDE,
                    "Unknown segment 'primaryKey', known segments are: segment1, segment2",
                ),
                Arguments.of(
                    "gene1",
                    SequenceSymbolType.NUCLEOTIDE,
                    "Unknown segment 'gene1', known segments are: segment1, segment2",
                ),
                Arguments.of(
                    "primaryKey",
                    SequenceSymbolType.AMINO_ACID,
                    "Unknown gene 'primaryKey', known genes are: gene1, gene2",
                ),
                Arguments.of(
                    "segment1",
                    SequenceSymbolType.AMINO_ACID,
                    "Unknown gene 'segment1', known genes are: gene1, gene2",
                ),
            )
    }
}
