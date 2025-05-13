package com.adamglin.cowes.review.dify.dify

import com.adamglin.workflowapi.dify.Inputs
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DifyRequest(
    val inputs: Inputs,
    @SerialName("response_mode")
    val responseMode: ResponseMode = ResponseMode.Blocking,
    val user: String,
)

@Serializable
enum class ResponseMode {
    @SerialName("blocking")
    Blocking
}