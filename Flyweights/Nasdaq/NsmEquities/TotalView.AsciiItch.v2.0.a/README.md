# National Association of Securities Dealers Automated Quotations (Nasdaq) TotalView Itch AsciiItch v2.0.a

Generated Java Flyweights parser for Nasdaq TotalView Itch AsciiItch v2.0.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-totalview-asciiitch-v2-0-a` builds package `omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 37 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 9 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 20 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 36 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 15 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 24 |
| `StockHaltStatusMessage` | `messages.application` | `'H'` | 7 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `TradeMessage` | `messages.application` | `'P'` | 41 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 0+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-totalview-asciiitch-v2-0-a:build
```

