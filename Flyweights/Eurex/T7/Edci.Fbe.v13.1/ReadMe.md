# Eurex Exchange Extended Derivatives Clearing Interface Fbe v13.1

Generated Java Flyweights parser for Eurex Extended Derivatives Clearing Interface Fbe v13.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-edci-fbe-v13-1` builds package `omi.flyweights.eurex.t7.edci.fbe.v13_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Heartbeat` | `messages.application` |  | 2 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Delete Order Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Forced Logout Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Heartbeat Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logon Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Request: 'Request Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Response: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Exec Report Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Partition List Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Reject: 'Response Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Session List Notification: 'Notif Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet
- Session Status Broadcast: 'Rbc Header Comp' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-edci-fbe-v13-1:build
```

