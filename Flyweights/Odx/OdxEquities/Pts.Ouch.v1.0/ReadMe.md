# Osaka Digital Exchange Proprietary Trading System Ouch v1.0

Generated Java Flyweights parser for Odx Proprietary Trading System Ouch v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Odx Equities](..).

## Usage

Gradle project `:flyweights-odx-odxequities-pts-ouch-v1-0` builds package `omi.flyweights.odx.odxequities.pts.ouch.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderMessage` | `messages.application` | `'X'` | 8 |
| `EnterOrderMessage` | `messages.application` | `'O'` | 47 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `OrderAcceptedMessage` | `messages.application` | `'A'` | 64 |
| `OrderAiqCanceledMessage` | `messages.application` | `'D'` | 26 |
| `OrderCanceledMessage` | `messages.application` | `'C'` | 17 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 29 |
| `OrderRejectedMessage` | `messages.application` | `'J'` | 13 |
| `OrderReplacedMessage` | `messages.application` | `'U'` | 51 |
| `ReplaceOrderMessage` | `messages.application` | `'U'` | 25 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |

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
gradle :flyweights-odx-odxequities-pts-ouch-v1-0:build
```

