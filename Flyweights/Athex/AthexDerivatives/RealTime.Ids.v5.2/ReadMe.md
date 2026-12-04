# Athens Exchange Group Athens Exchange Derivatives Market Real Time Channel Ids v5.2

Generated Java Flyweights parser for Athex Athens Exchange Derivatives Market Real Time Channel Ids v5.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Athens Exchange Derivatives Market](..).

## Usage

Gradle project `:flyweights-athex-athexderivatives-realtime-ids-v5-2` builds package `omi.flyweights.athex.athexderivatives.realtime.ids.v5_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `MarketStatusMessage` | `messages.application` | `'P'` | 2 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Administrative Message: 'Free Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancelled Order Message: 'Order Number' is a TextInteger field, which Flyweights does not read yet
- Cancelled Trade Message: 'Trade Number' is a TextInteger field, which Flyweights does not read yet
- Closing Price Message: 'Closing' is a TextDecimal field, which Flyweights does not read yet
- Control Message: 'Control Message Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Exchange Notifications Message: 'Text Size In English' is a TextInteger field, which Flyweights does not read yet
- High Low Limit Modification Message: 'Ceiling Price' is a TextDecimal field, which Flyweights does not read yet
- Index Message: 'Index Price' is a TextDecimal field, which Flyweights does not read yet
- Instrument State Message: 'Time Stamp' is a TextClock field, which Flyweights does not read yet
- Instrument Summary Message: 'Opening Price' is a TextDecimal field, which Flyweights does not read yet
- Order Message: 'Order Number' is a TextInteger field, which Flyweights does not read yet
- Projected Auction Auction Open Projected Close Price Message: 'Price' is a TextDecimal field, which Flyweights does not read yet
- Quote Message: 'Quote Levels' is a TextInteger field, which Flyweights does not read yet
- Trade Message: 'Trade Number' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-athex-athexderivatives-realtime-ids-v5-2:build
```

