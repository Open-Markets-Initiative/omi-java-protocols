# Australian Securities Exchange Asx Trade Ouch v4.0

Generated Java Flyweights parser for Asx Asx Trade Ouch v4.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Asx Securities](..).

## Usage

Gradle project `:flyweights-asx-asxsecurities-trade-ouch-v4-0` builds package `omi.flyweights.asx.asxsecurities.trade.ouch.v4_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelByOrderIdMessage` | `messages.application` | `'Y'` | 13 |
| `CancelOrderMessage` | `messages.application` | `'X'` | 14 |
| `EnterOrderMessage` | `messages.application` | `'O'` | 156 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `OrderAcceptedMessage` | `messages.application` | `'A'` | 173 |
| `OrderCancelledMessage` | `messages.application` | `'C'` | 36 |
| `OrderRejectedMessage` | `messages.application` | `'J'` | 26 |
| `OrderReplacedMessage` | `messages.application` | `'U'` | 187 |
| `ReplaceOrderMessage` | `messages.application` | `'U'` | 158 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Order Executed Message: 'Match Id' is a UnsignedInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-asx-asxsecurities-trade-ouch-v4-0:build
```

