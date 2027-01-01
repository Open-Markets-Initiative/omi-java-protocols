# Koscom Co., Ltd. MDCS Realtime Koscom Exture v1.20

Generated Java Flyweights parser for Koscom MDCS Realtime Koscom Exture v1.20.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-koscom-exture-v1-20` builds package `omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DomesticEtfEstimatedInavMessage` | `messages.application` |  | 45 |
| `DomesticEtfInavMessage` | `messages.application` |  | 65 |
| `ElwInvestmentIndicatorSensitivityMessage` | `messages.application` |  | 105 |
| `EtfRiskAppraisementMessage` | `messages.application` |  | 195 |
| `EtfTrackingErrorMessage` | `messages.application` |  | 55 |
| `EtnDisparateRatioMessage` | `messages.application` |  | 95 |
| `EtnIivMessage` | `messages.application` |  | 65 |
| `EtpOperatorInformationMessage` | `messages.application` |  | 125 |
| `EtpPdfMessage` | `messages.application` |  | 155 |
| `EtpTransferAgentBatchMessage` | `messages.application` |  | 245 |
| `GlobalEtfInavMessage` | `messages.application` |  | 65 |
| `GlobalEtfTrackingErrorMessage` | `messages.application` |  | 55 |
| `KBondMessage` | `messages.application` |  | 145 |
| `KOtcIssueClosingMessage` | `messages.application` |  | 35 |
| `KOtcMarketActionMessage` | `messages.application` |  | 95 |
| `KOtcMarketOperationMessage` | `messages.application` |  | 25 |
| `KOtcOrderFilledMessage` | `messages.application` |  | 245 |
| `KOtcQuoteMessage` | `messages.application` |  | 195 |
| `KabiBondIndexMessage` | `messages.application` |  | 109 |
| `KebiBondIndexMessage` | `messages.application` |  | 109 |
| `KisBondIndexMessage` | `messages.application` |  | 109 |
| `KisIndexMessage` | `messages.application` |  | 72 |
| `LoanTransactionAvailableQuantityMessage` | `messages.application` |  | 45 |
| `MkfBondIndexMessage` | `messages.application` |  | 109 |
| `MkfIndexJpyMessage` | `messages.application` |  | 72 |
| `MkfIndexMessage` | `messages.application` |  | 72 |
| `NicepniBondIndexMessage` | `messages.application` |  | 109 |
| `OtcBondTradedInfoMessage` | `messages.application` |  | 105 |
| `OtcBondTradesPerInstitutionMessage` | `messages.application` |  | 105 |
| `OtcBondTypesPerInvestorMessage` | `messages.application` |  | 135 |
| `SyntheticEtfConstituentsMessage` | `messages.application` |  | 195 |
| `WisefnIndexMessage` | `messages.application` |  | 72 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-koscom-exture-v1-20:build
```

