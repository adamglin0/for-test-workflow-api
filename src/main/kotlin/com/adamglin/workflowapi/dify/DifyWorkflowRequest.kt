@file:OptIn(ExperimentalSerializationApi::class)

package com.adamglin.workflowapi.dify

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonIgnoreUnknownKeys

@Serializable
@JsonIgnoreUnknownKeys
data class Inputs(
    @SerialName("pr_title")
    val prTitle: String,
    @SerialName("old_path")
    val oldPath: String,
    @SerialName("new_path")
    val newPath: String,
    val diff: String,
)
