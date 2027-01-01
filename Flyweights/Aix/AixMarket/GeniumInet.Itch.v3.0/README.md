# Astana International Exchange Genium Inet Itch v3.0

Generated Java Flyweights parser for Aix Genium Inet Itch v3.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Astana International Exchange](..).

## Usage

Gradle project `:flyweights-aix-aixmarket-geniuminet-itch-v3-0` builds package `omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 44 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EquilibriumPriceUpdateMessage` | `messages.application` | `'Z'` | 52 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `OrderBookDirectoryMessage` | `messages.application` | `'R'` | 129 |
| `OrderBookFlushMessage` | `messages.application` | `'Y'` | 8 |
| `OrderBookStateMessage` | `messages.application` | `'O'` | 28 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 17 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 51 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 57 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `ShortSellStatusMessage` | `messages.application` | `'V'` | 9 |
| `SystemEventMessage` | `messages.application` | `'S'` | 5 |
| `TickSizeTableEntryMessage` | `messages.application` | `'L'` | 24 |
| `TradeMessage` | `messages.application` | `'P'` | 49 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-aix-aixmarket-geniuminet-itch-v3-0:build
```

