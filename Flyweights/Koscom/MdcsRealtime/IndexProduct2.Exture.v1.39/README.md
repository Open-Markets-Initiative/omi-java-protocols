# Koscom Co., Ltd. MDCS Realtime Index Product 2 Exture v1.39

Generated Java Flyweights parser for Koscom MDCS Realtime Index Product 2 Exture v1.39.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:flyweights-koscom-mdcsrealtime-indexproduct2-exture-v1-39` builds package `omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BondIndexKrxMessage` | `messages.application` |  | 518 |
| `BondKtbIndexMessage` | `messages.application` |  | 114 |
| `BondKtbIndexTermStructureMessage` | `messages.application` |  | 61 |
| `BondPrimeIndexMessage` | `messages.application` |  | 177 |
| `ForeignPartnershipIndex1HolidayMessage` | `messages.application` |  | 49 |
| `ForeignPartnershipIndex1Message` | `messages.application` |  | 39 |
| `ForeignPartnershipIndex2Message` | `messages.application` |  | 73 |
| `GlobalIndexMessage` | `messages.application` |  | 59 |
| `KrxEstimatedIndexMessage` | `messages.application` |  | 72 |
| `KrxIndexMessage` | `messages.application` |  | 72 |
| `KrxUsTreasuryBond10YIndexConstituentMessage` | `messages.application` |  | 685 |
| `KrxUsTreasuryBond10YIndexMessage` | `messages.application` |  | 151 |
| `PollingDataMessage` | `messages.session` |  | 5 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-koscom-mdcsrealtime-indexproduct2-exture-v1-39:build
```

