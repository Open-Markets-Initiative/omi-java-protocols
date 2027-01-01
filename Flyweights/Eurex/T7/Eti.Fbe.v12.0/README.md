# Eurex Exchange Enhanced Trading Interface Fbe v12.0

Generated Java Flyweights parser for Eurex Enhanced Trading Interface Fbe v12.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-eti-fbe-v12-0` builds package `omi.flyweights.eurex.t7.eti.fbe.v12_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddComplexInstrumentRequest` | `messages.application` |  | 58+ |
| `AddComplexInstrumentResponse` | `messages.application` |  | 114+ |
| `AddFlexibleInstrumentRequest` | `messages.application` |  | 66 |
| `AddFlexibleInstrumentResponse` | `messages.application` |  | 98 |
| `AddScaledSimpleInstrumentRequest` | `messages.application` |  | 34 |
| `AddScaledSimpleInstrumentResponse` | `messages.application` |  | 98 |
| `AmendBasketTradeRequest` | `messages.application` |  | 90+ |
| `ApproveBasketTradeRequest` | `messages.application` |  | 106+ |
| `ApproveReverseTesTradeRequest` | `messages.application` |  | 66 |
| `ApproveTesTradeRequest` | `messages.application` |  | 258 |
| `BasketApproveBroadcast` | `messages.application` |  | 122+ |
| `BasketBroadcast` | `messages.application` |  | 122+ |
| `BasketDeleteBroadcast` | `messages.application` |  | 90 |
| `BasketExecutionBroadcast` | `messages.application` |  | 90+ |
| `BasketResponse` | `messages.application` |  | 50 |
| `BroadcastErrorNotification` | `messages.application` |  | 22+ |
| `ClipDeletionNotification` | `messages.application` |  | 106 |
| `ClipExecutionNotification` | `messages.application` |  | 122+ |
| `ClipResponse` | `messages.application` |  | 82+ |
| `CrossRequest` | `messages.application` |  | 58 |
| `CrossRequestResponse` | `messages.application` |  | 58 |
| `DeleteAllOrderBroadcast` | `messages.application` |  | 106+ |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 58 |
| `DeleteAllOrderQuoteEventBroadcast` | `messages.application` |  | 82 |
| `DeleteAllOrderRequest` | `messages.application` |  | 66 |
| `DeleteAllOrderResponse` | `messages.application` |  | 82+ |
| `DeleteAllQuoteBroadcast` | `messages.application` |  | 98+ |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 66+ |
| `DeleteBasketTradeRequest` | `messages.application` |  | 58 |
| `DeleteClipRequest` | `messages.application` |  | 66 |
| `DeleteOrderBroadcast` | `messages.application` |  | 154 |
| `DeleteOrderComplexRequest` | `messages.application` |  | 122 |
| `DeleteOrderNrResponse` | `messages.application` |  | 114 |
| `DeleteOrderRequest` | `messages.application` |  | 122 |
| `DeleteOrderResponse` | `messages.application` |  | 130 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 122 |
| `DeleteTesTradeRequest` | `messages.application` |  | 66 |
| `EnterBasketTradeRequest` | `messages.application` |  | 82+ |
| `EnterClipRequest` | `messages.application` |  | 82+ |
| `EnterTesTradeRequest` | `messages.application` |  | 250+ |
| `ForcedLogoutNotification` | `messages.application` |  | 12+ |
| `ForcedUserLogoutNotification` | `messages.application` |  | 17+ |
| `Heartbeat` | `messages.application` |  | 10 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `InquireEnrichmentRuleIdListRequest` | `messages.application` |  | 34 |
| `InquireEnrichmentRuleIdListResponse` | `messages.application` |  | 50+ |
| `InquireMarginBasedRiskLimitRequest` | `messages.application` |  | 26 |
| `InquireMarginBasedRiskLimitResponse` | `messages.application` |  | 66 |
| `InquireMmParameterRequest` | `messages.application` |  | 26 |
| `InquireMmParameterResponse` | `messages.application` |  | 66+ |
| `InquirePreTradeRiskLimitsRequest` | `messages.application` |  | 34 |
| `InquireSessionListRequest` | `messages.application` |  | 18 |
| `InquireSessionListResponse` | `messages.application` |  | 34+ |
| `InquireUserRequest` | `messages.application` |  | 34 |
| `InquireUserResponse` | `messages.application` |  | 50+ |
| `LegalNotificationBroadcast` | `messages.application` |  | 45+ |
| `LogonRequest` | `messages.application` |  | 274 |
| `LogonRequestEncrypted` | `messages.application` |  | 930 |
| `LogonResponse` | `messages.application` |  | 94+ |
| `LogoutRequest` | `messages.application` |  | 18 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `MassOrder` | `messages.application` |  | 202+ |
| `MassOrderAck` | `messages.application` |  | 66 |
| `MassQuoteRequest` | `messages.application` |  | 66+ |
| `MassQuoteResponse` | `messages.application` |  | 74+ |
| `MmParameterDefinitionRequest` | `messages.application` |  | 66 |
| `MmParameterDefinitionResponse` | `messages.application` |  | 58 |
| `ModifyBasketTradeRequest` | `messages.application` |  | 90+ |
| `ModifyOrderComplexRequest` | `messages.application` |  | 274+ |
| `ModifyOrderComplexShortRequest` | `messages.application` |  | 130 |
| `ModifyOrderNrResponse` | `messages.application` |  | 130+ |
| `ModifyOrderRequest` | `messages.application` |  | 290+ |
| `ModifyOrderResponse` | `messages.application` |  | 154+ |
| `ModifyOrderShortRequest` | `messages.application` |  | 130 |
| `ModifyOrderSingleRequest` | `messages.application` |  | 290 |
| `ModifyOrderSingleShortRequest` | `messages.application` |  | 122 |
| `ModifyTesTradeRequest` | `messages.application` |  | 122+ |
| `NewOrderComplexRequest` | `messages.application` |  | 258+ |
| `NewOrderComplexShortRequest` | `messages.application` |  | 122 |
| `NewOrderNrResponse` | `messages.application` |  | 114+ |
| `NewOrderRequest` | `messages.application` |  | 274+ |
| `NewOrderResponse` | `messages.application` |  | 146+ |
| `NewOrderShortRequest` | `messages.application` |  | 122 |
| `NewOrderSingleRequest` | `messages.application` |  | 266 |
| `NewOrderSingleShortRequest` | `messages.application` |  | 114 |
| `NewsBroadcast` | `messages.application` |  | 300+ |
| `OrderExecNotification` | `messages.application` |  | 162+ |
| `OrderExecReportBroadcast` | `messages.application` |  | 354+ |
| `OrderExecResponse` | `messages.application` |  | 170+ |
| `PartyActionReport` | `messages.application` |  | 66 |
| `PartyEntitlementsUpdateReport` | `messages.application` |  | 82 |
| `PingRequest` | `messages.application` |  | 26 |
| `PingResponse` | `messages.application` |  | 58 |
| `PreTradeRiskLimitResponse` | `messages.application` |  | 74+ |
| `PreTradeRiskLimitsDefinitionRequest` | `messages.application` |  | 50+ |
| `QuoteActivationNotification` | `messages.application` |  | 82+ |
| `QuoteActivationRequest` | `messages.application` |  | 50 |
| `QuoteActivationResponse` | `messages.application` |  | 66+ |
| `QuoteExecutionReport` | `messages.application` |  | 74+ |
| `Reject` | `messages.application` |  | 57+ |
| `RetransmitMeMessageRequest` | `messages.application` |  | 58 |
| `RetransmitMeMessageResponse` | `messages.application` |  | 66 |
| `RetransmitRequest` | `messages.application` |  | 42 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `ReverseTesTradeRequest` | `messages.application` |  | 194 |
| `RfqRequest` | `messages.application` |  | 66 |
| `RfqResponse` | `messages.application` |  | 58 |
| `RiskNotificationBroadcast` | `messages.application` |  | 82 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 50 |
| `ServiceAvailabilityMarketBroadcast` | `messages.application` |  | 26 |
| `SrqsCreateDealNotification` | `messages.application` |  | 442+ |
| `SrqsDealNotification` | `messages.application` |  | 394+ |
| `SrqsDealResponse` | `messages.application` |  | 90+ |
| `SrqsEnterQuoteRequest` | `messages.application` |  | 370 |
| `SrqsHitQuoteRequest` | `messages.application` |  | 386+ |
| `SrqsInquireSmartRespondentRequest` | `messages.application` |  | 26 |
| `SrqsInquireSmartRespondentResponse` | `messages.application` |  | 34+ |
| `SrqsNegotiationNotification` | `messages.application` |  | 586 |
| `SrqsNegotiationRequesterNotification` | `messages.application` |  | 594+ |
| `SrqsNegotiationStatusNotification` | `messages.application` |  | 82 |
| `SrqsOpenNegotiationNotification` | `messages.application` |  | 610+ |
| `SrqsOpenNegotiationRequest` | `messages.application` |  | 530+ |
| `SrqsOpenNegotiationRequesterNotification` | `messages.application` |  | 586+ |
| `SrqsQuoteNotification` | `messages.application` |  | 410 |
| `SrqsQuoteResponse` | `messages.application` |  | 58 |
| `SrqsQuoteSnapshotNotification` | `messages.application` |  | 42+ |
| `SrqsQuoteSnapshotRequest` | `messages.application` |  | 18 |
| `SrqsQuotingStatusRequest` | `messages.application` |  | 170 |
| `SrqsResponse` | `messages.application` |  | 26 |
| `SrqsStatusBroadcast` | `messages.application` |  | 42 |
| `SrqsUpdateDealStatusRequest` | `messages.application` |  | 202 |
| `SrqsUpdateNegotiationRequest` | `messages.application` |  | 482+ |
| `StatusBroadcast` | `messages.application` |  | 42 |
| `SubscribeRequest` | `messages.application` |  | 26 |
| `SubscribeResponse` | `messages.application` |  | 34 |
| `TesApproveBroadcast` | `messages.application` |  | 434+ |
| `TesBroadcast` | `messages.application` |  | 298+ |
| `TesCompressionRunStatusBroadcast` | `messages.application` |  | 50 |
| `TesCompressionRunStatusRequest` | `messages.application` |  | 34 |
| `TesCompressionRunStatusResponse` | `messages.application` |  | 42 |
| `TesDeleteBroadcast` | `messages.application` |  | 90 |
| `TesExecutionBroadcast` | `messages.application` |  | 74 |
| `TesResponse` | `messages.application` |  | 50 |
| `TesReversalBroadcast` | `messages.application` |  | 218+ |
| `TesTradeBroadcast` | `messages.application` |  | 450 |
| `TesTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TesUploadBroadcast` | `messages.application` |  | 266+ |
| `ThrottleUpdateNotification` | `messages.application` |  | 26 |
| `TmTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TradeBroadcast` | `messages.application` |  | 442 |
| `TradingSessionStatusBroadcast` | `messages.application` |  | 90 |
| `UnsubscribeRequest` | `messages.application` |  | 26 |
| `UnsubscribeResponse` | `messages.application` |  | 26 |
| `UpdateRemainingRiskAllowanceBaseRequest` | `messages.application` |  | 26+ |
| `UpdateRemainingRiskAllowanceBaseResponse` | `messages.application` |  | 58+ |
| `UploadTesTradeRequest` | `messages.application` |  | 250+ |
| `UserLoginRequest` | `messages.application` |  | 58 |
| `UserLoginRequestEncrypted` | `messages.application` |  | 706 |
| `UserLoginResponse` | `messages.application` |  | 26 |
| `UserLogoutRequest` | `messages.application` |  | 26 |
| `UserLogoutResponse` | `messages.application` |  | 26 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-eti-fbe-v12-0:build
```

