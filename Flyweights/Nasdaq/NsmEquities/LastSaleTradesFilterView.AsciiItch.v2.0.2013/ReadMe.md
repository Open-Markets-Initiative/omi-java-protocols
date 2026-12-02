# National Association of Securities Dealers Automated Quotations (Nasdaq) Last Sale Trades FilterView AsciiItch v2.0.2013

Generated Java Flyweights parser for Nasdaq Last Sale Trades FilterView AsciiItch v2.0.2013.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-lastsaletradesfilterview-asciiitch-v2-0-2013` builds package `omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `MwcbStatusMessage` | `messages.application` | `'W'` | 1 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'Y'` | 9 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 14 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Adjusted Closing Price Message: 'Adjusted Closing Price' is a TextDecimal field, which Flyweights does not read yet
- Ipo Quoting Period Update Message: 'Ipo Quotation Release Time' is a TextClock field, which Flyweights does not read yet
- Mwcb Decline Level Message: 'Level 1' is a TextInteger field, which Flyweights does not read yet
- Stock Directory Message: 'Round Lot Size' is a TextInteger field, which Flyweights does not read yet
- Trade Cancel Error Message: 'Original Trade Price' is a TextDecimal field, which Flyweights does not read yet
- Trade Correction Message: 'Original Trade Price' is a TextDecimal field, which Flyweights does not read yet
- Trade Report Message: 'Trade Price' is a TextDecimal field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-lastsaletradesfilterview-asciiitch-v2-0-2013:build
```

