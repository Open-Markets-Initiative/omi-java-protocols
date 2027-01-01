# National Association of Securities Dealers Automated Quotations (Nasdaq) TotalView Itch Glimpse v3.2

Generated Java Flyweights parser for Nasdaq TotalView Itch Glimpse v3.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-totalview-glimpse-v3-2` builds package `omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 37 |
| `AddOrderMpidAttributionMessage` | `messages.application` | `'F'` | 41 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EndOfSnapshotMessage` | `messages.application` | `'G'` | 20 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `MillisecondsMessage` | `messages.application` | `'M'` | 3 |
| `RegShoRestrictionMessage` | `messages.application` | `'Y'` | 9 |
| `RetailPriceImprovementIndicatorMessage` | `messages.application` | `'N'` | 9 |
| `SecondsMessage` | `messages.application` | `'T'` | 5 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 17 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 14 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 0+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-totalview-glimpse-v3-2:build
```

