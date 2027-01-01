# Koscom Co., Ltd. MDCS Realtime Reference Info and Investor Activities Exture v2.020

Generated Java Flyweights parser for Koscom MDCS Realtime Reference Info and Investor Activities Exture v2.020.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-referenceinfoinvestoractivities-exture-v2-020` builds package `omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BondIndexKrxMessage` | `messages.application` |  | 518 |
| `BondKtbIndexMessage` | `messages.application` |  | 114 |
| `BondKtbIndexTermStructureMessage` | `messages.application` |  | 61 |
| `BondPrimeIndexMessage` | `messages.application` |  | 177 |
| `GlobalIndexMessage` | `messages.application` |  | 59 |
| `KrxEstimatedIndexMessage` | `messages.application` |  | 72 |
| `KrxIndexMessage` | `messages.application` |  | 72 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `SecuritiesBuyInVolumeMessage` | `messages.application` |  | 47 |
| `SecuritiesInvestorActivitiesPerCommoditiesMessage` | `messages.application` |  | 79 |
| `SecuritiesInvestorActivitiesPerIndustryMessage` | `messages.application` |  | 100 |
| `SecuritiesInvestorActivitiesPerIssueEodMessage` | `messages.application` |  | 91 |
| `SecuritiesShortSellingMessage` | `messages.application` |  | 115 |
| `SecuritiesTreasuryStocksTradedMessage` | `messages.application` |  | 52 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-referenceinfoinvestoractivities-exture-v2-020:build
```

