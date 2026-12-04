# Eurex Exchange Enhanced Trading Interface Fbe v6.1

Generated Java Flyweights parser for Eurex Enhanced Trading Interface Fbe v6.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-eti-fbe-v6-1` builds package `omi.flyweights.eurex.t7.eti.fbe.v6_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddComplexInstrumentRequest` | `messages.application` |  | 50+ |
| `AddComplexInstrumentResponse` | `messages.application` |  | 114+ |
| `AddFlexibleInstrumentRequest` | `messages.application` |  | 58 |
| `AddFlexibleInstrumentResponse` | `messages.application` |  | 106 |
| `ApproveTesTradeRequest` | `messages.application` |  | 226 |
| `CrossRequest` | `messages.application` |  | 58 |
| `CrossRequestResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderRequest` | `messages.application` |  | 66 |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 74+ |
| `DeleteOrderComplexRequest` | `messages.application` |  | 98 |
| `DeleteOrderNrResponse` | `messages.application` |  | 114 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 98 |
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
| `MassQuoteRequest` | `messages.application` |  | 66+ |
| `MassQuoteResponse` | `messages.application` |  | 82+ |
| `MmParameterDefinitionRequest` | `messages.application` |  | 58 |
| `MmParameterDefinitionResponse` | `messages.application` |  | 66 |
| `ModifyOrderComplexRequest` | `messages.application` |  | 250+ |
| `ModifyOrderComplexShortRequest` | `messages.application` |  | 106 |
| `ModifyOrderNrResponse` | `messages.application` |  | 122 |
| `ModifyOrderSingleRequest` | `messages.application` |  | 258 |
| `ModifyOrderSingleShortRequest` | `messages.application` |  | 90 |
| `NewOrderComplexRequest` | `messages.application` |  | 234+ |
| `NewOrderComplexShortRequest` | `messages.application` |  | 98 |
| `NewOrderNrResponse` | `messages.application` |  | 98 |
| `NewOrderSingleRequest` | `messages.application` |  | 234 |
| `NewOrderSingleShortRequest` | `messages.application` |  | 82 |
| `PartyActionReport` | `messages.application` |  | 66 |
| `PartyEntitlementsUpdateReport` | `messages.application` |  | 82 |
| `QuoteActivationRequest` | `messages.application` |  | 50 |
| `QuoteActivationResponse` | `messages.application` |  | 74+ |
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
| `SrqsQuoteNotification` | `messages.application` |  | 154 |
| `SrqsQuoteResponse` | `messages.application` |  | 58 |
| `SrqsStatusBroadcast` | `messages.application` |  | 42 |
| `SrqsUpdateDealStatusRequest` | `messages.application` |  | 42 |
| `SrqsUpdateNegotiationRequest` | `messages.application` |  | 82+ |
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
- Enter Tes Trade Request: 'Trd Instrmnt Leg Grp Comp' follows the repeating group 'Side Alloc Grp Comp', which Flyweights does not place yet
- Forced Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced User Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Enrichment Rule Id List Request: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire Enrichment Rule Id List Response: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire User Request: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire User Response: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Legal Notification Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Modify Tes Trade Request: 'Trd Instrmnt Leg Grp Comp' follows the repeating group 'Side Alloc Grp Comp', which Flyweights does not place yet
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
- Srqs Open Negotiation Request: 'Target Parties Comp' follows the repeating group 'Quot Req Legs Grp Comp', which Flyweights does not place yet
- Srqs Open Negotiation Requester Notification: 'Target Parties Comp' follows the repeating group 'Quot Req Legs Grp Comp', which Flyweights does not place yet
- Tes Approve Broadcast: 'Instrument Event Grp Comp' follows the repeating group 'Trd Instrmnt Leg Grp Comp', which Flyweights does not place yet
- Tes Broadcast: 'Trd Instrmnt Leg Grp Comp' follows the repeating group 'Side Alloc Grp Bc Comp', which Flyweights does not place yet
- Tes Upload Broadcast: 'Trd Instrmnt Leg Grp Comp' follows the repeating group 'Side Alloc Ext Grp Comp', which Flyweights does not place yet
- Trading Session Status Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Upload Tes Trade Request: 'Trd Instrmnt Leg Grp Comp' follows the repeating group 'Side Alloc Ext Grp Comp', which Flyweights does not place yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-eti-fbe-v6-1:build
```

