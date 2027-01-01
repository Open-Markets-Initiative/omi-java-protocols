# Koscom Co., Ltd. MDCS Realtime Securities A Exture v2.018

Generated Java Flyweights parser for Koscom MDCS Realtime Securities A Exture v2.018.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-securitiesa-exture-v2-018` builds package `omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AnnouncementAllMarketMessage` | `messages.application` |  | 1361 |
| `AnnouncementKonexMessage` | `messages.application` |  | 1361 |
| `AnnouncementKosdaqMessage` | `messages.application` |  | 1361 |
| `AnnouncementKospiMessage` | `messages.application` |  | 1361 |
| `BondIndexKrxMessage` | `messages.application` |  | 518 |
| `BondKtbIndexMessage` | `messages.application` |  | 114 |
| `BondKtbIndexTermStructureMessage` | `messages.application` |  | 61 |
| `BondPrimeIndexMessage` | `messages.application` |  | 177 |
| `BondsBatchDataMessage` | `messages.application` |  | 303 |
| `CorporateBondsReferenceMessage` | `messages.application` |  | 240 |
| `GlobalIndexMessage` | `messages.application` |  | 59 |
| `IssueEventMessage` | `messages.application` |  | 43 |
| `KrxEstimatedIndexMessage` | `messages.application` |  | 72 |
| `KrxIndexMessage` | `messages.application` |  | 72 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `PreMarketAnnouncementAllMarketMessage` | `messages.application` |  | 1361 |
| `PreMarketAnnouncementKonexMessage` | `messages.application` |  | 1361 |
| `PreMarketAnnouncementKosdaqMessage` | `messages.application` |  | 1361 |
| `PreMarketAnnouncementKospiMessage` | `messages.application` |  | 1361 |
| `RegularBondsInstallmentRepaymentDateMessage` | `messages.application` |  | 29 |
| `RepoBatchDataMessage` | `messages.application` |  | 95 |
| `RepoClassificationDataMessage` | `messages.application` |  | 39 |
| `RepoTradeAvailabilityPerTermMessage` | `messages.application` |  | 54 |
| `RetailBondsTypeCodeMessage` | `messages.application` |  | 52 |
| `SecuritiesABloxTradeQuotesMessage` | `messages.application` |  | 42 |
| `SecuritiesBuyInVolumeMessage` | `messages.application` |  | 47 |
| `SecuritiesClosingDateMessage` | `messages.application` |  | 25 |
| `SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage` | `messages.application` |  | 77 |
| `SecuritiesCurrentMovementMessage` | `messages.application` |  | 53 |
| `SecuritiesDeterminationOfBasePriceMessage` | `messages.application` |  | 62 |
| `SecuritiesDividendYieldPerIndustryMessage` | `messages.application` |  | 31 |
| `SecuritiesElwBatchDataMessage` | `messages.application` |  | 925 |
| `SecuritiesEquitiesBatchDataMessage` | `messages.application` |  | 627 |
| `SecuritiesEquitiesChangesOfBatchDataMessage` | `messages.application` |  | 124 |
| `SecuritiesEquityIndexIndicatorMessage` | `messages.application` |  | 180 |
| `SecuritiesEtnBatchDataMessage` | `messages.application` |  | 255 |
| `SecuritiesEtnEarlyRedemptionMessage` | `messages.application` |  | 83 |
| `SecuritiesEtpConstituentsMessage` | `messages.application` |  | 204 |
| `SecuritiesGroupOrderAcceptanceHaltMessage` | `messages.application` |  | 28 |
| `SecuritiesInvestorActivitiesPerCommoditiesMessage` | `messages.application` |  | 79 |
| `SecuritiesInvestorActivitiesPerIndustryMessage` | `messages.application` |  | 100 |
| `SecuritiesInvestorActivitiesPerIssueEodMessage` | `messages.application` |  | 91 |
| `SecuritiesIssueClosingMessage` | `messages.application` |  | 107 |
| `SecuritiesKnockOutElwMessage` | `messages.application` |  | 534 |
| `SecuritiesKnockOutUnderlyingMessage` | `messages.application` |  | 90 |
| `SecuritiesMarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `SecuritiesMarketOperationTsMessage` | `messages.application` |  | 63 |
| `SecuritiesMemberFirmSanctionsMessage` | `messages.application` |  | 41 |
| `SecuritiesMemberInformationMessage` | `messages.application` |  | 202 |
| `SecuritiesMmLpInformationMessage` | `messages.application` |  | 195 |
| `SecuritiesNegotiatedTradeMessage` | `messages.application` |  | 55 |
| `SecuritiesOrderFilledMessage` | `messages.application` |  | 181 |
| `SecuritiesProgramTradingActivityPerInvestorMessage` | `messages.application` |  | 159 |
| `SecuritiesProgramTradingInformationOfTotalAggregatedMessage` | `messages.application` |  | 377 |
| `SecuritiesProgramTradingInformationPerIssueAggregatedMessage` | `messages.application` |  | 395 |
| `SecuritiesQuantityAllocationMessage` | `messages.application` |  | 40 |
| `SecuritiesRandomEndMessage` | `messages.application` |  | 30 |
| `SecuritiesShortSellingMessage` | `messages.application` |  | 115 |
| `SecuritiesTopFiveTradersActivitiesMessage` | `messages.application` |  | 409 |
| `SecuritiesTreasuryStocksBatchMessage` | `messages.application` |  | 130 |
| `SecuritiesTreasuryStocksTradedMessage` | `messages.application` |  | 52 |
| `SecuritiesTriggeringViMessage` | `messages.application` |  | 111 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Securities Quote Mm Lp Excluded Message: 'Ten Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Securities Quote Mm Lp Included Message: 'Ten Levels With LP' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Securities Snapshot Mm Lp Excluded Message: 'Ten Levels' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Securities Snapshot Mm Lp Included Message: 'Ten Levels With LP' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-securitiesa-exture-v2-018:build
```

