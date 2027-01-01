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
| `ControlMessage` | `messages.application` |  | 10 |
| `ParityMessage` | `messages.application` |  | 25 |
| `StatusInformationMessage` | `messages.application` |  | 24 |
| `TradingVolumeMessage` | `messages.application` |  | 25 |
| `TurnoverMessage` | `messages.application` |  | 25 |
| `UpdateNoMessage` | `messages.application` |  | 8 |
| `VwapMessage` | `messages.application` |  | 50 |
| `YieldMessage` | `messages.application` |  | 27 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Market Order Message: two of its fields would both be read as 'quoteQuantityTradingVolumeTurnoverUnitFlag()' once its nested records are read in place
- Open High Low And Current Price Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Over Under Message: two of its fields would both be read as 'quoteQuantityTradingVolumeTurnoverUnitFlag()' once its nested records are read in place
- Quote 1 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 10 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 2 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 3 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 4 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 5 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 6 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 7 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 8 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place
- Quote 9 Message: two of its fields would both be read as 'priceUnitFlag()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jpx-sseequities-standard-flex-v19-5:build
```

