# BSE Limited Enhanced Trading Interface Fbe v1.6.14

Generated Java Flyweights parser for Bse Enhanced Trading Interface Fbe v1.6.14.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BSE India](..).

## Usage

Gradle project `:flyweights-bse-bseindia-eti-fbe-v1-6-14` builds package `omi.flyweights.bse.bseindia.eti.fbe.v1_6_14`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DebtInquiryRequest` | `messages.application` |  | 50 |
| `DebtInquiryResponse` | `messages.application` |  | 114 |
| `DeleteAllOrderNrResponse` | `messages.application` |  | 66 |
| `DeleteAllOrderRequest` | `messages.application` |  | 58 |
| `DeleteAllQuoteRequest` | `messages.application` |  | 50 |
| `DeleteAllQuoteResponse` | `messages.application` |  | 74+ |
| `DeleteOrderComplexRequest` | `messages.application` |  | 90 |
| `DeleteOrderNrResponse` | `messages.application` |  | 114 |
| `DeleteOrderSingleRequest` | `messages.application` |  | 90 |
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
| `ModifyOrderSingleRequest` | `messages.application` |  | 242 |
| `ModifyOrderSingleShortRequest` | `messages.application` |  | 130 |
| `MultiLegOrderRequest` | `messages.application` |  | 82+ |
| `NewOrderComplexRequest` | `messages.application` |  | 210+ |
| `NewOrderNrResponse` | `messages.application` |  | 146 |
| `NewOrderSingleRequest` | `messages.application` |  | 210 |
| `NewOrderSingleShortRequest` | `messages.application` |  | 106 |
| `RetransmitRequest` | `messages.application` |  | 42 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `RiskNotificationBroadcast` | `messages.application` |  | 106 |
| `ServiceAvailabilityBroadcast` | `messages.application` |  | 42 |
| `SessionPasswordChangeRequest` | `messages.application` |  | 90 |
| `SessionPasswordChangeResponse` | `messages.application` |  | 26 |
| `SessionRegistrationRequest` | `messages.application` |  | 34 |
| `SubscribeRequest` | `messages.application` |  | 26 |
| `SubscribeResponse` | `messages.application` |  | 34 |
| `ThrottleUpdateNotification` | `messages.application` |  | 26 |
| `TmTradingSessionStatusBroadcast` | `messages.application` |  | 42 |
| `TradeBroadcast` | `messages.application` |  | 346 |
| `TradeEnhancementBroadcast` | `messages.application` |  | 122 |
| `UnsubscribeRequest` | `messages.application` |  | 26 |
| `UnsubscribeResponse` | `messages.application` |  | 26 |
| `UserLoginRequest` | `messages.application` |  | 58 |
| `UserLoginResponse` | `messages.application` |  | 42 |
| `UserLogoutRequest` | `messages.application` |  | 26 |
| `UserLogoutResponse` | `messages.application` |  | 26 |
| `UserPasswordChangeRequest` | `messages.application` |  | 90 |
| `UserPasswordChangeResponse` | `messages.application` |  | 26 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Broadcast Error Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Quote Event Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete All Quote Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete Order Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Delete Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Forced Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Multi Leg Exec Report Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Multi Leg Exec Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Multi Leg Order Reject: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- News Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Notification: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Order Exec Report Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Order Exec Response: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Quote Exec Report Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Quote Execution Report: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet
- Reject: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Me Message Request: 'Appl Beg Msg Id' is a Struct field, which Flyweights does not read yet
- Retransmit Me Message Response: 'Appl End Msg Id' is a Struct field, which Flyweights does not read yet
- Risk Collateral Alert Admin Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Risk Collateral Alert Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Session Registration Response: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Trading Session Status Broadcast: 'Appl Msg Id' is a Struct field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bse-bseindia-eti-fbe-v1-6-14:build
```

