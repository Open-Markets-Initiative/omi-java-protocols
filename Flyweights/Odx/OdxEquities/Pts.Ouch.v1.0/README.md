# Osaka Digital Exchange Proprietary Trading System Ouch v1.0

Generated Java Flyweights parser for Odx Proprietary Trading System Ouch v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Odx Equities](..).

## Usage

Gradle project `:flyweights-odx-odxequities-pts-ouch-v1-0` builds package `omi.flyweights.odx.odxequities.pts.ouch.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderMessage` | `messages.application` | `'X'` | 8 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EnterOrderMessage` | `messages.application` | `'O'` | 47 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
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

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-odx-odxequities-pts-ouch-v1-0:build
```

