# BSE Limited Enhanced Trading Interface Fbe v1.6.14

Generated Java Flyweights parser for Bse Enhanced Trading Interface Fbe v1.6.14.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BSE India](..).

## Usage

Gradle project `:flyweights-bse-bseindia-eti-fbe-v1-6-14` builds package `omi.flyweights.bse.bseindia.eti.fbe.v1_6_14`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BroadcastErrorNotification` | `messages.application` |  | 26+ |
| `DebtInquiryRequest` | `messages.application` |  | 50 |
| `DebtInquiryResponse` | `messages.application` |  | 114 |
| `DeleteAllOrderBroadcast` | `messages.application` |  | 122+ |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderQuoteEventBroadcast` | `messages.application` |  | 74 |
| `DeleteAllOrderRequest` | `messages.application` |  | 58 |
| `DeleteAllOrderResponse` | `messages.application` |  | 90+ |
| `DeleteAllQuoteBroadcast` | `messages.application` |  | 122+ |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 74+ |
| `DeleteOrderBroadcast` | `messages.application` |  | 122 |
| `DeleteOrderComplexRequest` | `messages.application` |  | 90 |
| `DeleteOrderNrResponse` | `messages.application` |  | 114 |
| `DeleteOrderResponse` | `messages.application` |  | 130 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 90 |
| `ForcedLogoutNotification` | `messages.application` |  | 18+ |
| `GatewayRequest` | `messages.application` |  | 90 |
| `GatewayResponse` | `messages.application` |  | 98 |
| `GwOrderAcknowledgement` | `messages.application` |  | 50 |
| `Heartbeat` | `messages.application` |  | 10 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `InquireSessionListRequest` | `messages.application` |  | 18 |
| `InquireSessionListResponse` | `messages.application` |  | 34+ |
| `LogonRequest` | `messages.application` |  | 274 |
| `LogonResponse` | `messages.application` |  | 98 |
| `LogoutRequest` | `messages.application` |  | 18 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `MassQuoteRequest` | `messages.application` |  | 90+ |
| `MassQuoteResponse` | `messages.application` |  | 82+ |
| `ModifyOrderComplexRequest` | `messages.application` |  | 234+ |
| `ModifyOrderNrResponse` | `messages.application` |  | 162 |
| `ModifyOrderResponse` | `messages.application` |  | 186 |
| `ModifyOrderSingleRequest` | `messages.application` |  | 242 |
| `ModifyOrderSingleShortRequest` | `messages.application` |  | 130 |
| `MultiLegExecReportBroadcast` | `messages.application` |  | 122+ |
| `MultiLegExecResponse` | `messages.application` |  | 114+ |
| `MultiLegOrderReject` | `messages.application` |  | 74+ |
| `MultiLegOrderRequest` | `messages.application` |  | 82+ |
| `NewOrderComplexRequest` | `messages.application` |  | 210+ |
| `NewOrderNrResponse` | `messages.application` |  | 146 |
| `NewOrderResponse` | `messages.application` |  | 178 |
| `NewOrderSingleRequest` | `messages.application` |  | 210 |
| `NewOrderSingleShortRequest` | `messages.application` |  | 106 |
| `NewsBroadcast` | `messages.application` |  | 306+ |
| `OrderExecNotification` | `messages.application` |  | 210+ |
| `OrderExecReportBroadcast` | `messages.application` |  | 346+ |
| `OrderExecResponse` | `messages.application` |  | 194+ |
| `QuoteExecReportBroadcast` | `messages.application` |  | 66+ |
| `QuoteExecutionReport` | `messages.application` |  | 66+ |
| `Reject` | `messages.application` |  | 66+ |
| `RetransmitMeMessageRequest` | `messages.application` |  | 58 |
| `RetransmitMeMessageResponse` | `messages.application` |  | 66 |
| `RetransmitRequest` | `messages.application` |  | 42 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `RiskCollateralAlertAdminBroadcast` | `messages.application` |  | 106+ |
| `RiskCollateralAlertBroadcast` | `messages.application` |  | 82+ |
| `RiskNotificationBroadcast` | `messages.application` |  | 106 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 42 |
| `SessionPasswordChangeRequest` | `messages.application` |  | 90 |
| `SessionPasswordChangeResponse` | `messages.application` |  | 26 |
| `SessionRegistrationRequest` | `messages.application` |  | 34 |
| `SessionRegistrationResponse` | `messages.application` |  | 34+ |
| `SubscribeRequest` | `messages.application` |  | 26 |
| `SubscribeResponse` | `messages.application` |  | 34 |
| `ThrottleUpdateNotification` | `messages.application` |  | 26 |
| `TmTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TradeBroadcast` | `messages.application` |  | 346 |
| `TradeEnhancementBroadcast` | `messages.application` |  | 122 |
| `TradingSessionStatusBroadcast` | `messages.application` |  | 82 |
| `UnsubscribeRequest` | `messages.application` |  | 26 |
| `UnsubscribeResponse` | `messages.application` |  | 26 |
| `UserLoginRequest` | `messages.application` |  | 58 |
| `UserLoginResponse` | `messages.application` |  | 42 |
| `UserLogoutRequest` | `messages.application` |  | 26 |
| `UserLogoutResponse` | `messages.application` |  | 26 |
| `UserPasswordChangeRequest` | `messages.application` |  | 90 |
| `UserPasswordChangeResponse` | `messages.application` |  | 26 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bse-bseindia-eti-fbe-v1-6-14:build
```

