# Japan Exchange Group Genium Inet Ouch v5.0

Generated Java Flyweights parser for Jpx Genium Inet Ouch v5.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Osaka Securities Exchange](..).

## Usage

Gradle project `:flyweights-jpx-osederivatives-geniuminet-ouch-v5-0` builds package `omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelByOrderId` | `messages.application` | `'Y'` | 13 |
| `CancelOrder` | `messages.application` | `'X'` | 14 |
| `EnterMmOrder` | `messages.application` | `'P'` | 79 |
| `EnterOrder` | `messages.application` | `'O'` | 96 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `MassCancel` | `messages.application` | `'M'` | 35 |
| `MassCancelAccepted` | `messages.application` | `'M'` | 26 |
| `OrderAccepted` | `messages.application` | `'A'` | 113 |
| `OrderCanceled` | `messages.application` | `'C'` | 36 |
| `OrderExecuted` | `messages.application` | `'E'` | 51 |
| `OrderRejected` | `messages.application` | `'J'` | 26 |
| `OrderReplaced` | `messages.application` | `'U'` | 127 |
| `ReplaceOrder` | `messages.application` | `'U'` | 104 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jpx-osederivatives-geniuminet-ouch-v5-0:build
```

