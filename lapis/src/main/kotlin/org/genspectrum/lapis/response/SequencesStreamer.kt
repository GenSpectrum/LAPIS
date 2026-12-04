package org.genspectrum.lapis.response

import jakarta.servlet.http.HttpServletResponse
import org.genspectrum.lapis.controller.LapisMediaType.TEXT_X_FASTA
import org.genspectrum.lapis.controller.middleware.SequencesDataFormat
import org.genspectrum.lapis.model.SequencesResponse
import org.genspectrum.lapis.rhydb.DataVersion
import org.genspectrum.lapis.rhydb.setHeaderOn
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import tools.jackson.databind.ObjectMapper
import tools.jackson.databind.node.NullNode
import java.nio.charset.Charset

@Component
class SequencesStreamer(
    private val dataVersion: DataVersion,
    private val objectMapper: ObjectMapper,
) {
    fun stream(
        sequencesResponse: SequencesResponse,
        response: HttpServletResponse,
        sequencesDataFormat: SequencesDataFormat,
    ) {
        dataVersion.setHeaderOn(response)

        when (sequencesDataFormat) {
            SequencesDataFormat.FASTA -> streamFasta(response, sequencesResponse)
            SequencesDataFormat.JSON -> streamJson(response, sequencesResponse)
            SequencesDataFormat.NDJSON -> streamNdjson(response, sequencesResponse)
        }
    }

    private fun streamFasta(
        response: HttpServletResponse,
        sequencesResponse: SequencesResponse,
    ) {
        if (response.contentType == null) {
            response.contentType = MediaType(TEXT_X_FASTA, Charset.defaultCharset()).toString()
        }

        response.outputStream.writer().use { outputStream ->
            sequencesResponse.sequenceData.use { inputStream ->
                streamAndLogDisconnect("sequence FASTA") {
                    sequencesResponse.referenceRecord?.let { referenceRecord ->
                        for (sequenceName in sequencesResponse.requestedSequenceNames) {
                            val fastaHeader = sequencesResponse.referenceFastaHeader(sequenceName)
                            outputStream.appendLine(
                                ">$fastaHeader\n${referenceRecord.getValue(sequenceName).asString()}",
                            )
                        }
                    }
                    inputStream.forEach {
                        for (sequenceName in sequencesResponse.requestedSequenceNames) {
                            val sequence = it[sequenceName]
                            if (sequence == null || sequence == NullNode.instance) {
                                continue
                            }

                            val fastaHeader = sequencesResponse.fastaHeaderTemplate.fillTemplate(
                                values = it,
                                sequenceName = sequenceName,
                            )
                            outputStream.appendLine(">$fastaHeader\n${sequence.asString()}")
                        }
                    }
                }
            }
        }
    }

    private fun streamJson(
        response: HttpServletResponse,
        sequencesResponse: SequencesResponse,
    ) {
        if (response.contentType == null) {
            response.contentType = MediaType(MediaType.APPLICATION_JSON, Charset.defaultCharset()).toString()
        }

        sequencesResponse.sequenceData.use { inputStream ->
            var isFirstEntry = true
            response.outputStream.writer().use { outputStream ->
                streamAndLogDisconnect("sequence JSON") {
                    outputStream.append('[')
                    sequencesResponse.referenceRecord?.let {
                        isFirstEntry = false
                        outputStream.append(objectMapper.writeValueAsString(it))
                    }
                    inputStream.forEach {
                        if (isFirstEntry) {
                            isFirstEntry = false
                        } else {
                            outputStream.append(',')
                        }
                        outputStream.append(objectMapper.writeValueAsString(it))
                    }
                    outputStream.append(']')
                }
            }
        }
    }

    private fun streamNdjson(
        response: HttpServletResponse,
        sequencesResponse: SequencesResponse,
    ) {
        if (response.contentType == null) {
            response.contentType = MediaType(MediaType.APPLICATION_NDJSON, Charset.defaultCharset()).toString()
        }

        response.outputStream.writer().use { outputStream ->
            sequencesResponse.sequenceData.use { inputStream ->
                streamAndLogDisconnect("sequence NDJSON") {
                    sequencesResponse.referenceRecord?.let {
                        outputStream.appendLine(objectMapper.writeValueAsString(it))
                    }
                    inputStream.forEach { outputStream.appendLine(objectMapper.writeValueAsString(it)) }
                }
            }
        }
    }
}
