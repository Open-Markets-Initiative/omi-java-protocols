# Eurex Exchange Cash Enhanced Trading Interface Fbe v15.0

Generated Java Flyweights parser for Eurex Cash Enhanced Trading Interface Fbe v15.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-xti-fbe-v15-0` builds package `omi.flyweights.eurex.t7.xti.fbe.v15_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApproveTesTradeRequest` | `messages.application` |  | 154 |
| `CrossRequest` | `messages.application` |  | 42 |
| `CrossRequestResponse` | `messages.application` |  | 58 |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 58 |
| `DeleteAllOrderRequest` | `messages.application` |  | 66 |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 66+ |
| `DeleteOrderNrResponse` | `messages.application` |  | 122 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 114 |
| `DeleteTesTradeRequest` | `messages.application` |  | 58 |
| `EnterTesTradeRequest` | `messages.application` |  | 106+ |
| `Heartbeat` | `messages.application` |  | 10 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `InquireOverallRiskLimitsRequest` | `messages.application` |  | 26 |
| `InquirePreTradeRiskLimitsRequest` | `messages.application` |  | 34 |
| `InquireSessionListRequest` | `messages.application` |  | 18 |
| `InquireSessionListResponse` | `messages.application` |  | 34+ |
| `IssuerSecurityStateChangeRequest` | `messages.application` |  | 42+ |
| `IssuerSecurityStateChangeResponse` | `messages.application` |  | 58 |
| `LogonRequest` | `messages.application` |  | 90 |
| `LogonRequestEncrypted` | `messages.application` |  | 746 |
| `LogoutRequest` | `messages.application` |  | 18 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `MassQuoteRequest` | `messages.application` |  | 66+ |
| `MassQuoteResponse` | `messages.application` |  | 74+ |
| `ModifyOrderNrResponse` | `messages.application` |  | 146+ |
| `ModifyOrderRequest` | `messages.application` |  | 266 |
| `ModifyOrderShortRequest` | `messages.application` |  | 122 |
| `ModifyTesTradeRequest` | `messages.application` |  | 98+ |
| `NewOrderNrResponse` | `messages.application` |  | 114+ |
| `NewOrderRequest` | `messages.application` |  | 258 |
| `NewOrderShortRequest` | `messages.application` |  | 114 |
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
| `QuoteActivationRequest` | `messages.application` |  | 50 |
| `QuoteActivationResponse` | `messages.application` |  | 66+ |
| `RetransmitRequest` | `messages.application` |  | 42 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `ReverseTesTradeRequest` | `messages.application` |  | 34 |
| `RfqRejectRequest` | `messages.application` |  | 50 |
| `RfqReplyRequest` | `messages.application` |  | 82 |
| `RfqReplyResponse` | `messages.application` |  | 58 |
| `RfqRequest` | `messages.application` |  | 50 |
| `RfqResponse` | `messages.application` |  | 58 |
| `RiskNotificationBroadcast` | `messages.application` |  | 82 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 50 |
| `ServiceAvailabilityMarketBroadcast` | `messages.application` |  | 34 |
| `SingleQuoteRequest` | `messages.application` |  | 154 |
| `SpecialistSecurityStateChangeRequest` | `messages.application` |  | 34 |
| `SpecialistSecurityStateChangeResponse` | `messages.application` |  | 58 |
| `StatusBroadcast` | `messages.application` |  | 42 |
| `SubscribeRequest` | `messages.application` |  | 26 |
| `SubscribeResponse` | `messages.application` |  | 34 |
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

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Broadcast Error Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Quote Event Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Quote Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Extended Deletion Report: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Forced Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced User Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Enrichment Rule Id List Request: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire Enrichment Rule Id List Response: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire User Request: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire User Response: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Issuer Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Legal Notification Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Response: 'Public Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- New Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- News Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Order Exec Report Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Order Exec Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Quote Activation Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Quote Execution Report: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Reject: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Me Message Request: 'Appl Beg Msg Id' is a Struct field, which Flyweights does not read yet
- Retransmit Me Message Response: 'Appl End Msg Id' is a Struct field, which Flyweights does not read yet
- Rfq Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Rfq Reject Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Rfq Reply Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Rfq Specialist Issuer Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Specialist Delete All Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Specialist Instrument Event Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Specialist Order Book Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Tes Approve Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Tes Broadcast: 'Var Text' follows the repeating group 'Side Alloc Grp Bc Comp', which Flyweights does not place yet
- Trading Session Status Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Trailing Stop Update Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-xti-fbe-v15-0:build
```

