# Nextrade Nextrade Etp Market Data Common NxtAscii v2.12

Generated Java Flyweights parser for Nextrade Nextrade Etp Market Data Common NxtAscii v2.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nextrade](..).

## Usage

Gradle project `:flyweights-nextrade-nextrade-etpcommon-nxtascii-v2-12` builds package `omi.flyweights.nextrade.nextrade.etpcommon.nxtascii.v2_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BlockBasketTradeDataMessage` | `messages.application` |  | 55 |
| `BrokersAcitityInformationMessage` | `messages.application` |  | 86 |
| `ClosingPriceTradingQuoteMessage` | `messages.application` |  | 53 |
| `EquitiesBatchDataMessage` | `messages.application` |  | 649 |
| `EquitiesSnapshotMmLpQuotesIncluded10LevelMessage` | `messages.application` |  | 930 |
| `EtpConstituentsMessage` | `messages.application` |  | 204 |
| `InvestorActivitiesPerAnIssueEodMessage` | `messages.application` |  | 91 |
| `InvestorActivitiesPerCommoditiesMessage` | `messages.application` |  | 79 |
| `IssueClosingMessage` | `messages.application` |  | 107 |
| `IssueEventMessage` | `messages.application` |  | 43 |
| `MarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `MarketOperationTsMessage` | `messages.application` |  | 63 |
| `MemberFirmImposingLiftingSanctionsMessage` | `messages.application` |  | 41 |
| `MemberInformationMessage` | `messages.application` |  | 202 |
| `MmLpInformationMessage` | `messages.application` |  | 217 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `SecuritiesOrderFilledMessage` | `messages.application` |  | 181 |
| `SecuritiesQuoteMmLpQuotesIncluded10LevelMessage` | `messages.application` |  | 825 |
| `ShortSellingMessage` | `messages.application` |  | 115 |
| `TopFiveTradersActivitiesMessage` | `messages.application` |  | 409 |
| `TradingActivityBySessionPerAnIssueMessage` | `messages.application` |  | 120 |
| `TriggeringRemovingViMessage` | `messages.application` |  | 111 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nextrade-nextrade-etpcommon-nxtascii-v2-12:build
```

