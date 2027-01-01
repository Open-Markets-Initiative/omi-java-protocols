# National Association of Securities Dealers Automated Quotations (Nasdaq) Net Order Imbalance View AsciiItch v2.1.2011.1

Generated Java Flyweights parser for Nasdaq Net Order Imbalance View AsciiItch v2.1.2011.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-noiview-asciiitch-v2-1-2011-1` builds package `omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v2_1_2011_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CrossTradeMessage` | `messages.application` | `'Q'` | 40 |
| `NoiiMessage` | `messages.application` | `'I'` | 59 |
| `RegShoRestrictionMessage` | `messages.application` | `'Y'` | 9 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 17 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 13 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-noiview-asciiitch-v2-1-2011-1:build
```

