# Koscom Co., Ltd. MDCS Realtime Commodities Exture v2.018

Generated Java Flyweights parser for Koscom MDCS Realtime Commodities Exture v2.018.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-commodities-exture-v2-018` builds package `omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_018`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BondIndexKrxMessage` | `messages.application` |  | 518 |
| `BondKtbIndexMessage` | `messages.application` |  | 114 |
| `BondKtbIndexTermStructureMessage` | `messages.application` |  | 61 |
| `BondPrimeIndexMessage` | `messages.application` |  | 177 |
| `EmissionsAuctionResultsMessage` | `messages.application` |  | 90 |
| `EmissionsBatchDataMessage` | `messages.application` |  | 410 |
| `EmissionsDeterminationOfBasePriceMessage` | `messages.application` |  | 84 |
| `EmissionsIssueClosingMessage` | `messages.application` |  | 107 |
| `EmissionsMarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `EmissionsMarketOperationTsMessage` | `messages.application` |  | 63 |
| `EmissionsMarketOperationTsPlusQuoteMessage` | `messages.application` |  | 340 |
| `EmissionsNegotiatedTradeMessage` | `messages.application` |  | 76 |
| `EmissionsOrderFilledMessage` | `messages.application` |  | 143 |
| `EmissionsOrderFilledPlusQuoteMessage` | `messages.application` |  | 397 |
| `EmissionsQuoteMessage` | `messages.application` |  | 320 |
| `EmissionsSnapshotMessage` | `messages.application` |  | 413 |
| `ExternalGoldSpotClosingPriceMessage` | `messages.application` |  | 120 |
| `GlobalIndexMessage` | `messages.application` |  | 59 |
| `KrxEstimatedIndexMessage` | `messages.application` |  | 72 |
| `KrxIndexMessage` | `messages.application` |  | 72 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `SpotGoldBatchDataMessage` | `messages.application` |  | 408 |
| `SpotGoldIssueClosingMessage` | `messages.application` |  | 107 |
| `SpotGoldMarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `SpotGoldMarketOperationTsMessage` | `messages.application` |  | 63 |
| `SpotGoldMarketOperationTsPlusQuoteMessage` | `messages.application` |  | 810 |
| `SpotGoldNegotiatedTradeMessage` | `messages.application` |  | 93 |
| `SpotGoldOrderFilledMessage` | `messages.application` |  | 158 |
| `SpotGoldOrderFilledPlusQuoteMessage` | `messages.application` |  | 882 |
| `SpotGoldQuoteMessage` | `messages.application` |  | 790 |
| `SpotGoldRandomEndMessage` | `messages.application` |  | 30 |
| `SpotGoldSnapshotMessage` | `messages.application` |  | 849 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-commodities-exture-v2-018:build
```

