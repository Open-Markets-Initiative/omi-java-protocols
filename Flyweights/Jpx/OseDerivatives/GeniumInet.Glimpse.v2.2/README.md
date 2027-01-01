# Japan Exchange Group Genium Inet Glimpse v2.2

Generated Java Flyweights parser for Jpx Genium Inet Glimpse v2.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Osaka Securities Exchange](..).

## Usage

Gradle project `:flyweights-jpx-osederivatives-geniuminet-glimpse-v2-2` builds package `omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `DeletedOrderMessage` | `messages.application` | `'D'` | 17 |
| `EpMessage` | `messages.application` | `'Z'` | 52 |
| `ExecutionNoticeMessage` | `messages.application` | `'E'` | 51 |
| `ExecutionNoticeWithTradeInformationMessage` | `messages.application` | `'C'` | 57 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `NewOrderMessage` | `messages.application` | `'A'` | 36 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `SeriesInformationBasicCombinationMessage` | `messages.application` | `'M'` | 17 |
| `SeriesInformationBasicMessage` | `messages.application` | `'R'` | 128 |
| `SnapshotCompletionMessage` | `messages.application` | `'G'` | 20 |
| `SystemEventDataMessage` | `messages.application` | `'S'` | 5 |
| `TickSizeDataMessage` | `messages.application` | `'L'` | 24 |
| `TradingStatusDataMessage` | `messages.application` | `'O'` | 28 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jpx-osederivatives-geniuminet-glimpse-v2-2:build
```

