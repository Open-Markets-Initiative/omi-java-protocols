# National Association of Securities Dealers Automated Quotations (Nasdaq) Best Bid And Offer AsciiItch v1.1.2013.2

Generated Java Flyweights parser for Nasdaq Best Bid And Offer AsciiItch v1.1.2013.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq PSX](..).

## Usage

Gradle project `:flyweights-nasdaq-psxequities-bbo-asciiitch-v1-1-2013-2` builds package `omi.flyweights.nasdaq.psxequities.bbo.asciiitch.v1_1_2013_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'Y'` | 9 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 10 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 14 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Quotation Message: 'Psx Best Bid Price' is a TextDecimal field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-psxequities-bbo-asciiitch-v1-1-2013-2:build
```

