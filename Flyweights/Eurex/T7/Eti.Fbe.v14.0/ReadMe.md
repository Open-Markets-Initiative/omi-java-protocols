# Eurex Exchange Enhanced Trading Interface Fbe v14.0

Generated Java Flyweights parser for Eurex Enhanced Trading Interface Fbe v14.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-eti-fbe-v14-0` builds package `omi.flyweights.eurex.t7.eti.fbe.v14_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddComplexInstrumentRequest` | `messages.application` |  | 66+ |
| `AddComplexInstrumentResponse` | `messages.application` |  | 122+ |
| `AddFlexibleInstrumentRequest` | `messages.application` |  | 66 |
| `AddFlexibleInstrumentResponse` | `messages.application` |  | 98 |
| `AddScaledSimpleInstrumentRequest` | `messages.application` |  | 34 |
| `AddScaledSimpleInstrumentResponse` | `messages.application` |  | 98 |
| `ApproveBasketTradeRequest` | `messages.application` |  | 106+ |
| `ApproveReverseTesTradeRequest` | `messages.application` |  | 66 |
| `ApproveTesTradeRequest` | `messages.application` |  | 250 |
| `BasketDeleteBroadcast` | `messages.application` |  | 90 |
| `BasketExecutionBroadcast` | `messages.application` |  | 98+ |
| `BasketResponse` | `messages.application` |  | 50 |
| `ClipResponse` | `messages.application` |  | 82+ |
| `CrossRequest` | `messages.application` |  | 58 |
| `CrossRequestResponse` | `messages.application` |  | 58 |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 58 |
| `DeleteAllOrderRequest` | `messages.application` |  | 66 |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 66+ |
| `DeleteBasketTradeRequest` | `messages.application` |  | 58 |
| `DeleteClipRequest` | `messages.application` |  | 74 |
| `DeleteOrderComplexRequest` | `messages.application` |  | 122 |
| `DeleteOrderNrResponse` | `messages.application` |  | 114 |
| `DeleteOrderRequest` | `messages.application` |  | 122 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 122 |
| `DeleteTesTradeRequest` | `messages.application` |  | 58 |
| `Heartbeat` | `messages.application` |  | 10 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `InquireMarginBasedRiskLimitRequest` | `messages.application` |  | 26 |
| `InquireMarginBasedRiskLimitResponse` | `messages.application` |  | 66 |
| `InquireMmParameterRequest` | `messages.application` |  | 26 |
| `InquireMmParameterResponse` | `messages.application` |  | 66+ |
| `InquirePreTradeRiskLimitsRequest` | `messages.application` |  | 34 |
| `InquireSessionListRequest` | `messages.application` |  | 18 |
| `InquireSessionListResponse` | `messages.application` |  | 34+ |
| `LogonRequest` | `messages.application` |  | 274 |
| `LogonRequestEncrypted` | `messages.application` |  | 930 |
| `LogoutRequest` | `messages.application` |  | 18 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `MassOrder` | `messages.application` |  | 202+ |
| `MassOrderAck` | `messages.application` |  | 66 |
| `MassQuoteRequest` | `messages.application` |  | 66+ |
| `MassQuoteResponse` | `messages.application` |  | 74+ |
| `MmParameterDefinitionRequest` | `messages.application` |  | 66 |
| `MmParameterDefinitionResponse` | `messages.application` |  | 58 |
| `ModifyOrderComplexRequest` | `messages.application` |  | 282+ |
| `ModifyOrderComplexShortRequest` | `messages.application` |  | 130 |
| `ModifyOrderNrResponse` | `messages.application` |  | 130+ |
| `ModifyOrderRequest` | `messages.application` |  | 298+ |
| `ModifyOrderShortRequest` | `messages.application` |  | 138 |
| `ModifyOrderSingleRequest` | `messages.application` |  | 290 |
| `ModifyOrderSingleShortRequest` | `messages.application` |  | 122 |
| `NewOrderComplexRequest` | `messages.application` |  | 258+ |
| `NewOrderComplexShortRequest` | `messages.application` |  | 122 |
| `NewOrderNrResponse` | `messages.application` |  | 114+ |
| `NewOrderRequest` | `messages.application` |  | 274+ |
| `NewOrderShortRequest` | `messages.application` |  | 130 |
| `NewOrderSingleRequest` | `messages.application` |  | 266 |
| `NewOrderSingleShortRequest` | `messages.application` |  | 114 |
| `PartyActionReport` | `messages.application` |  | 66 |
| `PartyEntitlementsUpdateReport` | `messages.application` |  | 82 |
| `PingRequest` | `messages.application` |  | 26 |
| `PingResponse` | `messages.application` |  | 58 |
| `PreTradeRiskLimitResponse` | `messages.application` |  | 74+ |
| `PreTradeRiskLimitsDefinitionRequest` | `messages.application` |  | 42+ |
| `QuoteActivationRequest` | `messages.application` |  | 50 |
| `QuoteActivationResponse` | `messages.application` |  | 66+ |
| `RetransmitRequest` | `messages.application` |  | 42 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `ReverseTesTradeRequest` | `messages.application` |  | 194 |
| `RfqRequest` | `messages.application` |  | 66 |
| `RfqResponse` | `messages.application` |  | 58 |
| `RiskNotificationBroadcast` | `messages.application` |  | 82 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 50 |
| `ServiceAvailabilityMarketBroadcast` | `messages.application` |  | 26 |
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
| `TesDeleteBroadcast` | `messages.application` |  | 82 |
| `TesExecutionBroadcast` | `messages.application` |  | 66 |
| `TesResponse` | `messages.application` |  | 50 |
| `TesReversalBroadcast` | `messages.application` |  | 218+ |
| `TesTradeBroadcast` | `messages.application` |  | 458 |
| `TesTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `ThrottleUpdateNotification` | `messages.application` |  | 26 |
| `TmTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TradeBroadcast` | `messages.application` |  | 442 |
| `UnsubscribeRequest` | `messages.application` |  | 26 |
| `UnsubscribeResponse` | `messages.application` |  | 26 |
| `UpdateRemainingRiskAllowanceBaseRequest` | `messages.application` |  | 26+ |
| `UpdateRemainingRiskAllowanceBaseResponse` | `messages.application` |  | 58+ |
| `UserLoginRequest` | `messages.application` |  | 58 |
| `UserLoginRequestEncrypted` | `messages.application` |  | 706 |
| `UserLoginResponse` | `messages.application` |  | 26 |
| `UserLogoutRequest` | `messages.application` |  | 26 |
| `UserLogoutResponse` | `messages.application` |  | 26 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Amend Basket Trade Request: 'Instrmt Match Side Grp Comp' follows the repeating group 'Basket Root Party Grp Comp', which Flyweights does not place yet
- Basket Approve Broadcast: 'Basket Side Alloc Ext Bc Grp Comp' follows the repeating group 'Basket Root Party Grp Comp', which Flyweights does not place yet
- Basket Broadcast: 'Instrmt Match Side Grp Comp' follows the repeating group 'Basket Root Party Grp Comp', which Flyweights does not place yet
- Basket Roll Broadcast: 'Old Basket Instrmt Match Side Grp Comp' follows the repeating group 'Basket Root Party Grp Comp', which Flyweights does not place yet
- Basket Roll Request: 'Old Basket Instrmt Match Side Grp Comp' follows the repeating group 'Basket Root Party Grp Comp', which Flyweights does not place yet
- Broadcast Error Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Clip Deletion Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Clip Execution Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Quote Event Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Quote Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Enter Basket Trade Request: 'Instrmt Match Side Grp Comp' follows the repeating group 'Basket Root Party Grp Comp', which Flyweights does not place yet
- Enter Clip Request: 'Side Cross Leg Grp Comp' follows the repeating group 'Cross Request Side Grp Comp', which Flyweights does not place yet
- Enter Tes Trade Request: 'Trd Instrmnt Leg Grp Comp' follows the repeating group 'Side Alloc Grp Comp', which Flyweights does not place yet
- Forced Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced User Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Enrichment Rule Id List Request: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire Enrichment Rule Id List Response: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire User Request: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Inquire User Response: 'Last Entity Processed' is a Struct field, which Flyweights does not read yet
- Legal Notification Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Response: 'Public Key' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Basket Trade Request: 'Instrmt Match Side Grp Comp' follows the repeating group 'Basket Root Party Grp Comp', which Flyweights does not place yet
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
- Srqs Create Deal Notification: 'Srqs Target Party Trd Grp Comp' follows the repeating group 'Order Book Item Grp Comp', which Flyweights does not place yet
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
gradle :flyweights-eurex-t7-eti-fbe-v14-0:build
```

