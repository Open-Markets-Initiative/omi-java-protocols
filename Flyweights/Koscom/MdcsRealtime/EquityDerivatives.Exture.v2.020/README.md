# Koscom Co., Ltd. MDCS Realtime Equity Derivatives Exture v2.020

Generated Java Flyweights parser for Koscom MDCS Realtime Equity Derivatives Exture v2.020.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-equityderivatives-exture-v2-020` builds package `omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_020`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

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
| `EquityDerivativesUnderlyingSnapshotKosdaqMessage` | `messages.application` |  | 131 |
| `EquityDerivativesUnderlyingSnapshotKospiMessage` | `messages.application` |  | 131 |
| `EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage` | `messages.application` |  | 131 |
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
| `SecuritiesClosingDateMessage` | `messages.application` |  | 25 |
| `SecuritiesDividendYieldPerIndustryMessage` | `messages.application` |  | 31 |
| `SecuritiesEquitiesBatchDataMessage` | `messages.application` |  | 627 |
| `SecuritiesEquityIndexIndicatorMessage` | `messages.application` |  | 180 |
| `SecuritiesMemberInformationMessage` | `messages.application` |  | 202 |
| `SecuritiesMmLpInformationMessage` | `messages.application` |  | 195 |
| `SecuritiesTreasuryStocksBatchMessage` | `messages.application` |  | 130 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-equityderivatives-exture-v2-020:build
```

