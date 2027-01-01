# Eurex Exchange Cash Enhanced Trading Interface Fbe v15.0

Generated Java Flyweights parser for Eurex Cash Enhanced Trading Interface Fbe v15.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-xti-fbe-v15-0` builds package `omi.flyweights.eurex.t7.xti.fbe.v15_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApproveTesTradeRequest` | `messages.application` |  | 154 |
| `BroadcastErrorNotification` | `messages.application` |  | 22+ |
| `CrossRequest` | `messages.application` |  | 42 |
| `CrossRequestResponse` | `messages.application` |  | 58 |
| `DeleteAllOrderBroadcast` | `messages.application` |  | 114+ |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 58 |
| `DeleteAllOrderQuoteEventBroadcast` | `messages.application` |  | 82 |
| `DeleteAllOrderRequest` | `messages.application` |  | 66 |
| `DeleteAllOrderResponse` | `messages.application` |  | 82+ |
| `DeleteAllQuoteBroadcast` | `messages.application` |  | 98+ |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 66+ |
| `DeleteOrderBroadcast` | `messages.application` |  | 178 |
| `DeleteOrderNrResponse` | `messages.application` |  | 122 |
| `DeleteOrderResponse` | `messages.application` |  | 138 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 114 |
| `DeleteTesTradeRequest` | `messages.application` |  | 58 |
| `EnterTesTradeRequest` | `messages.application` |  | 106+ |
| `ExtendedDeletionReport` | `messages.application` |  | 338 |
| `ForcedLogoutNotification` | `messages.application` |  | 12+ |
| `ForcedUserLogoutNotification` | `messages.application` |  | 17+ |
| `Heartbeat` | `messages.application` |  | 10 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `InquireEnrichmentRuleIdListRequest` | `messages.application` |  | 34 |
| `InquireEnrichmentRuleIdListResponse` | `messages.application` |  | 50+ |
| `InquireOverallRiskLimitsRequest` | `messages.application` |  | 26 |
| `InquirePreTradeRiskLimitsRequest` | `messages.application` |  | 34 |
| `InquireSessionListRequest` | `messages.application` |  | 18 |
| `InquireSessionListResponse` | `messages.application` |  | 34+ |
| `InquireUserRequest` | `messages.application` |  | 34 |
| `InquireUserResponse` | `messages.application` |  | 50+ |
| `IssuerNotification` | `messages.application` |  | 122 |
| `IssuerSecurityStateChangeRequest` | `messages.application` |  | 42+ |
| `IssuerSecurityStateChangeResponse` | `messages.application` |  | 58 |
| `LegalNotificationBroadcast` | `messages.application` |  | 45+ |
| `LogonRequest` | `messages.application` |  | 90 |
| `LogonRequestEncrypted` | `messages.application` |  | 746 |
| `LogonResponse` | `messages.application` |  | 96+ |
| `LogoutRequest` | `messages.application` |  | 18 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `MassQuoteRequest` | `messages.application` |  | 66+ |
| `MassQuoteResponse` | `messages.application` |  | 74+ |
| `ModifyOrderNrResponse` | `messages.application` |  | 146+ |
| `ModifyOrderRequest` | `messages.application` |  | 266 |
| `ModifyOrderResponse` | `messages.application` |  | 170+ |
| `ModifyOrderShortRequest` | `messages.application` |  | 122 |
| `ModifyTesTradeRequest` | `messages.application` |  | 98+ |
| `NewOrderNrResponse` | `messages.application` |  | 114+ |
| `NewOrderRequest` | `messages.application` |  | 258 |
| `NewOrderResponse` | `messages.application` |  | 146+ |
| `NewOrderShortRequest` | `messages.application` |  | 114 |
| `NewsBroadcast` | `messages.application` |  | 300+ |
| `OrderExecNotification` | `messages.application` |  | 170+ |
| `OrderExecReportBroadcast` | `messages.application` |  | 362+ |
| `OrderExecResponse` | `messages.application` |  | 178+ |
| `OtcResponse` | `messages.application` |  | 50 |
| `OtcUploadBroadcast` | `messages.application` |  | 202+ |
| `OtcUploadRequest` | `messages.application` |  | 154+ |
| `OverallRiskLimitsDefinitionRequest` | `messages.application` |  | 42+ |
| `OverallRiskLimitsDefinitionResponse` | `messages.application` |  | 34 |
| `OverallRiskLimitsReport` | `messages.application` |  | 66+ |
| `PartyActionReport` | `messages.application` |  | 74 |
| `PartyEntitlementsUpdateReport` | `messages.application` |  | 82 |
| `PingRequest` | `messages.application` |  | 26 |
| `PingResponse` | `messages.application` |  | 58 |
| `PreTradeRiskLimitResponse` | `messages.application` |  | 74+ |
| `PreTradeRiskLimitsDefinitionRequest` | `messages.application` |  | 34+ |
| `QuoteActivationNotification` | `messages.application` |  | 82+ |
| `QuoteActivationRequest` | `messages.application` |  | 50 |
| `QuoteActivationResponse` | `messages.application` |  | 66+ |
| `QuoteExecutionReport` | `messages.application` |  | 74+ |
| `Reject` | `messages.application` |  | 57+ |
| `RetransmitMeMessageRequest` | `messages.application` |  | 58 |
| `RetransmitMeMessageResponse` | `messages.application` |  | 66 |
| `RetransmitRequest` | `messages.application` |  | 42 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `ReverseTesTradeRequest` | `messages.application` |  | 34 |
| `RfqBroadcast` | `messages.application` |  | 98 |
| `RfqRejectNotification` | `messages.application` |  | 98 |
| `RfqRejectRequest` | `messages.application` |  | 50 |
| `RfqReplyNotification` | `messages.application` |  | 130 |
| `RfqReplyRequest` | `messages.application` |  | 82 |
| `RfqReplyResponse` | `messages.application` |  | 58 |
| `RfqRequest` | `messages.application` |  | 50 |
| `RfqResponse` | `messages.application` |  | 58 |
| `RfqSpecialistIssuerBroadcast` | `messages.application` |  | 106 |
| `RiskNotificationBroadcast` | `messages.application` |  | 82 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 50 |
| `ServiceAvailabilityMarketBroadcast` | `messages.application` |  | 34 |
| `SingleQuoteRequest` | `messages.application` |  | 154 |
| `SpecialistDeleteAllOrderBroadcast` | `messages.application` |  | 82+ |
| `SpecialistInstrumentEventNotification` | `messages.application` |  | 82 |
| `SpecialistOrderBookNotification` | `messages.application` |  | 258+ |
| `SpecialistSecurityStateChangeRequest` | `messages.application` |  | 34 |
| `SpecialistSecurityStateChangeResponse` | `messages.application` |  | 58 |
| `StatusBroadcast` | `messages.application` |  | 42 |
| `SubscribeRequest` | `messages.application` |  | 26 |
| `SubscribeResponse` | `messages.application` |  | 34 |
| `TesApproveBroadcast` | `messages.application` |  | 212+ |
| `TesBroadcast` | `messages.application` |  | 154+ |
| `TesDeleteBroadcast` | `messages.application` |  | 82 |
| `TesExecutionBroadcast` | `messages.application` |  | 66 |
| `TesResponse` | `messages.application` |  | 50 |
| `TesReversalBroadcast` | `messages.application` |  | 58 |
| `TesTradeBroadcast` | `messages.application` |  | 474 |
| `TesTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `ThrottleUpdateNotification` | `messages.application` |  | 26 |
| `TmTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TradeBroadcast` | `messages.application` |  | 498 |
| `TradingActionRequest` | `messages.application` |  | 34 |
| `TradingActionResponse` | `messages.application` |  | 34+ |
| `TradingSessionStatusBroadcast` | `messages.application` |  | 90 |
| `TrailingStopUpdateNotification` | `messages.application` |  | 154 |
| `UnsubscribeRequest` | `messages.application` |  | 26 |
| `UnsubscribeResponse` | `messages.application` |  | 26 |
| `UserLoginRequest` | `messages.application` |  | 58 |
| `UserLoginRequestEncrypted` | `messages.application` |  | 706 |
| `UserLoginResponse` | `messages.application` |  | 26 |
| `UserLogoutRequest` | `messages.application` |  | 26 |
| `UserLogoutResponse` | `messages.application` |  | 26 |
| `XetraEnLightCreateDealNotification` | `messages.application` |  | 234+ |
| `XetraEnLightDealResponse` | `messages.application` |  | 98 |
| `XetraEnLightDealStatusNotification` | `messages.application` |  | 58 |
| `XetraEnLightDeleteAllQuoteNotification` | `messages.application` |  | 42 |
| `XetraEnLightDeleteAllQuoteRequest` | `messages.application` |  | 26 |
| `XetraEnLightEnterQuoteRequest` | `messages.application` |  | 154 |
| `XetraEnLightHitQuoteRequest` | `messages.application` |  | 154 |
| `XetraEnLightNegotiationNotification` | `messages.application` |  | 266 |
| `XetraEnLightNegotiationRequesterNotification` | `messages.application` |  | 522+ |
| `XetraEnLightNegotiationStatusNotification` | `messages.application` |  | 74 |
| `XetraEnLightOpenNegotiationNotification` | `messages.application` |  | 290 |
| `XetraEnLightOpenNegotiationRequest` | `messages.application` |  | 330+ |
| `XetraEnLightOpenNegotiationRequesterNotification` | `messages.application` |  | 394+ |
| `XetraEnLightQuoteNotification` | `messages.application` |  | 186 |
| `XetraEnLightQuoteRequesterNotification` | `messages.application` |  | 74+ |
| `XetraEnLightQuoteResponse` | `messages.application` |  | 58 |
| `XetraEnLightQuoteSnapshotNotification` | `messages.application` |  | 42+ |
| `XetraEnLightQuoteSnapshotRequest` | `messages.application` |  | 18 |
| `XetraEnLightQuotingStatusRequest` | `messages.application` |  | 42 |
| `XetraEnLightResponse` | `messages.application` |  | 26 |
| `XetraEnLightStatusBroadcast` | `messages.application` |  | 42 |
| `XetraEnLightUpdateNegotiationRequest` | `messages.application` |  | 298+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-xti-fbe-v15-0:build
```

