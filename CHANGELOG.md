# Changelog

## 1.1.0 - 2026-12-01

- Contract 1.1.0 covers all 79 OpenAPI-channel operations (was 64).
- Add conversation schedules: `conversations.listConversationSchedules`, `getConversationSchedule`, `listConversationScheduleFires`, `pauseConversationSchedule`, `resumeConversationSchedule`, `updateConversationSchedule` and `cancelConversationSchedule`.
- Add `chat.transcribeSpeech`, collaboration child reads (`getCollaborationChildConversation`, `getCollaborationChildEventsBatch`, `syncCollaborationChildMessages`), `conversations.getConversationExecution`, `messages.updateQueuedMessage`, `workspace.listWorkspaceFileVersions` and `conversations.listConversationReferenceCandidates`.
- Models: `AiChatInput` gains `referenceConversations`, `conversationGroupId` and `clientMessageId`; `AgentsConfig` gains `conversationSchedule`, `speech` and `asrConfigId`; `ConversationMessage` gains `executionStartedTime`, `terminalTime` and `placement`; `ConversationUserMessage.text` is nullable and gains `referenceConversations`; `WorkspaceFile` gains `contentMd5`/`contentSha256` and nullable `mimeType`; `SubagentTask` gains `kind`; `SubagentTaskSync` gains collaboration fields; `GeneratePreSignedUrlInput` gains `metadata`.
- SSE: add the `user-steer` event and `createdTime` on `user-query`; `end` gains `conflictPaths` and `createdTime`.
- Conversation listing gains the `pinned` filter.

## 1.0.0 - 2026-10-23

- First stable release against contract 1.0.0; the HTTP base path is unchanged.
- Presigned uploads: add `sizeBytes` to `GeneratePreSignedUrlInput` and `uploadMethod`, `formFields`, `maximumBytes` to `GeneratePreSignedUrlOutput`.
- Align models with the server: `ReturnedReference.citationType`, `TaskSummary {id, content, status}`, `WorkspaceFile.fileId`, `WorkspaceNonFileArtifact.htmlPageAuthoringMode`, `AiChatErrorBriefEvent.terminalReason` and `AiChatUserQueryBriefEvent.executionType`.
- Breaking: remove fields the server never returns (`AiChatFileRef.fileName`, `SubagentTask.progressPercent`, stale `TaskProgressExtensionContent` action-target fields).

## 0.7.0 - 2026-10-20

- Add coroutine/blocking request-option overloads, cancellable authentication, owned SSE/WebSocket subscriptions, unified errors, diagnostics and download metadata.
- Add identity-bound HMAC/token construction, suspending fresh-token callbacks, cancellation and blocking facade support; disable token retries and redirects.
- Align with contract v0.1.7: add token issuance, goals, groups, conversation summary, message sync and message plan status.
- Correct chat modes, pagination, title metadata responses and dynamic message metadata; remove unavailable sharing and internal model events.

## 0.5.0 - 2026-09-27

- Sync contract v0.1.5 and expose async task sync plus subagent list, sync, detail, result, and cancellation APIs.
- Regenerate public API interfaces and models against the current contract schemas.

## 0.4.0 - 2026-09-16

- Rename the primary API to `AgentsClient`, `AgentsUserClient`, `ApiException`, and unprefixed group facades.
- Keep the 0.3.x `Lingya*` names as deprecated compatibility aliases.
- Rewrite the README as a usage-only bilingual guide.

## 0.3.0 - 2026-09-15

- Bind `channelId` once and expose all 46 operations through grouped coroutine and Java blocking facades.
- Retain generated Retrofit APIs as a deprecated low-level migration path until 1.0.
- Generate the public facades from the contract operation manifest.

## 0.2.0 - 2026-09-15

- Move the public Kotlin package from `ai.lingya.agents.sdk` to `cloud.lingya.agents.sdk` so the source namespace matches the verified `lingya.cloud` Maven namespace.
- Keep the Maven coordinates at `cloud.lingya:lingya-agents-sdk`.

## 0.1.0 - 2026-09-14

- Add generated coroutine APIs and models for all 46 public Agent channel operations.
- Add HMAC-SHA256-V1 request signing and user-scoped clients.
- Add a streaming SSE API with forward-compatible unknown event handling.
- Align generated Agent configuration models with contract 0.1.1 and the deployed service response.
- Add opt-in live verification for signed paging, gateway SSE, and a cleaned-up real chat lifecycle.
- Assert live coverage of all 46 published method/path pairs, including explicit domain errors for state-dependent resources.
- Align the upload example and generated contract with contract 0.1.2's registered `ai-chat-attachments` module.
