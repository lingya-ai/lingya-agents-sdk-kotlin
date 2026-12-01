package cloud.lingya.agents.sdk.api

import cloud.lingya.agents.sdk.generated.api.ConversationsApi as GeneratedConversationsApi
import cloud.lingya.agents.sdk.generated.model.*
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import cloud.lingya.agents.sdk.RequestOptions
import cloud.lingya.agents.sdk.DownloadResponse

/**
 * conversations 分组的 Java 友好阻塞接口。 / Java-friendly blocking conversations operations.
 *
 * @author 思追(shaco)
 */
public class BlockingConversationsApi internal constructor(
    private val delegate: ConversationsApi,
) {
    /**
     * 删除会话 / Delete a conversation
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun deleteConversation(
        conversationId: kotlin.String,
    ): Unit = runBlocking {
        delegate.deleteConversation(conversationId)
    }

    public fun deleteConversation(
        conversationId: kotlin.String,
        requestOptions: RequestOptions,
    ): Unit = runBlocking { delegate.deleteConversation(conversationId, requestOptions) }
    /**
     * 读取会话摘要 / Get conversation summary
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun getConversationSummary(
        conversationId: kotlin.String,
    ): ConversationSummary = runBlocking {
        delegate.getConversationSummary(conversationId)
    }

    public fun getConversationSummary(
        conversationId: kotlin.String,
        requestOptions: RequestOptions,
    ): ConversationSummary = runBlocking { delegate.getConversationSummary(conversationId, requestOptions) }
    /**
     * 读取上下文占用 / Get context usage
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun getConversationContextUsage(
        conversationId: kotlin.String,
    ): ConversationContextUsage = runBlocking {
        delegate.getConversationContextUsage(conversationId)
    }

    public fun getConversationContextUsage(
        conversationId: kotlin.String,
        requestOptions: RequestOptions,
    ): ConversationContextUsage = runBlocking { delegate.getConversationContextUsage(conversationId, requestOptions) }
    /**
     * 分页查询会话 / List conversations
     *
     * @param current 从 0 开始的页码。 / Zero-based page index.
     * @param size 单页记录数。 / Number of records per page.
     * @param status 状态过滤条件。 / Status filter.
     * @param keyword 标题或正文检索关键字。 / Title or content search keyword.
     * @param groupFilter 字段 groupFilter / group filter field。
     * @param groupId groupFilter 为 GROUP 时必填。 / Required when groupFilter is GROUP.
     * @param pinned 置顶筛选；为空表示不筛选。 / Pinned filter; empty means no filter.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun listConversations(
        current: kotlin.Int? = 0,
        size: kotlin.Int? = 30,
        status: GeneratedConversationsApi.StatusListConversations? = GeneratedConversationsApi.StatusListConversations.ACTIVE,
        keyword: kotlin.String? = null,
        groupFilter: GeneratedConversationsApi.GroupFilterListConversations? = GeneratedConversationsApi.GroupFilterListConversations.ALL,
        groupId: kotlin.Long? = null,
        pinned: kotlin.Boolean? = null,
    ): ConversationSummaryList = runBlocking {
        delegate.listConversations(current, size, status, keyword, groupFilter, groupId, pinned)
    }

    public fun listConversations(
        current: kotlin.Int? = 0,
        size: kotlin.Int? = 30,
        status: GeneratedConversationsApi.StatusListConversations? = GeneratedConversationsApi.StatusListConversations.ACTIVE,
        keyword: kotlin.String? = null,
        groupFilter: GeneratedConversationsApi.GroupFilterListConversations? = GeneratedConversationsApi.GroupFilterListConversations.ALL,
        groupId: kotlin.Long? = null,
        pinned: kotlin.Boolean? = null,
        requestOptions: RequestOptions,
    ): ConversationSummaryList = runBlocking { delegate.listConversations(current, size, status, keyword, groupFilter, groupId, pinned, requestOptions) }
    /**
     * 查询活动会话 / List active conversations
     *
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun listActiveConversations(
    ): ConversationIds = runBlocking {
        delegate.listActiveConversations()
    }

    public fun listActiveConversations(
        requestOptions: RequestOptions,
    ): ConversationIds = runBlocking { delegate.listActiveConversations(requestOptions) }
    /**
     * 查询未读会话 / List unread conversations
     *
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun listUnreadConversations(
    ): ConversationIds = runBlocking {
        delegate.listUnreadConversations()
    }

    public fun listUnreadConversations(
        requestOptions: RequestOptions,
    ): ConversationIds = runBlocking { delegate.listUnreadConversations(requestOptions) }
    /**
     * 批量查询会话活动 / Query conversation activities
     *
     * @param input 批量查询会话活动 / Query conversation activities 的强类型请求体。 / Typed request body for queryConversationActivities.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun queryConversationActivities(
        input: ConversationActivityBatchInput,
    ): ConversationActivityList = runBlocking {
        delegate.queryConversationActivities(input)
    }

    public fun queryConversationActivities(
        input: ConversationActivityBatchInput,
        requestOptions: RequestOptions,
    ): ConversationActivityList = runBlocking { delegate.queryConversationActivities(input, requestOptions) }
    /**
     * 推进会话已读游标 / Mark a conversation as read
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param input 推进会话已读游标 / Mark a conversation as read 的强类型请求体。 / Typed request body for markConversationRead.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun markConversationRead(
        conversationId: kotlin.String,
        input: ConversationReadReceiptInput,
    ): ConversationReadReceipt = runBlocking {
        delegate.markConversationRead(conversationId, input)
    }

    public fun markConversationRead(
        conversationId: kotlin.String,
        input: ConversationReadReceiptInput,
        requestOptions: RequestOptions,
    ): ConversationReadReceipt = runBlocking { delegate.markConversationRead(conversationId, input, requestOptions) }
    /**
     * 读取会话统计 / Get conversation statistics
     *
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun getConversationStats(
    ): ConversationStats = runBlocking {
        delegate.getConversationStats()
    }

    public fun getConversationStats(
        requestOptions: RequestOptions,
    ): ConversationStats = runBlocking { delegate.getConversationStats(requestOptions) }
    /**
     * 读取会话标题 / Get conversation title
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun getConversationTitle(
        conversationId: kotlin.String,
    ): ConversationTitle = runBlocking {
        delegate.getConversationTitle(conversationId)
    }

    public fun getConversationTitle(
        conversationId: kotlin.String,
        requestOptions: RequestOptions,
    ): ConversationTitle = runBlocking { delegate.getConversationTitle(conversationId, requestOptions) }
    /**
     * 更新会话标题 / Update conversation title
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param input 更新会话标题 / Update conversation title 的强类型请求体。 / Typed request body for updateConversationTitle.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun updateConversationTitle(
        conversationId: kotlin.String,
        input: ConversationTitleInput,
    ): ConversationMetadata = runBlocking {
        delegate.updateConversationTitle(conversationId, input)
    }

    public fun updateConversationTitle(
        conversationId: kotlin.String,
        input: ConversationTitleInput,
        requestOptions: RequestOptions,
    ): ConversationMetadata = runBlocking { delegate.updateConversationTitle(conversationId, input, requestOptions) }
    /**
     * 更新会话状态 / Update conversation status
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param input 更新会话状态 / Update conversation status 的强类型请求体。 / Typed request body for updateConversationStatus.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun updateConversationStatus(
        conversationId: kotlin.String,
        input: ConversationStatusInput,
    ): Unit = runBlocking {
        delegate.updateConversationStatus(conversationId, input)
    }

    public fun updateConversationStatus(
        conversationId: kotlin.String,
        input: ConversationStatusInput,
        requestOptions: RequestOptions,
    ): Unit = runBlocking { delegate.updateConversationStatus(conversationId, input, requestOptions) }
    /**
     * 查询会话分组 / List conversation groups
     *
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun listConversationGroups(
    ): ConversationGroupList = runBlocking {
        delegate.listConversationGroups()
    }

    public fun listConversationGroups(
        requestOptions: RequestOptions,
    ): ConversationGroupList = runBlocking { delegate.listConversationGroups(requestOptions) }
    /**
     * 创建会话分组 / Create conversation group
     *
     * @param input 创建会话分组 / Create conversation group 的强类型请求体。 / Typed request body for createConversationGroup.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun createConversationGroup(
        input: ConversationGroupNameInput,
    ): ConversationGroup = runBlocking {
        delegate.createConversationGroup(input)
    }

    public fun createConversationGroup(
        input: ConversationGroupNameInput,
        requestOptions: RequestOptions,
    ): ConversationGroup = runBlocking { delegate.createConversationGroup(input, requestOptions) }
    /**
     * 重命名会话分组 / Rename conversation group
     *
     * @param groupId 字段 groupId / group id field。
     * @param input 重命名会话分组 / Rename conversation group 的强类型请求体。 / Typed request body for renameConversationGroup.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun renameConversationGroup(
        groupId: kotlin.Long,
        input: ConversationGroupNameInput,
    ): ConversationGroup = runBlocking {
        delegate.renameConversationGroup(groupId, input)
    }

    public fun renameConversationGroup(
        groupId: kotlin.Long,
        input: ConversationGroupNameInput,
        requestOptions: RequestOptions,
    ): ConversationGroup = runBlocking { delegate.renameConversationGroup(groupId, input, requestOptions) }
    /**
     * 删除会话分组 / Delete conversation group
     *
     * @param groupId 字段 groupId / group id field。
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun deleteConversationGroup(
        groupId: kotlin.Long,
    ): ConversationGroupDeleted = runBlocking {
        delegate.deleteConversationGroup(groupId)
    }

    public fun deleteConversationGroup(
        groupId: kotlin.Long,
        requestOptions: RequestOptions,
    ): ConversationGroupDeleted = runBlocking { delegate.deleteConversationGroup(groupId, requestOptions) }
    /**
     * 移动会话分组 / Move conversation to group
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param input 移动会话分组 / Move conversation to group 的强类型请求体。 / Typed request body for moveConversationToGroup.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun moveConversationToGroup(
        conversationId: kotlin.String,
        input: UpdateConversationGroupInput,
    ): ConversationMetadata = runBlocking {
        delegate.moveConversationToGroup(conversationId, input)
    }

    public fun moveConversationToGroup(
        conversationId: kotlin.String,
        input: UpdateConversationGroupInput,
        requestOptions: RequestOptions,
    ): ConversationMetadata = runBlocking { delegate.moveConversationToGroup(conversationId, input, requestOptions) }
    /**
     * 查询会话日程 / List conversation schedules
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param page 分页信息 / page metadata。
     * @param size 单页记录数。 / Number of records per page.
     * @param includeTerminal 字段 includeTerminal / include terminal field。
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun listConversationSchedules(
        conversationId: kotlin.String,
        page: kotlin.Int? = 0,
        size: kotlin.Int? = 20,
        includeTerminal: kotlin.Boolean? = false,
    ): ConversationSchedulePage = runBlocking {
        delegate.listConversationSchedules(conversationId, page, size, includeTerminal)
    }

    public fun listConversationSchedules(
        conversationId: kotlin.String,
        page: kotlin.Int? = 0,
        size: kotlin.Int? = 20,
        includeTerminal: kotlin.Boolean? = false,
        requestOptions: RequestOptions,
    ): ConversationSchedulePage = runBlocking { delegate.listConversationSchedules(conversationId, page, size, includeTerminal, requestOptions) }
    /**
     * 读取日程详情 / Get a conversation schedule
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param scheduleUk 字段 scheduleUk / schedule uk field。
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun getConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
    ): ConversationSchedule = runBlocking {
        delegate.getConversationSchedule(conversationId, scheduleUk)
    }

    public fun getConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        requestOptions: RequestOptions,
    ): ConversationSchedule = runBlocking { delegate.getConversationSchedule(conversationId, scheduleUk, requestOptions) }
    /**
     * 编辑日程 / Update a conversation schedule
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param scheduleUk 字段 scheduleUk / schedule uk field。
     * @param input 编辑日程 / Update a conversation schedule 的强类型请求体。 / Typed request body for updateConversationSchedule.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun updateConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        input: UpdateConversationScheduleInput,
    ): ConversationSchedule = runBlocking {
        delegate.updateConversationSchedule(conversationId, scheduleUk, input)
    }

    public fun updateConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        input: UpdateConversationScheduleInput,
        requestOptions: RequestOptions,
    ): ConversationSchedule = runBlocking { delegate.updateConversationSchedule(conversationId, scheduleUk, input, requestOptions) }
    /**
     * 查询日程触发记录 / List schedule fire history
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param scheduleUk 字段 scheduleUk / schedule uk field。
     * @param page 分页信息 / page metadata。
     * @param size 单页记录数。 / Number of records per page.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun listConversationScheduleFires(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        page: kotlin.Int? = 0,
        size: kotlin.Int? = 20,
    ): ConversationScheduleFirePage = runBlocking {
        delegate.listConversationScheduleFires(conversationId, scheduleUk, page, size)
    }

    public fun listConversationScheduleFires(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        page: kotlin.Int? = 0,
        size: kotlin.Int? = 20,
        requestOptions: RequestOptions,
    ): ConversationScheduleFirePage = runBlocking { delegate.listConversationScheduleFires(conversationId, scheduleUk, page, size, requestOptions) }
    /**
     * 暂停日程 / Pause a conversation schedule
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param scheduleUk 字段 scheduleUk / schedule uk field。
     * @param input 暂停日程 / Pause a conversation schedule 的强类型请求体。 / Typed request body for pauseConversationSchedule.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun pauseConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        input: PauseConversationScheduleInput,
    ): ConversationSchedule = runBlocking {
        delegate.pauseConversationSchedule(conversationId, scheduleUk, input)
    }

    public fun pauseConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        input: PauseConversationScheduleInput,
        requestOptions: RequestOptions,
    ): ConversationSchedule = runBlocking { delegate.pauseConversationSchedule(conversationId, scheduleUk, input, requestOptions) }
    /**
     * 恢复日程 / Resume a conversation schedule
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param scheduleUk 字段 scheduleUk / schedule uk field。
     * @param input 恢复日程 / Resume a conversation schedule 的强类型请求体。 / Typed request body for resumeConversationSchedule.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun resumeConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        input: ResumeConversationScheduleInput,
    ): ConversationSchedule = runBlocking {
        delegate.resumeConversationSchedule(conversationId, scheduleUk, input)
    }

    public fun resumeConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        input: ResumeConversationScheduleInput,
        requestOptions: RequestOptions,
    ): ConversationSchedule = runBlocking { delegate.resumeConversationSchedule(conversationId, scheduleUk, input, requestOptions) }
    /**
     * 取消日程 / Cancel a conversation schedule
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @param scheduleUk 字段 scheduleUk / schedule uk field。
     * @param input 取消日程 / Cancel a conversation schedule 的强类型请求体。 / Typed request body for cancelConversationSchedule.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun cancelConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        input: CancelConversationScheduleInput,
    ): ConversationSchedule = runBlocking {
        delegate.cancelConversationSchedule(conversationId, scheduleUk, input)
    }

    public fun cancelConversationSchedule(
        conversationId: kotlin.String,
        scheduleUk: kotlin.String,
        input: CancelConversationScheduleInput,
        requestOptions: RequestOptions,
    ): ConversationSchedule = runBlocking { delegate.cancelConversationSchedule(conversationId, scheduleUk, input, requestOptions) }
    /**
     * 查询可引用会话 / List referenceable conversations
     *
     * @param currentConversationId 字段 currentConversationId / current conversation id field。
     * @param query 用户问题 / user query。
     * @param limit 字段 limit / limit field。
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun listConversationReferenceCandidates(
        currentConversationId: kotlin.String? = null,
        query: kotlin.String? = null,
        limit: kotlin.Int? = 20,
    ): ConversationReferenceCandidateList = runBlocking {
        delegate.listConversationReferenceCandidates(currentConversationId, query, limit)
    }

    public fun listConversationReferenceCandidates(
        currentConversationId: kotlin.String? = null,
        query: kotlin.String? = null,
        limit: kotlin.Int? = 20,
        requestOptions: RequestOptions,
    ): ConversationReferenceCandidateList = runBlocking { delegate.listConversationReferenceCandidates(currentConversationId, query, limit, requestOptions) }
    /**
     * 读取执行状态 / Get conversation execution state
     *
     * @param conversationId 会话 ID；必须属于当前外部用户。 / Conversation ID owned by the current external user.
     * @return 契约定义的强类型响应。 / The typed response defined by the contract.
     */
    public fun getConversationExecution(
        conversationId: kotlin.String,
    ): ConversationExecutionState = runBlocking {
        delegate.getConversationExecution(conversationId)
    }

    public fun getConversationExecution(
        conversationId: kotlin.String,
        requestOptions: RequestOptions,
    ): ConversationExecutionState = runBlocking { delegate.getConversationExecution(conversationId, requestOptions) }
}
