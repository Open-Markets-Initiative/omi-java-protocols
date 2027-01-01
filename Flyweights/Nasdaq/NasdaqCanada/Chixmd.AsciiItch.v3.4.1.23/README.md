# National Association of Securities Dealers Automated Quotations (Nasdaq) CHIXMD Market Data AsciiItch v3.4.1.23

Generated Java Flyweights parser for Nasdaq CHIXMD Market Data AsciiItch v3.4.1.23.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Canada](..).

## Usage

Gradle project `:flyweights-nasdaq-nasdaqcanada-chixmd-asciiitch-v3-4-1-23` builds package `omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 39 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 9 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 31 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 36 |
| `LongFormAddOrderMessage` | `messages.application` | `'a'` | 52 |
| `LongFormOrderCancelMessage` | `messages.application` | `'x'` | 19 |
| `LongFormOrderExecutionMessage` | `messages.application` | `'e'` | 44 |
| `LongFormTradeMessage` | `messages.application` | `'p'` | 76 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 15 |
| `OrderExecutionMessage` | `messages.application` | `'E'` | 40 |
| `StockStatusMessage` | `messages.application` | `'H'` | 21 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `TradeMessage` | `messages.application` | `'P'` | 63 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nasdaqcanada-chixmd-asciiitch-v3-4-1-23:build
```

