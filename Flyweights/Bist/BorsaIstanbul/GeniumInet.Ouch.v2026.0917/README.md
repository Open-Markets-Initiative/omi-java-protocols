# Borsa İstanbul A.Ş. Genium Inet Ouch v2026.0917

Generated Java Flyweights parser for Bist Genium Inet Ouch v2026.0917.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Borsa Istanbul](..).

## Usage

Gradle project `:flyweights-bist-borsaistanbul-geniuminet-ouch-v2026-0917` builds package `omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelByOrderId` | `messages.application` | `'Y'` | 13 |
| `CancelOrder` | `messages.application` | `'X'` | 14 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EnterOrder` | `messages.application` | `'O'` | 113 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `MassQuote` | `messages.application` | `'Q'` | 49+ |
| `MassQuoteAcknowledgement` | `messages.application` | `'K'` | 51 |
| `MassQuoteRejection` | `messages.application` | `'R'` | 30 |
| `OrderAccepted` | `messages.application` | `'A'` | 136 |
| `OrderCanceled` | `messages.application` | `'C'` | 36 |
| `OrderRejected` | `messages.application` | `'J'` | 26 |
| `OrderReplaced` | `messages.application` | `'U'` | 144 |
| `ReplaceOrder` | `messages.application` | `'U'` | 121 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Order Executed: 'Match Id' is a UnsignedInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bist-borsaistanbul-geniuminet-ouch-v2026-0917:build
```

