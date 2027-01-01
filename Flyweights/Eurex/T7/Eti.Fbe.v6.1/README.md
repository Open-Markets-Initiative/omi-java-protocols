# Eurex Exchange Enhanced Trading Interface Fbe v6.1

Generated Java Flyweights parser for Eurex Enhanced Trading Interface Fbe v6.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-eti-fbe-v6-1` builds package `omi.flyweights.eurex.t7.eti.fbe.v6_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddComplexInstrumentRequest` | `messages.application` |  | 50+ |
| `AddComplexInstrumentResponse` | `messages.application` |  | 114+ |
| `AddFlexibleInstrumentRequest` | `messages.application` |  | 58 |
| `AddFlexibleInstrumentResponse` | `messages.application` |  | 106 |
| `ApproveTesTradeRequest` | `messages.application` |  | 226 |
| `BroadcastErrorNotification` | `messages.application` |  | 26+ |
| `CrossRequest` | `messages.application` |  | 58 |
| `CrossRequestResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderBroadcast` | `messages.application` |  | 106+ |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderQuoteEventBroadcast` | `messages.application` |  | 82 |
| `DeleteAllOrderRequest` | `messages.application` |  | 66 |
| `DeleteAllOrderResponse` | `messages.application` |  | 90+ |
| `DeleteAllQuoteBroadcast` | `messages.application` |  | 98+ |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 74+ |
| `DeleteOrderBroadcast` | `messages.application` |  | 146 |
| `DeleteOrderComplexRequest` | `messages.application` |  | 98 |
| `DeleteOrderNrResponse` | `messages.application` |  | 114 |
| `DeleteOrderResponse` | `messages.application` |  | 130 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 98 |
| `DeleteTesTradeRequest` | `messages.application` |  | 58 |
| `EnterTesTradeRequest` | `messages.application` |  | 226+ |
| `ForcedLogoutNotification` | `messages.application` |  | 18+ |
| `ForcedUserLogoutNotification` | `messages.application` |  | 26+ |
| `GatewayRequest` | `messages.application` |  | 90 |
| `GatewayResponse` | `messages.application` |  | 50 |
| `Heartbeat` | `messages.application` |  | 10 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `InquireEnrichmentRuleIdListRequest` | `messages.application` |  | 34 |
| `InquireEnrichmentRuleIdListResponse` | `messages.application` |  | 50+ |
| `InquireMmParameterRequest` | `messages.application` |  | 26 |
| `InquireMmParameterResponse` | `messages.application` |  | 74+ |
| `InquireSessionListRequest` | `messages.application` |  | 18 |
| `InquireSessionListResponse` | `messages.application` |  | 34+ |
| `InquireUserRequest` | `messages.application` |  | 34 |
| `InquireUserResponse` | `messages.application` |  | 50+ |
| `LegalNotificationBroadcast` | `messages.application` |  | 50+ |
| `LogonRequest` | `messages.application` |  | 274 |
| `LogonResponse` | `messages.application` |  | 90 |
| `LogoutRequest` | `messages.application` |  | 18 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `MassQuoteRequest` | `messages.application` |  | 66+ |
| `MassQuoteResponse` | `messages.application` |  | 82+ |
| `MmParameterDefinitionRequest` | `messages.application` |  | 58 |
| `MmParameterDefinitionResponse` | `messages.application` |  | 66 |
| `ModifyOrderComplexRequest` | `messages.application` |  | 250+ |
| `ModifyOrderComplexShortRequest` | `messages.application` |  | 106 |
| `ModifyOrderNrResponse` | `messages.application` |  | 122 |
| `ModifyOrderResponse` | `messages.application` |  | 146 |
| `ModifyOrderSingleRequest` | `messages.application` |  | 258 |
| `ModifyOrderSingleShortRequest` | `messages.application` |  | 90 |
| `ModifyTesTradeRequest` | `messages.application` |  | 106+ |
| `NewOrderComplexRequest` | `messages.application` |  | 234+ |
| `NewOrderComplexShortRequest` | `messages.application` |  | 98 |
| `NewOrderNrResponse` | `messages.application` |  | 98 |
| `NewOrderResponse` | `messages.application` |  | 130 |
| `NewOrderSingleRequest` | `messages.application` |  | 234 |
| `NewOrderSingleShortRequest` | `messages.application` |  | 82 |
| `NewsBroadcast` | `messages.application` |  | 306+ |
| `OrderExecNotification` | `messages.application` |  | 146+ |
| `OrderExecReportBroadcast` | `messages.application` |  | 330+ |
| `OrderExecResponse` | `messages.application` |  | 162+ |
| `PartyActionReport` | `messages.application` |  | 66 |
| `PartyEntitlementsUpdateReport` | `messages.application` |  | 82 |
| `QuoteActivationNotification` | `messages.application` |  | 82+ |
| `QuoteActivationRequest` | `messages.application` |  | 50 |
| `QuoteActivationResponse` | `messages.application` |  | 74+ |
| `QuoteExecutionReport` | `messages.application` |  | 74+ |
| `Reject` | `messages.application` |  | 66+ |
| `RetransmitMeMessageRequest` | `messages.application` |  | 58 |
| `RetransmitMeMessageResponse` | `messages.application` |  | 66 |
| `RetransmitRequest` | `messages.application` |  | 42 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `RfqRequest` | `messages.application` |  | 58 |
| `RfqResponse` | `messages.application` |  | 66 |
| `RiskNotificationBroadcast` | `messages.application` |  | 82 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 50 |
| `ServiceAvailabilityMarketBroadcast` | `messages.application` |  | 26 |
| `SrqsCreateDealNotification` | `messages.application` |  | 202+ |
| `SrqsDealNotification` | `messages.application` |  | 130 |
| `SrqsDealResponse` | `messages.application` |  | 98 |
| `SrqsEnterQuoteRequest` | `messages.application` |  | 90 |
| `SrqsHitQuoteRequest` | `messages.application` |  | 106 |
| `SrqsNegotiationNotification` | `messages.application` |  | 154 |
| `SrqsNegotiationRequesterNotification` | `messages.application` |  | 154+ |
| `SrqsNegotiationStatusNotification` | `messages.application` |  | 74 |
| `SrqsOpenNegotiationNotification` | `messages.application` |  | 178+ |
| `SrqsOpenNegotiationRequest` | `messages.application` |  | 114+ |
| `SrqsOpenNegotiationRequesterNotification` | `messages.application` |  | 162+ |
| `SrqsQuoteNotification` | `messages.application` |  | 154 |
| `SrqsQuoteResponse` | `messages.application` |  | 58 |
| `SrqsStatusBroadcast` | `messages.application` |  | 42 |
| `SrqsUpdateDealStatusRequest` | `messages.application` |  | 42 |
| `SrqsUpdateNegotiationRequest` | `messages.application` |  | 82+ |
| `SubscribeRequest` | `messages.application` |  | 26 |
| `SubscribeResponse` | `messages.application` |  | 34 |
| `TesApproveBroadcast` | `messages.application` |  | 394+ |
| `TesBroadcast` | `messages.application` |  | 274+ |
| `TesDeleteBroadcast` | `messages.application` |  | 82 |
| `TesExecutionBroadcast` | `messages.application` |  | 66 |
| `TesResponse` | `messages.application` |  | 50 |
| `TesTradeBroadcast` | `messages.application` |  | 258 |
| `TesTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TesUploadBroadcast` | `messages.application` |  | 250+ |
| `ThrottleUpdateNotification` | `messages.application` |  | 26 |
| `TmTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TradeBroadcast` | `messages.application` |  | 306 |
| `TradingSessionStatusBroadcast` | `messages.application` |  | 90 |
| `UnsubscribeRequest` | `messages.application` |  | 26 |
| `UnsubscribeResponse` | `messages.application` |  | 26 |
| `UploadTesTradeRequest` | `messages.application` |  | 226+ |
| `UserLoginRequest` | `messages.application` |  | 58 |
| `UserLoginResponse` | `messages.application` |  | 26 |
| `UserLogoutRequest` | `messages.application` |  | 26 |
| `UserLogoutResponse` | `messages.application` |  | 26 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-eti-fbe-v6-1:build
```

