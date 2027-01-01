# National Association of Securities Dealers Automated Quotations (Nasdaq) Output Utp v3.0.c

Generated Java Flyweights parser for Nasdaq Output Utp v3.0.c.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq UTP Quote Data Feed](..).

## Usage

Gradle project `:flyweights-nasdaq-uqdf-output-utp-v3-0-c` builds package `omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionCollarMessage` | `messages.application` | `'E'` | 66 |
| `CrossSroTradingActionMessage` | `messages.application` | `'H'` | 56 |
| `EndOfDayMessage` | `messages.application` | `'J'` | 26 |
| `EndOfTransmissionsMessage` | `messages.application` | `'Z'` | 26 |
| `FinraAdfMarketParticipantQuotationMessage` | `messages.application` | `'M'` | 74 |
| `GeneralAdministrativeMessage` | `messages.application` | `'A'` | 28+ |
| `IssueSymbolDirectoryMessage` | `messages.application` | `'B'` | 87 |
| `LimitUpLimitDownPriceBandMessage` | `messages.application` | `'P'` | 62 |
| `MarketCenterTradingActionMessage` | `messages.application` | `'K'` | 47 |
| `MarketSessionCloseMessage` | `messages.application` | `'C'` | 26 |
| `MarketSessionOpenMessage` | `messages.application` | `'O'` | 26 |
| `MarketWideCircuitBreakerDeclineLevelMessage` | `messages.application` | `'C'` | 50 |
| `MarketWideCircuitBreakerStatusMessage` | `messages.application` | `'D'` | 27 |
| `QuoteWipeOutMessage` | `messages.application` | `'P'` | 26 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'V'` | 38 |
| `SessionCloseRecapMessage` | `messages.application` | `'R'` | 74+ |
| `StartOfDayMessage` | `messages.application` | `'I'` | 26 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Combined Quote Message Long Form Message: its layout is not one the Classes target can lay out either
- Combined Quote Message Short Form Message: its layout is not one the Classes target can lay out either
- Odd Lot Quote Message Long Form Message: its layout is not one the Classes target can lay out either
- Odd Lot Quote Message Short Form Message: its layout is not one the Classes target can lay out either
- Utp Quote Long Form Message: 'National Bbo Appendage Short Form' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Utp Quote Short Form Message: 'National Bbo Appendage Short Form' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-uqdf-output-utp-v3-0-c:build
```

