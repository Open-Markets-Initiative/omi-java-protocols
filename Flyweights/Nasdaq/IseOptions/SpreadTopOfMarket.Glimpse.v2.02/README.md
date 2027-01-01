# National Association of Securities Dealers Automated Quotations (Nasdaq) ISE Options Spread Top Of Market Glimpse v2.02

Generated Java Flyweights parser for Nasdaq ISE Options Spread Top Of Market Glimpse v2.02.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq ISE](..).

## Usage

Gradle project `:flyweights-nasdaq-iseoptions-spreadtopofmarket-glimpse-v2-02` builds package `omi.flyweights.nasdaq.iseoptions.spreadtopofmarket.glimpse.v2_02`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ComplexStrategyDirectoryMessage` | `messages.application` | `'N'` | 29+ |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `SnapshotMessage` | `messages.application` | `'M'` | 20 |
| `StrategyBestAskUpdateMessage` | `messages.application` | `'d'` | 43 |
| `StrategyBestBidAndAskUpdateMessage` | `messages.application` | `'E'` | 71 |
| `StrategyBestBidUpdateMessage` | `messages.application` | `'c'` | 43 |
| `StrategyTradingActionMessage` | `messages.application` | `'H'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 11 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-iseoptions-spreadtopofmarket-glimpse-v2-02:build
```

