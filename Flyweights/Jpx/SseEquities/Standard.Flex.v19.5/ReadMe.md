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
- Market Order Message: 'Sell Order' is not a field of fixed width and position, which is all Flyweights reads yet
- Open High Low And Current Price Message: 'Open' is not a field of fixed width and position, which is all Flyweights reads yet
- Over Under Message: 'Over Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Parity Message: 'Parity Estimated Price' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 1 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 10 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 2 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 3 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 4 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 5 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 6 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 7 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 8 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote 9 Message: 'Ask Quote' is not a field of fixed width and position, which is all Flyweights reads yet
- Status Information Message: 'Status Information' is not a field of fixed width and position, which is all Flyweights reads yet
- Trading Volume Message: 'Trading Volume' is not a field of fixed width and position, which is all Flyweights reads yet
- Turnover Message: 'Turnover In Yen Value' is not a field of fixed width and position, which is all Flyweights reads yet
- Vwap Message: 'All Day Vwap' is not a field of fixed width and position, which is all Flyweights reads yet
- Yield Message: 'Direct Yield' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jpx-sseequities-standard-flex-v19-5:build
```

