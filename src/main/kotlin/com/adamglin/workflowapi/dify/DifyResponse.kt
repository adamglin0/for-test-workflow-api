package com.adamglin.workflowapi.dify

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WorkflowResponse(
    @SerialName("workflow_run_id") val workflowRunId: String,
    @SerialName("task_id") val taskId: String,
    val data: WorkflowData
)

@Serializable
data class WorkflowData(
    val id: String,
    @SerialName("workflow_id") val workflowId: String,
    val status: String,
    val outputs: Result,
    val error: String?,
    @SerialName("elapsed_time") val elapsedTime: Double,
    @SerialName("total_tokens") val totalTokens: Int,
    @SerialName("total_steps") val totalSteps: Int,
    @SerialName("created_at") val createdAt: Long,
    @SerialName("finished_at") val finishedAt: Long
)

@Serializable
data class Result(
    val result: String
)