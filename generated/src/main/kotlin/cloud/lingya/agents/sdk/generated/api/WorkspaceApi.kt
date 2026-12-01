package cloud.lingya.agents.sdk.generated.api

import cloud.lingya.agents.sdk.generated.infrastructure.CollectionFormats.*
import retrofit2.http.*
import retrofit2.Response
import okhttp3.RequestBody
import com.fasterxml.jackson.annotation.JsonProperty

import cloud.lingya.agents.sdk.generated.model.CodeMessage
import cloud.lingya.agents.sdk.generated.model.PreSignedReadUrl
import cloud.lingya.agents.sdk.generated.model.ValidationError
import cloud.lingya.agents.sdk.generated.model.WorkspaceArtifactList
import cloud.lingya.agents.sdk.generated.model.WorkspaceFileVersionPage

interface WorkspaceApi {
    /**
     * GET api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/workspace/files/preview
     * 创建工作区文件预览地址 / Create a workspace file preview URL
     * ### 使用场景 为工作区中的具体文件创建预览地址。  ### Use case Create a preview URL for a specific workspace file.  ### 前置条件 path 来自工作区列表且属于当前会话。  ### Prerequisites The path comes from the workspace list and belongs to the conversation.  ### 行为与副作用 生成临时读取授权。  ### Behavior and side effects Creates temporary read authorization.  ### 后续调用 在过期前使用 URL。  ### Next step Use the URL before it expires.  ### 接口摘要 创建工作区文件预览地址 / Create a workspace file preview URL  ### Operation summary 创建工作区文件预览地址 / Create a workspace file preview URL
     * Responses:
     *  - 200: 创建工作区文件预览地址 / Create a workspace file preview URL 的成功响应。 / Successful response for getWorkspaceFilePreview.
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
     * @param path 工作区相对文件路径。 / Workspace-relative file path.
     * @return [PreSignedReadUrl]
     */
    @GET("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/workspace/files/preview")
    suspend fun getWorkspaceFilePreview(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Query("path") path: kotlin.String): Response<PreSignedReadUrl>


    /**
    * enum for parameter orderDirection
    */
    enum class OrderDirectionListWorkspaceArtifacts(val value: kotlin.String) {
            @JsonProperty(value = "ASC") ASC("ASC"),
            @JsonProperty(value = "DESC") DESC("DESC"),
    }


    /**
    * enum for parameter orderNullHandling
    */
    enum class OrderNullHandlingListWorkspaceArtifacts(val value: kotlin.String) {
            @JsonProperty(value = "NATIVE") NATIVE("NATIVE"),
            @JsonProperty(value = "NULLS_FIRST") NULLS_FIRST("NULLS_FIRST"),
            @JsonProperty(value = "NULLS_LAST") NULLS_LAST("NULLS_LAST"),
    }

    /**
     * GET api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/workspace/files
     * 分页查询工作区制品 / List workspace artifacts
     * ### 使用场景 分页浏览会话工作区中的生成制品。  ### Use case Browse generated artifacts in a conversation workspace page by page.  ### 前置条件 渠道凭证和外部用户已配置，目标资源属于当前用户。  ### Prerequisites Channel credentials and the external user are configured, and the target resource belongs to that user.  ### 行为与副作用 只读，返回文件及非文件制品。  ### Behavior and side effects Read-only and returns file and non-file artifacts.  ### 后续调用 对文件路径请求预览，或展示非文件制品。  ### Next step Request previews for file paths or display non-file artifacts.  ### 接口摘要 分页查询工作区制品 / List workspace artifacts  ### Operation summary 分页查询工作区制品 / List workspace artifacts
     * Responses:
     *  - 200: 分页查询工作区制品 / List workspace artifacts 的成功响应。 / Successful response for listWorkspaceArtifacts.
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
     * @param current 从 0 开始的页码。 / Zero-based page index. (optional)
     * @param size 单页记录数。 / Number of records per page. (optional, default to 30)
     * @param orderBy 排序字段列表。 / Ordered list of sort fields. (optional)
     * @param orderDirection 排序方向。 / Sort direction. (optional, default to OrderDirection.ASC)
     * @param orderNullHandling 空值排序策略。 / Null ordering strategy. (optional, default to OrderNullHandling.NATIVE)
     * @param keyword 标题或正文检索关键字。 / Title or content search keyword. (optional)
     * @param prefix 工作区相对路径前缀。 / Workspace-relative path prefix. (optional)
     * @return [WorkspaceArtifactList]
     */
    @GET("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/workspace/files")
    suspend fun listWorkspaceArtifacts(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Query("current") current: kotlin.Int? = null, @Query("size") size: kotlin.Int? = 30, @Query("orderBy") orderBy: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null, @Query("orderDirection") orderDirection: OrderDirectionListWorkspaceArtifacts? = OrderDirectionListWorkspaceArtifacts.ASC, @Query("orderNullHandling") orderNullHandling: OrderNullHandlingListWorkspaceArtifacts? = OrderNullHandlingListWorkspaceArtifacts.NATIVE, @Query("keyword") keyword: kotlin.String? = null, @Query("prefix") prefix: kotlin.String? = null): Response<WorkspaceArtifactList>


    /**
    * enum for parameter orderDirection
    */
    enum class OrderDirectionListWorkspaceFileVersions(val value: kotlin.String) {
            @JsonProperty(value = "ASC") ASC("ASC"),
            @JsonProperty(value = "DESC") DESC("DESC"),
    }


    /**
    * enum for parameter orderNullHandling
    */
    enum class OrderNullHandlingListWorkspaceFileVersions(val value: kotlin.String) {
            @JsonProperty(value = "NATIVE") NATIVE("NATIVE"),
            @JsonProperty(value = "NULLS_FIRST") NULLS_FIRST("NULLS_FIRST"),
            @JsonProperty(value = "NULLS_LAST") NULLS_LAST("NULLS_LAST"),
    }

    /**
     * GET api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/workspace/files/versions
     * 查询工作区文件版本 / List workspace file versions
     * ### 使用场景 查看工作区文件的历史版本。  ### Use case List historical versions of workspace files.  ### 前置条件 path 来自工作区列表且属于当前会话。  ### Prerequisites The path comes from the workspace list and belongs to the conversation.  ### 行为与副作用 只读，分页返回版本、变更类型与提交来源。  ### Behavior and side effects Read-only; returns versions, change type, and commit source in pages.  ### 后续调用 用 fileId 或版本号对比并选择需要预览的版本。  ### Next step Compare fileId or version numbers and pick the version to preview.  ### 接口摘要 查询工作区文件版本 / List workspace file versions  ### Operation summary 查询工作区文件版本 / List workspace file versions
     * Responses:
     *  - 200: 查询工作区文件版本 / List workspace file versions 的成功响应。 / Successful response for listWorkspaceFileVersions.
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
     * @param path 工作区相对文件路径。 / Workspace-relative file path.
     * @param current 从 0 开始的页码。 / Zero-based page index. (optional)
     * @param size 单页记录数。 / Number of records per page. (optional, default to 30)
     * @param orderBy 排序字段列表。 / Ordered list of sort fields. (optional)
     * @param orderDirection 排序方向。 / Sort direction. (optional, default to OrderDirection.ASC)
     * @param orderNullHandling 空值排序策略。 / Null ordering strategy. (optional, default to OrderNullHandling.NATIVE)
     * @param keyword 标题或正文检索关键字。 / Title or content search keyword. (optional)
     * @param includeDeleted 字段 includeDeleted / include deleted field。 (optional, default to true)
     * @return [WorkspaceFileVersionPage]
     */
    @GET("api/agents/channel/openapi/v1/{channelId}/chat/conversations/{conversationId}/workspace/files/versions")
    suspend fun listWorkspaceFileVersions(@Path("channelId") channelId: kotlin.String, @Path("conversationId") conversationId: kotlin.String, @Query("path") path: kotlin.String, @Query("current") current: kotlin.Int? = null, @Query("size") size: kotlin.Int? = 30, @Query("orderBy") orderBy: @JvmSuppressWildcards kotlin.collections.List<kotlin.String>? = null, @Query("orderDirection") orderDirection: OrderDirectionListWorkspaceFileVersions? = OrderDirectionListWorkspaceFileVersions.ASC, @Query("orderNullHandling") orderNullHandling: OrderNullHandlingListWorkspaceFileVersions? = OrderNullHandlingListWorkspaceFileVersions.NATIVE, @Query("keyword") keyword: kotlin.String? = null, @Query("includeDeleted") includeDeleted: kotlin.Boolean? = true): Response<WorkspaceFileVersionPage>

}
