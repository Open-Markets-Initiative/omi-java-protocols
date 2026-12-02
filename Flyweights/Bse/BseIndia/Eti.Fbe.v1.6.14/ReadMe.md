# BSE Limited Enhanced Trading Interface Fbe v1.6.14

Generated Java Flyweights parser for Bse Enhanced Trading Interface Fbe v1.6.14.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BSE India](..).

## Usage

Gradle project `:flyweights-bse-bseindia-eti-fbe-v1-6-14` builds package `omi.flyweights.bse.bseindia.eti.fbe.v1_6_14`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Heartbeat` | `messages.application` |  | 10 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Broadcast Error Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Debt Inquiry Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Debt Inquiry Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Nr Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Quote Event Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Order Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Quote Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Quote Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete All Quote Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Complex Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Nr Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Single Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced Logout Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Gateway Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Gateway Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Gw Order Acknowledgement: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Heartbeat Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Session List Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Inquire Session List Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Complex Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Nr Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Single Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Modify Order Single Short Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Multi Leg Exec Report Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Multi Leg Exec Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Multi Leg Order Reject: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Multi Leg Order Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Complex Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Nr Response: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single Short Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- News Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Notification: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Report Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Response: 'Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Exec Report Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Execution Report: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Reject: 'Nr Response Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Me Message Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Me Message Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Risk Collateral Alert Admin Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Risk Collateral Alert Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Risk Notification Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Service Availability Broadcast: 'Nrbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Session Password Change Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Session Password Change Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Session Registration Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Session Registration Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Subscribe Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Subscribe Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Throttle Update Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Tm Trading Session Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Enhancement Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Trading Session Status Broadcast: 'Rbc Header Me Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsubscribe Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsubscribe Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Login Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Login Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Logout Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Logout Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Password Change Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Password Change Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bse-bseindia-eti-fbe-v1-6-14:build
```

