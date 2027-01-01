# National Association of Securities Dealers Automated Quotations (Nasdaq) CHIXMMD Multicast Market Data AsciiItch v1.1.3.5

Generated Java Flyweights parser for Nasdaq CHIXMMD Multicast Market Data AsciiItch v1.1.3.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Canada](..).

## Usage

Gradle project `:flyweights-nasdaq-nasdaqcanada-chixmmd-asciiitch-v1-1-3-5` builds package `omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 39 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 9 |
| `Heartbeat` | `messages.session` |  | 10 |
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
gradle :flyweights-nasdaq-nasdaqcanada-chixmmd-asciiitch-v1-1-3-5:build
```

