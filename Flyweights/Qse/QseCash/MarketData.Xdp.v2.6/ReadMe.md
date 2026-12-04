# Qatar Stock Exchange Qse Cash Market Data Xdp v2.6

Generated Java Flyweights parser for Qse Qse Cash Market Data Xdp v2.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Qatar Stock Exchange](..).

## Usage

Gradle project `:flyweights-qse-qsecash-marketdata-xdp-v2-6` builds package `omi.flyweights.qse.qsecash.marketdata.xdp.v2_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionSummaryMessage` | `messages.application` |  | 48 |
| `ClassStateChangeMessage` | `messages.application` |  | 24 |
| `CollarsMessage` | `messages.application` |  | 32 |
| `EndReferentialMessage` | `messages.application` |  | 4 |
| `EndRefreshMessage` | `messages.application` |  | 4 |
| `GlobalMarketActivitySummaryMessage` | `messages.application` |  | 30 |
| `IndexCompositionMessage` | `messages.application` |  | 48 |
| `IndexSummaryMessage` | `messages.application` |  | 88 |
| `IndicativeMatchingPriceMessage` | `messages.application` |  | 32 |
| `MailMessage` | `messages.application` |  | 964 |
| `OrderUpdateMarketSheetMessage` | `messages.application` |  | 60 |
| `OrderbookRetransmissionDelimiterMessage` | `messages.application` |  | 12 |
| `PriceUpdateMessage` | `messages.application` |  | 40 |
| `QuotesMessage` | `messages.application` |  | 48 |
| `RealTimeIndexMessage` | `messages.application` |  | 48 |
| `SessionTimetableMessage` | `messages.application` |  | 80 |
| `StartReferentialMessage` | `messages.application` |  | 4 |
| `StartRefreshMessage` | `messages.application` |  | 4 |
| `TradeCancellationMessage` | `messages.application` |  | 24 |
| `TradeCreationMessage` | `messages.application` |  | 40 |
| `TradeFullInformationMessage` | `messages.application` |  | 60 |
| `VwapClosingPriceMessage` | `messages.application` |  | 44 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Referential Message: 'Date Of Last Trade' is a TextClock field, which Flyweights does not read yet
- Stock State Change Message: 'Start Date Halting' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-qse-qsecash-marketdata-xdp-v2-6:build
```

