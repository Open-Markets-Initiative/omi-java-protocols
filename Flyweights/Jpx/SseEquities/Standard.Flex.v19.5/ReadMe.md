# Japan Exchange Group Standard Flex v19.5

Generated Java Flyweights parser for Jpx Standard Flex v19.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Sapporo Securities Exchange Equities](..).

## Usage

Gradle project `:flyweights-jpx-sseequities-standard-flex-v19-5` builds package `omi.flyweights.jpx.sseequities.standard.flex.v19_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `UpdateNoMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Control Message: 'Time' is a TextClock field, which Flyweights does not read yet
- Market Order Message: 'Precise Time' is a TextClock field, which Flyweights does not read yet
- Open High Low And Current Price Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Over Under Message: 'Precise Time' is a TextClock field, which Flyweights does not read yet
- Parity Message: 'Parity Estimated Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 1 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 10 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 2 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 3 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 4 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 5 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 6 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 7 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 8 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Quote 9 Message: 'Price Value' is a TextDecimal field, which Flyweights does not read yet
- Status Information Message: 'Precise Time' is a TextClock field, which Flyweights does not read yet
- Trading Volume Message: 'Time' is a TextClock field, which Flyweights does not read yet
- Turnover Message: 'Time' is a TextClock field, which Flyweights does not read yet
- Vwap Message: 'All Day Vwap Value' is a TextDecimal field, which Flyweights does not read yet
- Yield Message: 'Direct Yield Value' is a TextDecimal field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jpx-sseequities-standard-flex-v19-5:build
```

