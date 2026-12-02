package org.genspectrum.lapis.controller

import org.genspectrum.lapis.request.AggregatedFiltersRequest
import org.genspectrum.lapis.request.DetailsFiltersRequest
import org.genspectrum.lapis.request.MRCASequenceFiltersRequest
import org.genspectrum.lapis.request.MutationProportionsRequest
import org.genspectrum.lapis.request.MutationsField
import org.genspectrum.lapis.request.OrderByField
import org.genspectrum.lapis.request.OrderBySpec
import org.genspectrum.lapis.request.PhyloTreeSequenceFiltersRequest
import org.genspectrum.lapis.request.PlainField
import org.genspectrum.lapis.request.SequenceFiltersRequest
import org.genspectrum.lapis.request.SequenceFiltersRequestWithGenes
import org.genspectrum.lapis.request.SequenceFiltersRequestWithSegments
import org.genspectrum.lapis.request.toOrderBySpec
import org.genspectrum.lapis.response.MutationData
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder

fun sequenceFiltersRequest(
    sequenceFilters: Map<String, String>,
    orderByFields: List<OrderByField> = emptyList(),
    includeReference: Boolean = false,
) = SequenceFiltersRequest(
    sequenceFilters = sequenceFilters.mapValues { listOf(it.value) },
    nucleotideMutations = emptyList(),
    aminoAcidMutations = emptyList(),
    nucleotideInsertions = emptyList(),
    aminoAcidInsertions = emptyList(),
    orderByFields = orderByFields.toOrderBySpec(),
    includeReference = includeReference,
)

fun mutationProportionsRequest(
    sequenceFilters: Map<String, String> = emptyMap(),
    minProportion: Double? = null,
    fields: List<MutationsField> = emptyList(),
    orderByFields: OrderBySpec = OrderBySpec.EMPTY,
) = MutationProportionsRequest(
    sequenceFilters = sequenceFilters.mapValues { listOf(it.value) },
    nucleotideMutations = emptyList(),
    aminoAcidMutations = emptyList(),
    nucleotideInsertions = emptyList(),
    aminoAcidInsertions = emptyList(),
    fields = fields,
    minProportion = minProportion,
    orderByFields = orderByFields,
)

fun aggregatedFiltersRequest(
    sequenceFilters: Map<String, String>,
    fields: List<String> = emptyList(),
) = AggregatedFiltersRequest(
    sequenceFilters.mapValues { listOf(it.value) },
    emptyList(),
    emptyList(),
    emptyList(),
    emptyList(),
    fields.map { PlainField(it) },
    OrderBySpec.EMPTY,
)

fun detailsFiltersRequest(
    sequenceFilters: Map<String, String>,
    fields: List<String> = emptyList(),
) = DetailsFiltersRequest(
    sequenceFilters.mapValues { listOf(it.value) },
    emptyList(),
    emptyList(),
    emptyList(),
    emptyList(),
    fields.map { PlainField(it) },
    OrderBySpec.EMPTY,
)

fun phyloTreeSequenceFiltersRequest(
    sequenceFilters: Map<String, String>,
    phyloTreeField: String,
) = PhyloTreeSequenceFiltersRequest(
    sequenceFilters.mapValues { listOf(it.value) },
    emptyList(),
    emptyList(),
    emptyList(),
    emptyList(),
    OrderBySpec.EMPTY,
    null,
    null,
    phyloTreeField = phyloTreeField,
)

fun mrcaSequenceFiltersRequest(
    sequenceFilters: Map<String, String>,
    phyloTreeField: String,
    printNodesNotInTree: Boolean = false,
) = MRCASequenceFiltersRequest(
    sequenceFilters.mapValues { listOf(it.value) },
    emptyList(),
    emptyList(),
    emptyList(),
    emptyList(),
    OrderBySpec.EMPTY,
    null,
    null,
    phyloTreeField = phyloTreeField,
    printNodesNotInTree = printNodesNotInTree,
)

fun sequenceFiltersRequestWithArrayValuedFilters(
    sequenceFilters: Map<String, List<String>>,
    fields: List<String> = emptyList(),
) = AggregatedFiltersRequest(
    sequenceFilters,
    emptyList(),
    emptyList(),
    emptyList(),
    emptyList(),
    fields.map { PlainField(it) },
    OrderBySpec.EMPTY,
)

fun sequenceFiltersRequestWithSegments(
    sequenceFilters: Map<String, String>,
    segments: List<String> = emptyList(),
    includeReference: Boolean = false,
) = SequenceFiltersRequestWithSegments(
    sequenceFilters = sequenceFilters.mapValues { listOf(it.value) },
    nucleotideMutations = emptyList(),
    aminoAcidMutations = emptyList(),
    nucleotideInsertions = emptyList(),
    aminoAcidInsertions = emptyList(),
    segments = segments,
    orderByFields = OrderBySpec.EMPTY,
    includeReference = includeReference,
)

fun sequenceFiltersRequestWithGenes(
    sequenceFilters: Map<String, String>,
    genes: List<String> = emptyList(),
    includeReference: Boolean = false,
) = SequenceFiltersRequestWithGenes(
    sequenceFilters = sequenceFilters.mapValues { listOf(it.value) },
    nucleotideMutations = emptyList(),
    aminoAcidMutations = emptyList(),
    nucleotideInsertions = emptyList(),
    aminoAcidInsertions = emptyList(),
    genes = genes,
    orderByFields = OrderBySpec.EMPTY,
    includeReference = includeReference,
)

fun mutationData(
    sequenceName: String? = null,
    position: Int? = null,
    mutationFrom: String? = null,
    mutationTo: String? = null,
) = MutationData(
    count = null,
    coverage = null,
    proportion = null,
    sequenceName = sequenceName,
    mutationFrom = mutationFrom,
    mutationTo = mutationTo,
    position = position,
)

fun MockHttpServletRequestBuilder.withFieldsQuery(fields: List<String>?) =
    fields?.fold(this) { request, field -> request.queryParam("fields", field) } ?: this

fun MockHttpServletRequestBuilder.withPhyloTreeFieldQuery(phyloTreeField: String?) =
    phyloTreeField?.let { this.queryParam("phyloTreeField", it) } ?: this

fun MockHttpServletRequestBuilder.withFieldsParam(fields: List<String>?) =
    fields?.fold(this) { request, field -> request.param("fields", field) } ?: this

fun MockHttpServletRequestBuilder.withPhyloTreeFieldParam(phyloTreeField: String?) =
    phyloTreeField?.let { this.param("phyloTreeField", it) } ?: this

fun getFieldsAsJsonPart(fields: List<String>?) =
    fields
        ?.joinToString { "\"$it\"" }
        ?.let { ", \"fields\": [$it]" }
        ?: ""

fun getPhyloTreeFieldAsJsonPart(phyloTreeField: String?) = phyloTreeField?.let { ", \"phyloTreeField\": \"$it\"" } ?: ""
