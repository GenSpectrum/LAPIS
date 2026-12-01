package org.genspectrum.lapis.controller.middleware

import org.genspectrum.lapis.util.tryToGuessTheType
import org.springframework.core.ResolvableType
import org.springframework.http.HttpInputMessage
import org.springframework.http.HttpOutputMessage
import org.springframework.http.MediaType
import org.springframework.http.converter.AbstractHttpMessageConverter
import org.springframework.http.converter.FormHttpMessageConverter
import org.springframework.stereotype.Component
import org.springframework.util.MultiValueMap
import tools.jackson.databind.ObjectMapper

@Component
class JacksonFormHttpMessageConverter(
    private val objectMapper: ObjectMapper,
) : AbstractHttpMessageConverter<Any>(MediaType.APPLICATION_FORM_URLENCODED) {
    private val formHttpMessageConverter = FormHttpMessageConverter()

    override fun canWrite(
        clazz: Class<*>,
        mediaType: MediaType?,
    ): Boolean = false

    override fun supports(clazz: Class<*>): Boolean = true

    override fun writeInternal(
        t: Any,
        outputMessage: HttpOutputMessage,
    ): Unit = throw NotImplementedError("This class should never need to write.")

    override fun readInternal(
        clazz: Class<out Any>,
        inputMessage: HttpInputMessage,
    ): Any {
        val multiValueMap = readFormData(inputMessage)

        val mapValues = multiValueMap.mapValues(::tryToGuessTheType)

        val json = objectMapper.writeValueAsString(mapValues)

        return objectMapper.readValue(json, clazz)
    }

    /**
     * [FormHttpMessageConverter.read] is declared to return [Any], but its contract guarantees a
     * `MultiValueMap<String, String>` when the requested [ResolvableType] is a [MultiValueMap].
     * We confine that knowledge (and the unavoidable cast) to this single helper.
     */
    private fun readFormData(inputMessage: HttpInputMessage): MultiValueMap<String, String> {
        val type = ResolvableType.forClassWithGenerics(
            MultiValueMap::class.java,
            String::class.java,
            String::class.java,
        )

        @Suppress("UNCHECKED_CAST")
        return formHttpMessageConverter.read(type, inputMessage, null) as MultiValueMap<String, String>
    }
}
