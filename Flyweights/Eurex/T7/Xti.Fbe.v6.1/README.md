# Eurex Exchange Cash Enhanced Trading Interface Fbe v6.1

Generated Java Flyweights parser for Eurex Cash Enhanced Trading Interface Fbe v6.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-xti-fbe-v6-1` builds package `omi.flyweights.eurex.t7.xti.fbe.v6_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestQuoteExecutionReport` | `messages.application` |  | 114 |
| `BestQuoteResponse` | `messages.application` |  | 98 |
| `BroadcastErrorNotification` | `messages.application` |  | 26+ |
| `CrossRequest` | `messages.application` |  | 34 |
| `CrossRequestResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderBroadcast` | `messages.application` |  | 106+ |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderQuoteEventBroadcast` | `messages.application` |  | 82 |
| `DeleteAllOrderRequest` | `messages.application` |  | 66 |
| `DeleteAllOrderResponse` | `messages.application` |  | 90+ |
| `DeleteAllQuoteBroadcast` | `messages.application` |  | 98+ |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 74+ |
| `DeleteOrderBroadcast` | `messages.application` |  | 154 |
| `DeleteOrderNrResponse` | `messages.application` |  | 114 |
| `DeleteOrderResponse` | `messages.application` |  | 130 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 98 |
| `EnterBestQuoteRequest` | `messages.application` |  | 114 |
| `ExtendedDeletionReport` | `messages.application` |  | 282 |
| `ForcedLogoutNotification` | `messages.application` |  | 18+ |
| `ForcedUserLogoutNotification` | `messages.application` |  | 26+ |
| `GatewayRequest` | `messages.application` |  | 90 |
| `GatewayResponse` | `messages.application` |  | 50 |
| `Heartbeat` | `messages.application` |  | 10 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `InquireEnrichmentRuleIdListRequest` | `messages.application` |  | 34 |
| `InquireEnrichmentRuleIdListResponse` | `messages.application` |  | 50+ |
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
| `ModifyOrderNrResponse` | `messages.application` |  | 138 |
| `ModifyOrderResponse` | `messages.application` |  | 162 |
| `ModifyOrderSingleRequest` | `messages.application` |  | 226 |
| `ModifyOrderSingleShortRequest` | `messages.application` |  | 98 |
| `NewOrderNrResponse` | `messages.application` |  | 106 |
| `NewOrderResponse` | `messages.application` |  | 138 |
| `NewOrderSingleRequest` | `messages.application` |  | 202 |
| `NewOrderSingleShortRequest` | `messages.application` |  | 90 |
| `NewsBroadcast` | `messages.application` |  | 306+ |
| `OrderExecNotification` | `messages.application` |  | 154+ |
| `OrderExecReportBroadcast` | `messages.application` |  | 298+ |
| `OrderExecResponse` | `messages.application` |  | 170+ |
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
| `RfqBroadcast` | `messages.application` |  | 90 |
| `RfqRequest` | `messages.application` |  | 42 |
| `RfqResponse` | `messages.application` |  | 66 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 42 |
| `SubscribeRequest` | `messages.application` |  | 26 |
| `SubscribeResponse` | `messages.application` |  | 34 |
| `ThrottleUpdateNotification` | `messages.application` |  | 26 |
| `TmTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TradeBroadcast` | `messages.application` |  | 354 |
| `TradingSessionStatusBroadcast` | `messages.application` |  | 90 |
| `TrailingStopUpdateNotification` | `messages.application` |  | 146 |
| `UnsubscribeRequest` | `messages.application` |  | 26 |
| `UnsubscribeResponse` | `messages.application` |  | 26 |
| `UserLoginRequest` | `messages.application` |  | 58 |
| `UserLoginResponse` | `messages.application` |  | 26 |
| `UserLogoutRequest` | `messages.application` |  | 26 |
| `UserLogoutResponse` | `messages.application` |  | 26 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-xti-fbe-v6-1:build
```

