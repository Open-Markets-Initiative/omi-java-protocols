# Koscom Co., Ltd. MDCS Realtime Securities B Exture v2.018

Generated Java Flyweights parser for Koscom MDCS Realtime Securities B Exture v2.018.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-securitiesb-exture-v2-018` builds package `omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_018`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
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
| `SecuritiesOneSidedAuctionMessage` | `messages.application` |  | 62 |
| `SecuritiesOrderFilledMessage` | `messages.application` |  | 181 |
| `SecuritiesProgramTradingActivityPerInvestorMessage` | `messages.application` |  | 159 |
| `SecuritiesProgramTradingInformationOfTotalAggregatedMessage` | `messages.application` |  | 377 |
| `SecuritiesProgramTradingInformationPerIssueAggregatedMessage` | `messages.application` |  | 395 |
| `SecuritiesQuantityAllocationMessage` | `messages.application` |  | 40 |
| `SecuritiesQuoteMmLpExcludedMessage` | `messages.application` |  | 585 |
| `SecuritiesQuoteMmLpIncludedMessage` | `messages.application` |  | 825 |
| `SecuritiesRandomEndMessage` | `messages.application` |  | 30 |
| `SecuritiesShortSellingMessage` | `messages.application` |  | 115 |
| `SecuritiesSnapshotMmLpExcludedKonexMessage` | `messages.application` |  | 680 |
| `SecuritiesSnapshotMmLpExcludedMessage` | `messages.application` |  | 680 |
| `SecuritiesSnapshotMmLpIncludedMessage` | `messages.application` |  | 930 |
| `SecuritiesTopFiveTradersActivitiesMessage` | `messages.application` |  | 409 |
| `SecuritiesTreasuryStocksBatchMessage` | `messages.application` |  | 130 |
| `SecuritiesTreasuryStocksTradedMessage` | `messages.application` |  | 52 |
| `SecuritiesTriggeringViMessage` | `messages.application` |  | 111 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-securitiesb-exture-v2-018:build
```

