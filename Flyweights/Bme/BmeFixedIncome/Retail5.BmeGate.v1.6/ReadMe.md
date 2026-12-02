# Bolsas y Mercados Españoles BME Fixed Income Retail Top Of Book Five Levels BmeGate v1.6

Generated Java Flyweights parser for Bme BME Fixed Income Retail Top Of Book Five Levels BmeGate v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BME Fixed Income](..).

## Usage

Gradle project `:flyweights-bme-bmefixedincome-retail5-bmegate-v1-6` builds package `omi.flyweights.bme.bmefixedincome.retail5.bmegate.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatMessage` | `messages.application` |  | 4 |
| `IndicationOfInterestMessage` | `messages.application` |  | 35 |
| `LogonResponseMessage` | `messages.application` |  | 26 |
| `LogoutResponseMessage` | `messages.application` |  | 5 |
| `NetworkStatusMessage` | `messages.application` |  | 5 |
| `NewsMessage` | `messages.application` |  | 82 |
| `RfqMarketPreTransparencyInformationMessage` | `messages.application` |  | 189 |
| `SecurityListCancellationReportMessage` | `messages.application` |  | 50 |
| `SecurityListMessage` | `messages.application` |  | 450 |
| `SecurityListUpdateReportMessage` | `messages.application` |  | 450 |
| `SecurityStatusMessage` | `messages.application` |  | 59 |
| `StatisticsMessage` | `messages.application` |  | 17+ |
| `TopOfBookRetail5LevelsMessage` | `messages.application` |  | 236 |
| `TopOfBookRetailMessage` | `messages.application` |  | 60 |
| `TradeMarketPostTransparencyInformationTopOfBookMessage` | `messages.application` |  | 78 |
| `TradeTradeAmendmentOrCancellationMessage` | `messages.application` |  | 125 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bme-bmefixedincome-retail5-bmegate-v1-6:build
```

