# National Association of Securities Dealers Automated Quotations (Nasdaq) Last Sale Trades FilterView AsciiItch v1.0.2010

Generated Java Flyweights parser for Nasdaq Last Sale Trades FilterView AsciiItch v1.0.2010.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-lastsaletradesfilterview-asciiitch-v1-0-2010` builds package `omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 8 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 12 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `TradeCancelErrorMessage` | `messages.application` | `'X'` | 41 |
| `TradeCorrectionMessage` | `messages.application` | `'C'` | 74 |
| `TradeReportMessage` | `messages.application` | `'T'` | 41 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-lastsaletradesfilterview-asciiitch-v1-0-2010:build
```

