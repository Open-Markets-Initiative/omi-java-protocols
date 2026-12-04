# Nextrade Nextrade Etp Market Data Common NxtBinary v2.12

Generated Java Flyweights parser for Nextrade Nextrade Etp Market Data Common NxtBinary v2.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nextrade](..).

## Usage

Gradle project `:flyweights-nextrade-nextrade-etpcommon-nxtbinary-v2-12` builds package `omi.flyweights.nextrade.nextrade.etpcommon.nxtbinary.v2_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClosingPriceTradingQuoteMessage` | `messages.application` |  | 42 |
| `EtpConstituentsMessage` | `messages.application` |  | 203 |
| `IssueEventMessage` | `messages.application` |  | 42 |
| `MarketOperationScheduleMessage` | `messages.application` |  | 82 |
| `MemberFirmImposingLiftingSanctionsMessage` | `messages.application` |  | 41 |
| `MemberInformationMessage` | `messages.application` |  | 201 |
| `PollingDataMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Block Basket Trade Data Message: 'Accumulated Trading Value' is a Float field, which Flyweights does not read yet
- Brokers Acitity Information Message: 'Accumulated Ask Trading Value' is a Float field, which Flyweights does not read yet
- Equities Batch Data Message: 'Base Price' is a Float field, which Flyweights does not read yet
- Equities Snapshot Mm Lp Quotes Included 10 Level Message: 'A Price Change Against The Previous Day' is a Float field, which Flyweights does not read yet
- Investor Activities Per An Issue Eod Message: 'Accumulated Ask Trading Value' is a Float field, which Flyweights does not read yet
- Investor Activities Per Commodities Message: 'Calculation Time' is a TextClock field, which Flyweights does not read yet
- Issue Closing Message: 'Closing Price' is a Float field, which Flyweights does not read yet
- Market Operation Ts Message: 'Processing Time Of Trading System' is a TextClock field, which Flyweights does not read yet
- Mm Lp Information Message: 'Main Market Bid Ask Spread Value' is a Float field, which Flyweights does not read yet
- Securities Order Filled Message: 'Processing Time Of Trading System' is a TextClock field, which Flyweights does not read yet
- Securities Quote Mm Lp Quotes Included 10 Level Message: 'Processing Time Of Trading System' is a TextClock field, which Flyweights does not read yet
- Short Selling Message: 'Covered Short Selling Trading Value' is a Float field, which Flyweights does not read yet
- Top Five Traders Activities Message: 'Ask Trading Value 1' is a Float field, which Flyweights does not read yet
- Trading Activity By Session Per An Issue Message: 'Pre Market Accumulated Trading Value' is a Float field, which Flyweights does not read yet
- Triggering Removing Vi Message: 'Processing Time Of Trading System' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nextrade-nextrade-etpcommon-nxtbinary-v2-12:build
```

