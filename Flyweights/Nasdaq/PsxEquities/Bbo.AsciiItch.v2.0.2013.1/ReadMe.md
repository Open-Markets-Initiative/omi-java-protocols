# National Association of Securities Dealers Automated Quotations (Nasdaq) Best Bid And Offer AsciiItch v2.0.2013.1

Generated Java Flyweights parser for Nasdaq Best Bid And Offer AsciiItch v2.0.2013.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq PSX](..).

## Usage

Gradle project `:flyweights-nasdaq-psxequities-bbo-asciiitch-v2-0-2013-1` builds package `omi.flyweights.nasdaq.psxequities.bbo.asciiitch.v2_0_2013_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `MwcbStatusMessage` | `messages.application` | `'W'` | 1 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'Y'` | 9 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 27 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Mwcb Decline Level Message: 'Level 1' is a TextInteger field, which Flyweights does not read yet
- Quotation Message: 'Psx Best Bid Price' is a TextDecimal field, which Flyweights does not read yet
- Stock Directory Message: 'Round Lot Size' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-psxequities-bbo-asciiitch-v2-0-2013-1:build
```

