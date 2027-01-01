# Japannext Securities Ouch v2.01

Generated Java Flyweights parser for Jnx Ouch v2.01.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Japannext Bonds](..).

## Usage

Gradle project `:flyweights-jnx-jnxbonds-pts-ouch-v2-01` builds package `omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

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
| `OrderExecutedWithCounterPartyMessage` | `messages.application` | `'E'` | 41 |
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
gradle :flyweights-jnx-jnxbonds-pts-ouch-v2-01:build
```

