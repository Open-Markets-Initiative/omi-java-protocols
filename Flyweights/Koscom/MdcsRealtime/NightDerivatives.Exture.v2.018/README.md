# Koscom Co., Ltd. MDCS Realtime Night Derivatives Exture v2.018

Generated Java Flyweights parser for Koscom MDCS Realtime Night Derivatives Exture v2.018.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-nightderivatives-exture-v2-018` builds package `omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CommodityFuturesSettlementReferenceKtbMessage` | `messages.application` |  | 66 |
| `CommodityFuturesSpotSettlementReferenceMessage` | `messages.application` |  | 55 |
| `DailyDisclosedRfrMessage` | `messages.application` |  | 82 |
| `DerivativesBatchDataMessage` | `messages.application` |  | 1313 |
| `DerivativesDynamicUpperLowerLimitMessage` | `messages.application` |  | 60 |
| `DerivativesGroupOrderAcceptanceHaltMessage` | `messages.application` |  | 28 |
| `DerivativesInvestorActivitiesMessage` | `messages.application` |  | 161 |
| `DerivativesIssueClosingMessage` | `messages.application` |  | 73 |
| `DerivativesMarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `DerivativesMarketOperationTsMessage` | `messages.application` |  | 63 |
| `DerivativesNegotiatedTradeMessage` | `messages.application` |  | 56 |
| `DerivativesOpenInterestMessage` | `messages.application` |  | 39 |
| `DerivativesOrderFilledMessage` | `messages.application` |  | 168 |
| `DerivativesPriceLimitRangeIncreaseMessage` | `messages.application` |  | 60 |
| `DerivativesQuantityAllocationMessage` | `messages.application` |  | 40 |
| `EquityDerivativesAdjustmentDetailsMessage` | `messages.application` |  | 151 |
| `FuturesSettledPriceMessage` | `messages.application` |  | 58 |
| `OptionsBasePriceOfClearingMarginsMessage` | `messages.application` |  | 58 |
| `OptionsImpliedVolatilityMessage` | `messages.application` |  | 45 |
| `OptionsSensitivityMessage` | `messages.application` |  | 140 |
| `PollingDataMessage` | `messages.application` |  | 5 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Derivatives Market Operation Ts Plus Quote Five Levels Message: 'Five Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Derivatives Market Operation Ts Plus Quote Ten Levels Message: 'Ten Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Derivatives Order Filled Plus Quote Five Levels Message: 'Five Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Derivatives Order Filled Plus Quote Ten Levels Message: 'Ten Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Derivatives Quote Five Levels Message: 'Five Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Derivatives Quote Ten Levels Message: 'Ten Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Derivatives Snapshot Five Levels Message: 'Five Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Derivatives Snapshot Ten Levels Message: 'Ten Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-nightderivatives-exture-v2-018:build
```

