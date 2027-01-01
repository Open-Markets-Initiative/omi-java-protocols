# Nextrade Nextrade Etp Market Data 3 Level NxtAscii v2.12

Generated Java Flyweights parser for Nextrade Nextrade Etp Market Data 3 Level NxtAscii v2.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nextrade](..).

## Usage

Gradle project `:flyweights-nextrade-nextrade-etp3level-nxtascii-v2-12` builds package `omi.flyweights.nextrade.nextrade.etp3level.nxtascii.v2_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClosingPriceTradingQuoteMessage` | `messages.application` |  | 53 |
| `IssueClosingMessage` | `messages.application` |  | 107 |
| `MarketOperationTsMessage` | `messages.application` |  | 63 |
| `MarketOperationTsPlusQuoteMmLpQuotesIncluded3LevelMessage` | `messages.application` |  | 355 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `SecuritiesOrderFilledMessage` | `messages.application` |  | 181 |
| `SecuritiesOrderFilledPlusQuoteMmLpQuotesIncluded3LevelMessage` | `messages.application` |  | 428 |
| `SecuritiesQuoteMmLpQuotesIncluded3LevelMessage` | `messages.application` |  | 335 |
| `TriggeringRemovingViMessage` | `messages.application` |  | 111 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nextrade-nextrade-etp3level-nxtascii-v2-12:build
```

