# Japan Exchange Group Genium Inet Ouch v5.0

Generated Java Flyweights parser for Jpx Genium Inet Ouch v5.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Osaka Securities Exchange](..).

## Usage

Gradle project `:flyweights-jpx-osederivatives-geniuminet-ouch-v5-0` builds package `omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelByOrderId` | `messages.application` | `'Y'` | 13 |
| `CancelOrder` | `messages.application` | `'X'` | 14 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EnterMmOrder` | `messages.application` | `'P'` | 79 |
| `EnterOrder` | `messages.application` | `'O'` | 96 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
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

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jpx-osederivatives-geniuminet-ouch-v5-0:build
```

