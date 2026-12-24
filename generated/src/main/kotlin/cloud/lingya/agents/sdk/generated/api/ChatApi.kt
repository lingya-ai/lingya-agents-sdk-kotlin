package cloud.lingya.agents.sdk.generated.api

import cloud.lingya.agents.sdk.generated.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.fasterxml.jackson.annotation.JsonProperty

import cloud.lingya.agents.sdk.generated.model.AgentGoal
import cloud.lingya.agents.sdk.generated.model.AgentGoalHistory
import cloud.lingya.agents.sdk.generated.model.AgentGoalRefInput
import cloud.lingya.agents.sdk.generated.model.AgentGoalView
import cloud.lingya.agents.sdk.generated.model.AiChatInput
import cloud.lingya.agents.sdk.generated.model.AiChatStreamInput
import cloud.lingya.agents.sdk.generated.model.AiChatSubmission
import cloud.lingya.agents.sdk.generated.model.ChatStreamProbeEvent
import cloud.lingya.agents.sdk.generated.model.ChatStreamProbeInput
import cloud.lingya.agents.sdk.generated.model.CodeMessage
import cloud.lingya.agents.sdk.generated.model.EditAgentGoalInput
import cloud.lingya.agents.sdk.generated.model.SpeechTranscription
import cloud.lingya.agents.sdk.generated.model.SpeechTranscriptionInput
import cloud.lingya.agents.sdk.generated.model.ValidationError

interface ChatApi {
    /**
     * POST api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal/clear
     * 清除目标 / Clear goal
     * ### 使用场景 携带目标标识与版本，清除目标并保留墓碑。  ### Use case Clear the identified goal at the expected revision and preserve its tombstone.  ### 前置条件 有效渠道身份；会话资源必须属于当前用户。  ### Prerequisites Valid channel identity; conversation resources must belong to the current user.  ### 行为与副作用 携带目标标识与版本，清除目标并保留墓碑。  ### Behavior and side effects Clear the identified goal at the expected revision and preserve its tombstone.  ### 后续调用 根据返回的权威状态更新客户端。  ### Next step Update the client using the returned authoritative state.  ### 接口摘要 清除目标 / Clear goal  ### Operation summary 清除目标 / Clear goal
     * Responses:
     *  - 201: 清除目标 / Clear goal 的成功响应。 / Successful response for clearGoal.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 409: 接口错误。 / API error.
     *  - 410: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param agentGoalRefInput 清除目标 / Clear goal 的 JSON 请求参数。 / JSON request parameters for clearGoal.
     * @return [AgentGoal]
     */
    @POST("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal/clear")
    suspend fun clearGoal(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Body agentGoalRefInput: AgentGoalRefInput): Response<AgentGoal>

    /**
     * POST api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/compact
     * 压缩会话上下文 / Compact conversation context
     * ### 使用场景 上下文接近模型上限或用户要求时触发压缩。  ### Use case Trigger context compaction near the model limit or on explicit user request.  ### 前置条件 渠道凭证和外部用户已配置，目标资源属于当前用户。  ### Prerequisites Channel credentials and the external user are configured, and the target resource belongs to that user.  ### 行为与副作用 异步安排上下文压缩。  ### Behavior and side effects Schedules asynchronous context compaction.  ### 后续调用 轮询上下文占用或等待相关事件。  ### Next step Poll context usage or wait for related events.  ### 接口摘要 压缩会话上下文 / Compact conversation context  ### Operation summary 压缩会话上下文 / Compact conversation context
     * Responses:
     *  - 202: 压缩会话上下文 / Compact conversation context 的成功响应。 / Successful response for compactConversation.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param force 是否忽略当前阈值并强制压缩。 / Whether to compact regardless of the current threshold. (optional, default to true)
     * @return [Unit]
     */
    @POST("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/compact")
    suspend fun compactConversation(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Query("force") force: kotlin.Boolean? = true): Response<Unit>

    /**
     * POST api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}
     * 向已有会话提交消息 / Submit a message to an existing conversation
     * ### 使用场景 在已有会话中提交下一轮用户消息。  ### Use case Submit the next user turn to an existing conversation.  ### 前置条件 渠道凭证和外部用户已配置，目标资源属于当前用户。  ### Prerequisites Channel credentials and the external user are configured, and the target resource belongs to that user.  ### 行为与副作用 创建新消息并安排继续执行。  ### Behavior and side effects Creates a new message and schedules continued execution.  ### 后续调用 订阅该 messageId 的 SSE 或稍后补取事件。  ### Next step Subscribe to SSE for the messageId or recover its events later.  ### 接口摘要 向已有会话提交消息 / Submit a message to an existing conversation  ### Operation summary 向已有会话提交消息 / Submit a message to an existing conversation
     * Responses:
     *  - 201: 向已有会话提交消息 / Submit a message to an existing conversation 的成功响应。 / Successful response for continueChat.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 409: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param aiChatInput 向已有会话提交消息 / Submit a message to an existing conversation 的 JSON 请求参数。 / JSON request parameters for continueChat.
     * @return [AiChatSubmission]
     */
    @POST("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}")
    suspend fun continueChat(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Body aiChatInput: AiChatInput): Response<AiChatSubmission>

    /**
     * POST api/agents/channel/openapi/v1/{channelId}/chat
     * 创建会话并提交消息 / Create a conversation and submit a message
     * ### 使用场景 创建新会话并提交第一条用户消息。  ### Use case Create a conversation and submit its first user message.  ### 前置条件 已读取配置；引用的文件已经确认上传。  ### Prerequisites Configuration has been read and referenced files are confirmed uploads.  ### 行为与副作用 创建会话和消息，并安排 Agent 执行。  ### Behavior and side effects Creates a conversation and message and schedules Agent execution.  ### 后续调用 使用返回的 conversationId 和 messageId 订阅 SSE。  ### Next step Use the returned conversationId and messageId to subscribe to SSE.  ### 接口摘要 创建会话并提交消息 / Create a conversation and submit a message  ### Operation summary 创建会话并提交消息 / Create a conversation and submit a message
     * Responses:
     *  - 201: 创建会话并提交消息 / Create a conversation and submit a message 的成功响应。 / Successful response for createChat.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 409: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param aiChatInput 创建会话并提交消息 / Create a conversation and submit a message 的 JSON 请求参数。 / JSON request parameters for createChat.
     * @return [AiChatSubmission]
     */
    @POST("api/agents/channel/openapi/v1/{channelId}/chat")
    suspend fun createChat(@Path("channelId") channelId: kotlin.String, @Body aiChatInput: AiChatInput): Response<AiChatSubmission>

    /**
     * PATCH api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal
     * 编辑目标 / Edit goal
     * ### 使用场景 携带 goalId 和 goalRevision 更新目标正文，不改变激活状态；陈旧版本返回 409，失效目标返回 410。  ### Use case Update the objective with goalId and goalRevision without changing activation; stale revisions return 409 and invalidated goals return 410.  ### 前置条件 有效渠道身份；会话资源必须属于当前用户。  ### Prerequisites Valid channel identity; conversation resources must belong to the current user.  ### 行为与副作用 携带 goalId 和 goalRevision 更新目标正文，不改变激活状态；陈旧版本返回 409，失效目标返回 410。  ### Behavior and side effects Update the objective with goalId and goalRevision without changing activation; stale revisions return 409 and invalidated goals return 410.  ### 后续调用 根据返回的权威状态更新客户端。  ### Next step Update the client using the returned authoritative state.  ### 接口摘要 编辑目标 / Edit goal  ### Operation summary 编辑目标 / Edit goal
     * Responses:
     *  - 200: 编辑目标 / Edit goal 的成功响应。 / Successful response for editGoal.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 409: 接口错误。 / API error.
     *  - 410: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param editAgentGoalInput 编辑目标 / Edit goal 的 JSON 请求参数。 / JSON request parameters for editGoal.
     * @return [AgentGoal]
     */
    @PATCH("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal")
    suspend fun editGoal(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Body editAgentGoalInput: EditAgentGoalInput): Response<AgentGoal>

    /**
     * GET api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal
     * 读取当前目标 / Get current goal
     * ### 使用场景 无当前目标时返回 goal&#x3D;null。  ### Use case Return goal&#x3D;null when no current goal exists.  ### 前置条件 有效渠道身份；会话资源必须属于当前用户。  ### Prerequisites Valid channel identity; conversation resources must belong to the current user.  ### 行为与副作用 无当前目标时返回 goal&#x3D;null。  ### Behavior and side effects Return goal&#x3D;null when no current goal exists.  ### 后续调用 根据返回的权威状态更新客户端。  ### Next step Update the client using the returned authoritative state.  ### 接口摘要 读取当前目标 / Get current goal  ### Operation summary 读取当前目标 / Get current goal
     * Responses:
     *  - 200: 读取当前目标 / Get current goal 的成功响应。 / Successful response for getGoal.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @return [AgentGoalView]
     */
    @GET("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal")
    suspend fun getGoal(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String): Response<AgentGoalView>

    /**
     * GET api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal/history
     * 查询目标历史 / Get goal history
     * ### 使用场景 分页读取当前会话的目标历史。  ### Use case Read paged goal history for the conversation.  ### 前置条件 有效渠道身份；会话资源必须属于当前用户。  ### Prerequisites Valid channel identity; conversation resources must belong to the current user.  ### 行为与副作用 分页读取当前会话的目标历史。  ### Behavior and side effects Read paged goal history for the conversation.  ### 后续调用 根据返回的权威状态更新客户端。  ### Next step Update the client using the returned authoritative state.  ### 接口摘要 查询目标历史 / Get goal history  ### Operation summary 查询目标历史 / Get goal history
     * Responses:
     *  - 200: 查询目标历史 / Get goal history 的成功响应。 / Successful response for getGoalHistory.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param page 分页信息 / page metadata。 (optional, default to 0)
     * @param size 单页记录数。 / Number of records per page. (optional, default to 20)
     * @return [AgentGoalHistory]
     */
    @GET("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal/history")
    suspend fun getGoalHistory(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Query("page") page: kotlin.Int? = 0, @Query("size") size: kotlin.Int? = 20): Response<AgentGoalHistory>

    /**
     * DELETE api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/interrupt
     * 中断会话执行 / Interrupt conversation execution
     * ### 使用场景 用户主动停止正在执行的会话。  ### Use case Stop an actively executing conversation at the user&#39;s request.  ### 前置条件 渠道凭证和外部用户已配置，目标资源属于当前用户。  ### Prerequisites Channel credentials and the external user are configured, and the target resource belongs to that user.  ### 行为与副作用 请求终止当前执行；已完成输出不会回滚。  ### Behavior and side effects Requests termination of active execution; completed output is not rolled back.  ### 后续调用 查询活动状态或消息详情确认终态。  ### Next step Query activity or message detail to confirm the terminal state.  ### 接口摘要 中断会话执行 / Interrupt conversation execution  ### Operation summary 中断会话执行 / Interrupt conversation execution
     * Responses:
     *  - 200: 中断会话执行 / Interrupt conversation execution 的成功响应。 / Successful response for interruptConversation.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @return [Unit]
     */
    @DELETE("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/interrupt")
    suspend fun interruptConversation(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String): Response<Unit>

    /**
     * POST api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal/pause
     * 暂停目标 / Pause goal
     * ### 使用场景 携带目标标识与版本，暂停并撤销自动续跑授权。  ### Use case Pause the identified goal at the expected revision and revoke automatic continuation.  ### 前置条件 有效渠道身份；会话资源必须属于当前用户。  ### Prerequisites Valid channel identity; conversation resources must belong to the current user.  ### 行为与副作用 携带目标标识与版本，暂停并撤销自动续跑授权。  ### Behavior and side effects Pause the identified goal at the expected revision and revoke automatic continuation.  ### 后续调用 根据返回的权威状态更新客户端。  ### Next step Update the client using the returned authoritative state.  ### 接口摘要 暂停目标 / Pause goal  ### Operation summary 暂停目标 / Pause goal
     * Responses:
     *  - 201: 暂停目标 / Pause goal 的成功响应。 / Successful response for pauseGoal.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 409: 接口错误。 / API error.
     *  - 410: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param agentGoalRefInput 暂停目标 / Pause goal 的 JSON 请求参数。 / JSON request parameters for pauseGoal.
     * @return [AgentGoal]
     */
    @POST("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal/pause")
    suspend fun pauseGoal(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Body agentGoalRefInput: AgentGoalRefInput): Response<AgentGoal>

    /**
     * POST api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal/resume
     * 恢复目标 / Resume goal
     * ### 使用场景 携带目标标识与版本，恢复目标并重新授予自动续跑授权。  ### Use case Resume the identified goal at the expected revision and authorize automatic continuation.  ### 前置条件 有效渠道身份；会话资源必须属于当前用户。  ### Prerequisites Valid channel identity; conversation resources must belong to the current user.  ### 行为与副作用 携带目标标识与版本，恢复目标并重新授予自动续跑授权。  ### Behavior and side effects Resume the identified goal at the expected revision and authorize automatic continuation.  ### 后续调用 根据返回的权威状态更新客户端。  ### Next step Update the client using the returned authoritative state.  ### 接口摘要 恢复目标 / Resume goal  ### Operation summary 恢复目标 / Resume goal
     * Responses:
     *  - 201: 恢复目标 / Resume goal 的成功响应。 / Successful response for resumeGoal.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 409: 接口错误。 / API error.
     *  - 410: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param agentGoalRefInput 恢复目标 / Resume goal 的 JSON 请求参数。 / JSON request parameters for resumeGoal.
     * @return [AgentGoal]
     */
    @POST("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/goal/resume")
    suspend fun resumeGoal(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Body agentGoalRefInput: AgentGoalRefInput): Response<AgentGoal>

    /**
     * POST api/agents/channel/openapi/v1/{channelId}/chat/speech/transcriptions
     * 转写已上传音频 / Transcribe an uploaded audio file
     * ### 使用场景 把已上传的音频文件转写为文本。  ### Use case Transcribe an uploaded audio file into text.  ### 前置条件 fileId 是当前用户已上传且仍可访问的文件；租户已配置可用的 ASR，且音频格式与大小在限制内。  ### Prerequisites fileId is a file uploaded by the current user and still accessible; the tenant has a usable ASR configuration and the audio format and size are within limits.  ### 行为与副作用 创建转写任务或同步返回结果；state 为 RUNNING 时表示仍在处理。  ### Behavior and side effects Creates a transcription task or returns the result synchronously; state RUNNING means processing is still in progress.  ### 后续调用 按 state 读取 text 或 failureCode，必要时用相同 clientRequestId 重试。  ### Next step Read text or failureCode according to state, and retry with the same clientRequestId when needed.  ### 接口摘要 转写已上传音频 / Transcribe an uploaded audio file  ### Operation summary 转写已上传音频 / Transcribe an uploaded audio file
     * Responses:
     *  - 201: 转写已上传音频 / Transcribe an uploaded audio file 的成功响应。 / Successful response for transcribeSpeech.
     *  - 401: 接口错误。 / API error.
     *  - 403: 接口错误。 / API error.
     *  - 413: 接口错误。 / API error.
     *  - 422: 参数校验错误。 / Validation error.
     *  - 429: 接口错误。 / API error.
     *  - 500: 接口错误。 / API error.
     *  - 503: 接口错误。 / API error.
     *
     * @param channelId Agent OpenAPI 渠道 UUID。 / Agent OpenAPI channel UUID.
     * @param speechTranscriptionInput 转写已上传音频 / Transcribe an uploaded audio file 的 JSON 请求参数。 / JSON request parameters for transcribeSpeech.
     * @return [SpeechTranscription]
     */
    @POST("api/agents/channel/openapi/v1/{channelId}/chat/speech/transcriptions")
    suspend fun transcribeSpeech(@Path("channelId") channelId: kotlin.String, @Body speechTranscriptionInput: SpeechTranscriptionInput): Response<SpeechTranscription>

}
