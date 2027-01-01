# National Association of Securities Dealers Automated Quotations (Nasdaq) TotalView Itch AsciiItch v3.0

Generated Java Flyweights parser for Nasdaq TotalView Itch AsciiItch v3.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-totalview-asciiitch-v3-0` builds package `omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 32 |
| `AddOrderWithMpidMessage` | `messages.application` | `'F'` | 36 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 9 |
| `CrossTradeMessage` | `messages.application` | `'Q'` | 35 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 20 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 36 |
| `MarketParticipantPositionMessage` | `messages.application` | `'L'` | 13 |
| `MillisecondsMessage` | `messages.application` | `'M'` | 3 |
| `NetOrderImbalanceIndicatorMessage` | `messages.application` | `'I'` | 57 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 15 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 9 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 24 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 35 |
| `SecondsMessage` | `messages.application` | `'T'` | 5 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 15 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 12 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `TradeMessage` | `messages.application` | `'P'` | 41 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 0+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-totalview-asciiitch-v3-0:build
```

