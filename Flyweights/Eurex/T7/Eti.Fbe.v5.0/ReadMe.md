# Eurex Exchange Enhanced Trading Interface Fbe v5.0

Generated Java Flyweights parser for Eurex Enhanced Trading Interface Fbe v5.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-eti-fbe-v5-0` builds package `omi.flyweights.eurex.t7.eti.fbe.v5_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddComplexInstrumentRequest` | `messages.application` |  | 58+ |
| `AddComplexInstrumentResponse` | `messages.application` |  | 114+ |
| `AddFlexibleInstrumentRequest` | `messages.application` |  | 66 |
| `AddFlexibleInstrumentResponse` | `messages.application` |  | 106 |
| `ApproveTesTradeRequest` | `messages.application` |  | 202 |
| `CrossRequest` | `messages.application` |  | 66 |
| `CrossRequestResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderRequest` | `messages.application` |  | 58 |
| `DeleteAllQuoteRequest` | `messages.application` |  | 34 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 74+ |
| `DeleteOrderComplexRequest` | `messages.application` |  | 66 |
| `DeleteOrderNrResponse` | `messages.application` |  | 114 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 66 |
| `DeleteTesTradeRequest` | `messages.application` |  | 58 |
| `GatewayRequest` | `messages.application` |  | 90 |
| `GatewayResponse` | `messages.application` |  | 50 |
| `Heartbeat` | `messages.application` |  | 10 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `InquireMmParameterRequest` | `messages.application` |  | 26 |
| `InquireMmParameterResponse` | `messages.application` |  | 74+ |
| `InquireSessionListRequest` | `messages.application` |  | 18 |
| `InquireSessionListResponse` | `messages.application` |  | 34+ |
| `LogonRequest` | `messages.application` |  | 274 |
| `LogonResponse` | `messages.application` |  | 90 |
| `LogoutRequest` | `messages.application` |  | 18 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `MassQuoteRequest` | `messages.application` |  | 50+ |
| `MassQuoteResponse` | `messages.application` |  | 82+ |
| `MmParameterDefinitionRequest` | `messages.application` |  | 58 |
| `MmParameterDefinitionResponse` | `messages.application` |  | 66 |
| `ModifyOrderComplexRequest` | `messages.application` |  | 210+ |
| `ModifyOrderNrResponse` | `messages.application` |  | 122 |
| `ModifyOrderSingleRequest` | `messages.application` |  | 218 |
| `ModifyOrderSingleShortRequest` | `messages.application` |  | 74 |
| `ModifyTesTradeRequest` | `messages.application` |  | 98+ |
| `NewOrderComplexRequest` | `messages.application` |  | 194+ |
| `NewOrderNrResponse` | `messages.application` |  | 98 |
| `NewOrderSingleRequest` | `messages.application` |  | 194 |
| `NewOrderSingleShortRequest` | `messages.application` |  | 66 |
| `PartyActionReport` | `messages.application` |  | 66 |
| `PartyEntitlementsUpdateReport` | `messages.application` |  | 82 |
| `QuoteActivationRequest` | `messages.application` |  | 42 |
| `QuoteActivationResponse` | `messages.application` |  | 74+ |
| `RetransmitRequest` | `messages.application` |  | 42 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `RfqRequest` | `messages.application` |  | 66 |
| `RfqResponse` | `messages.application` |  | 66 |
| `RiskNotificationBroadcast` | `messages.application` |  | 82 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 50 |
| `SubscribeRequest` | `messages.application` |  | 26 |
| `SubscribeResponse` | `messages.application` |  | 34 |
| `TesDeleteBroadcast` | `messages.application` |  | 82 |
| `TesExecutionBroadcast` | `messages.application` |  | 66 |
| `TesResponse` | `messages.application` |  | 50 |
| `TesTradeBroadcast` | `messages.application` |  | 258 |
| `TesTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `ThrottleUpdateNotification` | `messages.application` |  | 26 |
| `TmTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TradeBroadcast` | `messages.application` |  | 306 |
| `UnsubscribeRequest` | `messages.application` |  | 26 |
| `UnsubscribeResponse` | `messages.application` |  | 26 |
| `UserLoginRequest` | `messages.application` |  | 58 |
| `UserLoginResponse` | `messages.application` |  | 26 |
| `UserLogoutRequest` | `messages.application` |  | 26 |
| `UserLogoutResponse` | `messages.application` |  | 26 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Broadcast Error Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Quote Event Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Quote Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Enter Tes Trade Request: 'Instrument Event Grp Comp' follows the repeating group 'Side Alloc Grp Comp', which Flyweights does not place yet
- Forced Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced User Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Enrichment Rule Id List Request: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire Enrichment Rule Id List Response: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire User Request: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire User Response: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Legal Notification Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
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
- Tes Approve Broadcast: 'Instrument Attribute Grp Comp' follows the repeating group 'Instrument Event Grp Comp', which Flyweights does not place yet
- Tes Broadcast: 'Instrument Event Grp Comp' follows the repeating group 'Side Alloc Grp Bc Comp', which Flyweights does not place yet
- Tes Upload Broadcast: 'Instrument Event Grp Comp' follows the repeating group 'Side Alloc Ext Grp Comp', which Flyweights does not place yet
- Trading Session Status Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Upload Tes Trade Request: 'Instrument Event Grp Comp' follows the repeating group 'Side Alloc Ext Grp Comp', which Flyweights does not place yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-eti-fbe-v5-0:build
```

