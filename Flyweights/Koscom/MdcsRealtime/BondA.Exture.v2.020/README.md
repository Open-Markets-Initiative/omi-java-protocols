# Koscom Co., Ltd. MDCS Realtime Bond A Exture v2.020

Generated Java Flyweights parser for Koscom MDCS Realtime Bond A Exture v2.020.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-bonda-exture-v2-020` builds package `omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BabyBondsOrderFilledPlusQuoteMessage` | `messages.application` |  | 1058 |
| `BabyBondsQuoteMessage` | `messages.application` |  | 877 |
| `BabyBondsReportingMarketYieldMessage` | `messages.application` |  | 68 |
| `BondIndexKrxMessage` | `messages.application` |  | 518 |
| `BondKtbIndexMessage` | `messages.application` |  | 114 |
| `BondKtbIndexTermStructureMessage` | `messages.application` |  | 61 |
| `BondPrimeIndexMessage` | `messages.application` |  | 177 |
| `BondsBatchDataMessage` | `messages.application` |  | 303 |
| `BondsCreditRatingInformationMessage` | `messages.application` |  | 65 |
| `BondsIsinInformationTextMessage` | `messages.application` |  | 649 |
| `BondsIsinIssueInformationMessage` | `messages.application` |  | 898 |
| `BondsNegotiatedTradeDataMessage` | `messages.application` |  | 36 |
| `BondsOrderFilledMessage` | `messages.application` |  | 218 |
| `BondsTotalRemainingVolumeOnQuotesMessage` | `messages.application` |  | 101 |
| `CorporateBondsReferenceMessage` | `messages.application` |  | 240 |
| `GeneralBondsKtbOrderFilledPlusQuoteMessage` | `messages.application` |  | 638 |
| `GlobalIndexMessage` | `messages.application` |  | 59 |
| `InvestorActivitiesPerBondTypesMessage` | `messages.application` |  | 85 |
| `IssueClosingMessage` | `messages.application` |  | 52 |
| `IssueEventMessage` | `messages.application` |  | 43 |
| `KrxEstimatedIndexMessage` | `messages.application` |  | 72 |
| `KrxIndexMessage` | `messages.application` |  | 72 |
| `KtbAverageYieldMessage` | `messages.application` |  | 32 |
| `KtbConfirmedInfoForWitMessage` | `messages.application` |  | 67 |
| `KtbShortTermYieldMessage` | `messages.application` |  | 32 |
| `MarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `MarketOperationTsMessage` | `messages.application` |  | 63 |
| `MemberFirmSanctionsMessage` | `messages.application` |  | 41 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `RegularBondsDisclosureBasicExchangeRateMessage` | `messages.application` |  | 27 |
| `RegularBondsInstallmentRepaymentDateMessage` | `messages.application` |  | 29 |
| `RegularBondsKtbQuoteMessage` | `messages.application` |  | 457 |
| `RepoBatchDataMessage` | `messages.application` |  | 95 |
| `RepoClassificationDataMessage` | `messages.application` |  | 39 |
| `RepoNegotiatedTradeDataMessage` | `messages.application` |  | 50 |
| `RepoOrderFilledPlusQuoteMessage` | `messages.application` |  | 1581 |
| `RepoQuoteMessage` | `messages.application` |  | 1382 |
| `RepoTradeAvailabilityPerTermMessage` | `messages.application` |  | 54 |
| `RetailBondsTypeCodeMessage` | `messages.application` |  | 52 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-bonda-exture-v2-020:build
```

