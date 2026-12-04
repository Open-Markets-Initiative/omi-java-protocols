# Nextrade Nextrade Etp Market Data Common NxtAscii v2.12

Generated Java Flyweights parser for Nextrade Nextrade Etp Market Data Common NxtAscii v2.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nextrade](..).

## Usage

Gradle project `:flyweights-nextrade-nextrade-etpcommon-nxtascii-v2-12` builds package `omi.flyweights.nextrade.nextrade.etpcommon.nxtascii.v2_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `PollingDataMessage` | `messages.application` |  | 5 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Block Basket Trade Data Message: 'A Designated Number For An Issue From Krx' is a TextInteger field, which Flyweights does not read yet
- Brokers Acitity Information Message: 'Accumulated Ask Trading Volume' is a TextInteger field, which Flyweights does not read yet
- Closing Price Trading Quote Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Equities Batch Data Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Equities Snapshot Mm Lp Quotes Included 10 Level Message: 'A Designated Number For An Issue From Krx' is a TextInteger field, which Flyweights does not read yet
- Etp Constituents Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Investor Activities Per An Issue Eod Message: 'A Designated Number For An Issue From Krx' is a TextInteger field, which Flyweights does not read yet
- Investor Activities Per Commodities Message: 'Calculation Time' is a TextClock field, which Flyweights does not read yet
- Issue Closing Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Issue Event Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Market Operation Schedule Message: 'Board Event Group Code' is a TextInteger field, which Flyweights does not read yet
- Market Operation Ts Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Member Firm Imposing Lifting Sanctions Message: 'A Designated Number For An Issue From Krx' is a TextInteger field, which Flyweights does not read yet
- Member Information Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Mm Lp Information Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Securities Order Filled Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Securities Quote Mm Lp Quotes Included 10 Level Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Short Selling Message: 'Covered Short Selling Trading Volume' is a TextInteger field, which Flyweights does not read yet
- Top Five Traders Activities Message: 'A Designated Number For An Issue From Krx' is a TextInteger field, which Flyweights does not read yet
- Trading Activity By Session Per An Issue Message: 'Total Number Of Tradable Issues On Competitive Trading' is a TextInteger field, which Flyweights does not read yet
- Triggering Removing Vi Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nextrade-nextrade-etpcommon-nxtascii-v2-12:build
```

