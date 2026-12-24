package cloud.lingya.agents.sdk.api

import cloud.lingya.agents.sdk.AgentsUserClient
import cloud.lingya.agents.sdk.bodyOrThrow
import cloud.lingya.agents.sdk.RequestOptions
import cloud.lingya.agents.sdk.DownloadResponse
import cloud.lingya.agents.sdk.filename
import cloud.lingya.agents.sdk.generated.api.MessagesApi as GeneratedMessagesApi
import cloud.lingya.agents.sdk.generated.model.*
import kotlinx.coroutines.flow.Flow

/**
 * messages 分组的 channel 绑定异步接口。 / Channel-bound asynchronous messages operations.
 *
 * `channelId` 来自根客户端，避免调用方法时传入与签名目标不一致的 channel。
 * / `channelId` comes from the root client so method calls cannot diverge from the signed channel.
 *
 * @author 思追(shaco)
 */
public class MessagesApi internal constructor(
    private val channelId: String,
    private val delegate: GeneratedMessagesApi,
    private val userClient: AgentsUserClient,
) {
    /**
     * 分页查询会话消息 / List conversation messages
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param current 从 0 开始的页码。 / Zero-based page index.
     * @param size 单页记录数。 / Number of records per page.
     * @param orderBy 排序字段列表。 / Ordered list of sort fields.
     * @param orderDirection 排序方向。 / Sort direction.
     * @param orderNullHandling 空值排序策略。 / Null ordering strategy.
     * @param keyword 标题或正文检索关键字。 / Title or content search keyword.
     * @param hideInlinedSteering 是否隐藏已由插队事件内联承载的插队消息；默认 false。 / Whether to hide steering messages already inlined into parent turn events; defaults to false.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun listConversationMessages(
        conversationId: kotlin.String,
        current: kotlin.Int? = null,
        size: kotlin.Int? = 30,
        orderBy: kotlin.collections.List<kotlin.String>? = null,
        orderDirection: GeneratedMessagesApi.OrderDirectionListConversationMessages? = GeneratedMessagesApi.OrderDirectionListConversationMessages.ASC,
        orderNullHandling: GeneratedMessagesApi.OrderNullHandlingListConversationMessages? = GeneratedMessagesApi.OrderNullHandlingListConversationMessages.NATIVE,
        keyword: kotlin.String? = null,
        hideInlinedSteering: kotlin.Boolean? = false,
    ): ConversationMessagePage = listConversationMessages(conversationId, current, size, orderBy, orderDirection, orderNullHandling, keyword, hideInlinedSteering, RequestOptions())
    public suspend fun listConversationMessages(
        conversationId: kotlin.String,
        current: kotlin.Int? = null,
        size: kotlin.Int? = 30,
        orderBy: kotlin.collections.List<kotlin.String>? = null,
        orderDirection: GeneratedMessagesApi.OrderDirectionListConversationMessages? = GeneratedMessagesApi.OrderDirectionListConversationMessages.ASC,
        orderNullHandling: GeneratedMessagesApi.OrderNullHandlingListConversationMessages? = GeneratedMessagesApi.OrderNullHandlingListConversationMessages.NATIVE,
        keyword: kotlin.String? = null,
        hideInlinedSteering: kotlin.Boolean? = false,
        requestOptions: RequestOptions,
    ): ConversationMessagePage =
        userClient.execute(requestOptions) { api -> api.messages.listConversationMessages(channelId, conversationId, current, size, orderBy, orderDirection, orderNullHandling, keyword, hideInlinedSteering).bodyOrThrow() }

    /**
     * 读取单条会话消息 / Get a conversation message
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param messageId 用户消息 ID；必须属于指定会话。 / User-message ID owned by the specified conversation.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun getConversationMessage(
        conversationId: kotlin.String,
        messageId: kotlin.String,
    ): ConversationMessage = getConversationMessage(conversationId, messageId, RequestOptions())
    public suspend fun getConversationMessage(
        conversationId: kotlin.String,
        messageId: kotlin.String,
        requestOptions: RequestOptions,
    ): ConversationMessage =
        userClient.execute(requestOptions) { api -> api.messages.getConversationMessage(channelId, conversationId, messageId).bodyOrThrow() }

    /**
     * 分页查询异步任务 / List asynchronous tasks
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param current 从 0 开始的页码。 / Zero-based page index.
     * @param size 单页记录数。 / Number of records per page.
     * @param orderBy 排序字段列表。 / Ordered list of sort fields.
     * @param orderDirection 排序方向。 / Sort direction.
     * @param orderNullHandling 空值排序策略。 / Null ordering strategy.
     * @param keyword 标题或正文检索关键字。 / Title or content search keyword.
     * @param status 状态过滤条件。 / Status filter.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun listConversationAsyncTasks(
        conversationId: kotlin.String,
        current: kotlin.Int? = null,
        size: kotlin.Int? = 30,
        orderBy: kotlin.collections.List<kotlin.String>? = null,
        orderDirection: GeneratedMessagesApi.OrderDirectionListConversationAsyncTasks? = GeneratedMessagesApi.OrderDirectionListConversationAsyncTasks.ASC,
        orderNullHandling: GeneratedMessagesApi.OrderNullHandlingListConversationAsyncTasks? = GeneratedMessagesApi.OrderNullHandlingListConversationAsyncTasks.NATIVE,
        keyword: kotlin.String? = null,
        status: kotlin.collections.List<kotlin.String>? = null,
    ): AsyncTaskPage = listConversationAsyncTasks(conversationId, current, size, orderBy, orderDirection, orderNullHandling, keyword, status, RequestOptions())
    public suspend fun listConversationAsyncTasks(
        conversationId: kotlin.String,
        current: kotlin.Int? = null,
        size: kotlin.Int? = 30,
        orderBy: kotlin.collections.List<kotlin.String>? = null,
        orderDirection: GeneratedMessagesApi.OrderDirectionListConversationAsyncTasks? = GeneratedMessagesApi.OrderDirectionListConversationAsyncTasks.ASC,
        orderNullHandling: GeneratedMessagesApi.OrderNullHandlingListConversationAsyncTasks? = GeneratedMessagesApi.OrderNullHandlingListConversationAsyncTasks.NATIVE,
        keyword: kotlin.String? = null,
        status: kotlin.collections.List<kotlin.String>? = null,
        requestOptions: RequestOptions,
    ): AsyncTaskPage =
        userClient.execute(requestOptions) { api -> api.messages.listConversationAsyncTasks(channelId, conversationId, current, size, orderBy, orderDirection, orderNullHandling, keyword, status).bodyOrThrow() }

    /**
     * 增量同步异步任务 / Sync asynchronous task updates
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param afterMessageId 通知消息同步游标。 / Notification-message sync cursor.
     * @param size 单页记录数。 / Number of records per page.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun syncConversationAsyncTasks(
        conversationId: kotlin.String,
        afterMessageId: kotlin.String? = null,
        size: kotlin.Int? = 50,
    ): AgentAsyncTaskSync = syncConversationAsyncTasks(conversationId, afterMessageId, size, RequestOptions())
    public suspend fun syncConversationAsyncTasks(
        conversationId: kotlin.String,
        afterMessageId: kotlin.String? = null,
        size: kotlin.Int? = 50,
        requestOptions: RequestOptions,
    ): AgentAsyncTaskSync =
        userClient.execute(requestOptions) { api -> api.messages.syncConversationAsyncTasks(channelId, conversationId, afterMessageId, size).bodyOrThrow() }

    /**
     * 读取异步任务 / Get an asynchronous task
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param asyncTaskId 异步任务 ID。 / Asynchronous task ID.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun getConversationAsyncTask(
        conversationId: kotlin.String,
        asyncTaskId: kotlin.String,
    ): AsyncTask = getConversationAsyncTask(conversationId, asyncTaskId, RequestOptions())
    public suspend fun getConversationAsyncTask(
        conversationId: kotlin.String,
        asyncTaskId: kotlin.String,
        requestOptions: RequestOptions,
    ): AsyncTask =
        userClient.execute(requestOptions) { api -> api.messages.getConversationAsyncTask(channelId, conversationId, asyncTaskId).bodyOrThrow() }

    /**
     * 分页查询子 Agent 任务 / List subagent tasks
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param current 从 0 开始的页码。 / Zero-based page index.
     * @param size 单页记录数。 / Number of records per page.
     * @param orderBy 排序字段列表。 / Ordered list of sort fields.
     * @param orderDirection 排序方向。 / Sort direction.
     * @param orderNullHandling 空值排序策略。 / Null ordering strategy.
     * @param keyword 标题或正文检索关键字。 / Title or content search keyword.
     * @param status 状态过滤条件。 / Status filter.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun listConversationSubagents(
        conversationId: kotlin.String,
        current: kotlin.Int? = null,
        size: kotlin.Int? = 30,
        orderBy: kotlin.collections.List<kotlin.String>? = null,
        orderDirection: GeneratedMessagesApi.OrderDirectionListConversationSubagents? = GeneratedMessagesApi.OrderDirectionListConversationSubagents.ASC,
        orderNullHandling: GeneratedMessagesApi.OrderNullHandlingListConversationSubagents? = GeneratedMessagesApi.OrderNullHandlingListConversationSubagents.NATIVE,
        keyword: kotlin.String? = null,
        status: kotlin.collections.List<kotlin.String>? = null,
    ): SubagentTaskPage = listConversationSubagents(conversationId, current, size, orderBy, orderDirection, orderNullHandling, keyword, status, RequestOptions())
    public suspend fun listConversationSubagents(
        conversationId: kotlin.String,
        current: kotlin.Int? = null,
        size: kotlin.Int? = 30,
        orderBy: kotlin.collections.List<kotlin.String>? = null,
        orderDirection: GeneratedMessagesApi.OrderDirectionListConversationSubagents? = GeneratedMessagesApi.OrderDirectionListConversationSubagents.ASC,
        orderNullHandling: GeneratedMessagesApi.OrderNullHandlingListConversationSubagents? = GeneratedMessagesApi.OrderNullHandlingListConversationSubagents.NATIVE,
        keyword: kotlin.String? = null,
        status: kotlin.collections.List<kotlin.String>? = null,
        requestOptions: RequestOptions,
    ): SubagentTaskPage =
        userClient.execute(requestOptions) { api -> api.messages.listConversationSubagents(channelId, conversationId, current, size, orderBy, orderDirection, orderNullHandling, keyword, status).bodyOrThrow() }

    /**
     * 增量同步子 Agent 状态 / Sync subagent task updates
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param cursor 子 Agent 状态同步游标。 / Subagent-state sync cursor.
     * @param size 单页记录数。 / Number of records per page.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun syncConversationSubagents(
        conversationId: kotlin.String,
        cursor: kotlin.String? = null,
        size: kotlin.Int? = 50,
    ): SubagentTaskSync = syncConversationSubagents(conversationId, cursor, size, RequestOptions())
    public suspend fun syncConversationSubagents(
        conversationId: kotlin.String,
        cursor: kotlin.String? = null,
        size: kotlin.Int? = 50,
        requestOptions: RequestOptions,
    ): SubagentTaskSync =
        userClient.execute(requestOptions) { api -> api.messages.syncConversationSubagents(channelId, conversationId, cursor, size).bodyOrThrow() }

    /**
     * 读取子 Agent 状态 / Get a subagent task
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param subagentTaskId 子 Agent 任务 ID。 / Subagent task ID.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun getConversationSubagent(
        conversationId: kotlin.String,
        subagentTaskId: kotlin.String,
    ): SubagentTask = getConversationSubagent(conversationId, subagentTaskId, RequestOptions())
    public suspend fun getConversationSubagent(
        conversationId: kotlin.String,
        subagentTaskId: kotlin.String,
        requestOptions: RequestOptions,
    ): SubagentTask =
        userClient.execute(requestOptions) { api -> api.messages.getConversationSubagent(channelId, conversationId, subagentTaskId).bodyOrThrow() }

    /**
     * 取消子 Agent 任务 / Cancel a subagent task
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param subagentTaskId 子 Agent 任务 ID。 / Subagent task ID.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun cancelConversationSubagent(
        conversationId: kotlin.String,
        subagentTaskId: kotlin.String,
    ): SubagentTask = cancelConversationSubagent(conversationId, subagentTaskId, RequestOptions())
    public suspend fun cancelConversationSubagent(
        conversationId: kotlin.String,
        subagentTaskId: kotlin.String,
        requestOptions: RequestOptions,
    ): SubagentTask =
        userClient.execute(requestOptions) { api -> api.messages.cancelConversationSubagent(channelId, conversationId, subagentTaskId).bodyOrThrow() }

    /**
     * 读取子 Agent 结果 / Get a subagent result
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param subagentTaskId 子 Agent 任务 ID。 / Subagent task ID.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun getConversationSubagentResult(
        conversationId: kotlin.String,
        subagentTaskId: kotlin.String,
    ): SubagentTaskResult = getConversationSubagentResult(conversationId, subagentTaskId, RequestOptions())
    public suspend fun getConversationSubagentResult(
        conversationId: kotlin.String,
        subagentTaskId: kotlin.String,
        requestOptions: RequestOptions,
    ): SubagentTaskResult =
        userClient.execute(requestOptions) { api -> api.messages.getConversationSubagentResult(channelId, conversationId, subagentTaskId).bodyOrThrow() }

    /**
     * 取消排队消息 / Cancel a queued message
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param messageId 用户消息 ID；必须属于指定会话。 / User-message ID owned by the specified conversation.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun cancelQueuedMessage(
        conversationId: kotlin.String,
        messageId: kotlin.String,
    ): ConversationMessage = cancelQueuedMessage(conversationId, messageId, RequestOptions())
    public suspend fun cancelQueuedMessage(
        conversationId: kotlin.String,
        messageId: kotlin.String,
        requestOptions: RequestOptions,
    ): ConversationMessage =
        userClient.execute(requestOptions) { api -> api.messages.cancelQueuedMessage(channelId, conversationId, messageId).bodyOrThrow() }

    /**
     * 调整排队消息 / Update a queued message
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param messageId 用户消息 ID；必须属于指定会话。 / User-message ID owned by the specified conversation.
     * @param input 调整排队消息 / Update a queued message 的强类型请求体。 / Typed request body for updateQueuedMessage.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun updateQueuedMessage(
        conversationId: kotlin.String,
        messageId: kotlin.String,
        input: AgentQueueActionInput,
    ): ConversationMessage = updateQueuedMessage(conversationId, messageId, input, RequestOptions())
    public suspend fun updateQueuedMessage(
        conversationId: kotlin.String,
        messageId: kotlin.String,
        input: AgentQueueActionInput,
        requestOptions: RequestOptions,
    ): ConversationMessage =
        userClient.execute(requestOptions) { api -> api.messages.updateQueuedMessage(channelId, conversationId, messageId, input).bodyOrThrow() }

    /**
     * 增量同步消息 / Sync conversation messages
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param afterMessageId 通知消息同步游标。 / Notification-message sync cursor.
     * @param size 单页记录数。 / Number of records per page.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun syncConversationMessages(
        conversationId: kotlin.String,
        afterMessageId: kotlin.String? = null,
        size: kotlin.Int? = 50,
    ): ConversationMessageSync = syncConversationMessages(conversationId, afterMessageId, size, RequestOptions())
    public suspend fun syncConversationMessages(
        conversationId: kotlin.String,
        afterMessageId: kotlin.String? = null,
        size: kotlin.Int? = 50,
        requestOptions: RequestOptions,
    ): ConversationMessageSync =
        userClient.execute(requestOptions) { api -> api.messages.syncConversationMessages(channelId, conversationId, afterMessageId, size).bodyOrThrow() }

    /**
     * 读取协作子会话 / Get a collaboration child conversation
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param childConversationId 字段 childConversationId / child conversation id field。
     * @param current 从 0 开始的页码。 / Zero-based page index.
     * @param size 单页记录数。 / Number of records per page.
     * @param orderBy 排序字段列表。 / Ordered list of sort fields.
     * @param orderDirection 排序方向。 / Sort direction.
     * @param orderNullHandling 空值排序策略。 / Null ordering strategy.
     * @param keyword 标题或正文检索关键字。 / Title or content search keyword.
     * @param hideInlinedSteering 是否隐藏已由插队事件内联承载的插队消息；默认 false。 / Whether to hide steering messages already inlined into parent turn events; defaults to false.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun getCollaborationChildConversation(
        conversationId: kotlin.String,
        childConversationId: kotlin.String,
        current: kotlin.Int? = null,
        size: kotlin.Int? = 30,
        orderBy: kotlin.collections.List<kotlin.String>? = null,
        orderDirection: GeneratedMessagesApi.OrderDirectionGetCollaborationChildConversation? = GeneratedMessagesApi.OrderDirectionGetCollaborationChildConversation.ASC,
        orderNullHandling: GeneratedMessagesApi.OrderNullHandlingGetCollaborationChildConversation? = GeneratedMessagesApi.OrderNullHandlingGetCollaborationChildConversation.NATIVE,
        keyword: kotlin.String? = null,
        hideInlinedSteering: kotlin.Boolean? = false,
    ): CollaborationChildConversation = getCollaborationChildConversation(conversationId, childConversationId, current, size, orderBy, orderDirection, orderNullHandling, keyword, hideInlinedSteering, RequestOptions())
    public suspend fun getCollaborationChildConversation(
        conversationId: kotlin.String,
        childConversationId: kotlin.String,
        current: kotlin.Int? = null,
        size: kotlin.Int? = 30,
        orderBy: kotlin.collections.List<kotlin.String>? = null,
        orderDirection: GeneratedMessagesApi.OrderDirectionGetCollaborationChildConversation? = GeneratedMessagesApi.OrderDirectionGetCollaborationChildConversation.ASC,
        orderNullHandling: GeneratedMessagesApi.OrderNullHandlingGetCollaborationChildConversation? = GeneratedMessagesApi.OrderNullHandlingGetCollaborationChildConversation.NATIVE,
        keyword: kotlin.String? = null,
        hideInlinedSteering: kotlin.Boolean? = false,
        requestOptions: RequestOptions,
    ): CollaborationChildConversation =
        userClient.execute(requestOptions) { api -> api.messages.getCollaborationChildConversation(channelId, conversationId, childConversationId, current, size, orderBy, orderDirection, orderNullHandling, keyword, hideInlinedSteering).bodyOrThrow() }

    /**
     * 批量读取协作子会话事件 / Get collaboration child events in batch
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param childConversationId 字段 childConversationId / child conversation id field。
     * @param input 批量读取协作子会话事件 / Get collaboration child events in batch 的强类型请求体。 / Typed request body for getCollaborationChildEventsBatch.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun getCollaborationChildEventsBatch(
        conversationId: kotlin.String,
        childConversationId: kotlin.String,
        input: AiChatEventsBatchInput,
    ): AiChatEventsBatch = getCollaborationChildEventsBatch(conversationId, childConversationId, input, RequestOptions())
    public suspend fun getCollaborationChildEventsBatch(
        conversationId: kotlin.String,
        childConversationId: kotlin.String,
        input: AiChatEventsBatchInput,
        requestOptions: RequestOptions,
    ): AiChatEventsBatch =
        userClient.execute(requestOptions) { api -> api.messages.getCollaborationChildEventsBatch(channelId, conversationId, childConversationId, input).bodyOrThrow() }

    /**
     * 增量同步协作子会话消息 / Sync collaboration child messages
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param childConversationId 字段 childConversationId / child conversation id field。
     * @param afterMessageId 通知消息同步游标。 / Notification-message sync cursor.
     * @param size 单页记录数。 / Number of records per page.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public suspend fun syncCollaborationChildMessages(
        conversationId: kotlin.String,
        childConversationId: kotlin.String,
        afterMessageId: kotlin.String? = null,
        size: kotlin.Int? = 50,
    ): ConversationMessageSync = syncCollaborationChildMessages(conversationId, childConversationId, afterMessageId, size, RequestOptions())
    public suspend fun syncCollaborationChildMessages(
        conversationId: kotlin.String,
        childConversationId: kotlin.String,
        afterMessageId: kotlin.String? = null,
        size: kotlin.Int? = 50,
        requestOptions: RequestOptions,
    ): ConversationMessageSync =
        userClient.execute(requestOptions) { api -> api.messages.syncCollaborationChildMessages(channelId, conversationId, childConversationId, afterMessageId, size).bodyOrThrow() }

}
