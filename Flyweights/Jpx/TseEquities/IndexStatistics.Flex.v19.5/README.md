# Japan Exchange Group IndexStatistics Flex v19.5

Generated Java Flyweights parser for Jpx IndexStatistics Flex v19.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Tokyo Stock Exchange Equities](..).

## Usage

Gradle project `:flyweights-jpx-tseequities-indexstatistics-flex-v19-5` builds package `omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ControlMessage` | `messages.application` |  | 10 |
| `EstimatedTotalTradingVolumeMessage` | `messages.application` |  | 29 |
| `EstimatedTotalTurnoverMessage` | `messages.application` |  | 30 |
| `IndexOpenHighLowAndClosingPricesMessage` | `messages.application` |  | 123 |
| `MarketValueMessage` | `messages.application` |  | 43 |
| `NumberOfGainersDeclinersMessage` | `messages.application` |  | 82 |
| `SimpleStockPriceAverageByIndustryMessage` | `messages.application` |  | 44 |
| `SimpleStockPriceAverageMessage` | `messages.application` |  | 44 |
| `SimpleYieldMessage` | `messages.application` |  | 30 |
| `SpecialQuotationMessage` | `messages.application` |  | 29 |
| `TostnetStatisticsMessage` | `messages.application` |  | 146 |
| `VwapByMarketMessage` | `messages.application` |  | 45 |
| `WeightedStockPriceAverageMessage` | `messages.application` |  | 44 |
| `WeightedYieldMessage` | `messages.application` |  | 30 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Japanese Yen Cb Indicator Message: two of its fields would both be read as 'simpleAverageUnitFlag()' once its nested records are read in place
- Ranking By Net Change Message: 'Top Rank By Net Change' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Ranking By Net Change Rate Message: 'Top Rank By Net Change Rate' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Ranking By Trading Volume Message: 'Top Rank By Trading Volume' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Ranking By Turnover Message: 'Top Rank By Turnover' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jpx-tseequities-indexstatistics-flex-v19-5:build
```

