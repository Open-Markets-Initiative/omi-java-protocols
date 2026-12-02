# Eurex Exchange Extended Derivatives Clearing Interface Fbe v15.0

Generated Java Flyweights parser for Eurex Extended Derivatives Clearing Interface Fbe v15.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-edci-fbe-v15-0` builds package `omi.flyweights.eurex.t7.edci.fbe.v15_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Heartbeat` | `messages.application` |  | 2 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cross Request Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Delete Order Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Enter Clip Request Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced Logout Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Heartbeat Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Legal Notification Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Report Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Reject Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Partition List Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Action Report: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Entitlements Update Report: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Reject: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Retransmit Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Rfq Notification: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Risk Notification Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Service Availability Market Broadcast: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Session List Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Session Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Trading Action Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Trading Action Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Login Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Login Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Logout Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- User Logout Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-edci-fbe-v15-0:build
```

