# Bolsas y Mercados Españoles MEFF Replay BmeGate v1.6

Generated Java Flyweights parser for Bme MEFF Replay BmeGate v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MEFF](..).

## Usage

Gradle project `:flyweights-bme-meff-replay-bmegate-v1-6` builds package `omi.flyweights.bme.meff.replay.bmegate.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `FamilyStatusMessage` | `messages.application` |  | 21 |
| `HeartbeatMessage` | `messages.application` |  | 4 |
| `IndicationOfInterestMessage` | `messages.application` |  | 36 |
| `LogonMessage` | `messages.application` |  | 53 |
| `LogonResponseMessage` | `messages.application` |  | 26 |
| `LogoutResponseMessage` | `messages.application` |  | 5 |
| `NetworkStatusMessage` | `messages.application` |  | 5 |
| `NewsMessage` | `messages.application` |  | 82 |
| `OrderBookClearMessage` | `messages.application` |  | 16 |
| `OrderCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `OrderMarketPreTransparencyInformationMessage` | `messages.application` |  | 42 |
| `QuoteCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `QuoteMarketPreTransparencyInformationMessage` | `messages.application` |  | 56 |
| `ReplayRequestAckNackMessage` | `messages.application` |  | 17 |
| `ReplayRequestMessage` | `messages.application` |  | 12 |
| `RfqMarketPreTransparencyInformationMessage` | `messages.application` |  | 189 |
| `SecurityListCancellationReportMessage` | `messages.application` |  | 50 |
| `SecurityListMessage` | `messages.application` |  | 713 |
| `SecurityListUpdateReportMessage` | `messages.application` |  | 713 |
| `SecurityStatusMessage` | `messages.application` |  | 34 |
| `StatisticsMessage` | `messages.application` |  | 17+ |
| `TopOfBookMessage` | `messages.application` |  | 46 |
| `TradeMarketPostTransparencyInformationFullDepthMessage` | `messages.application` |  | 104 |
| `TradeMarketPostTransparencyInformationTopOfBookMessage` | `messages.application` |  | 54 |
| `TradeTradeAmendmentOrCancellationMessage` | `messages.application` |  | 89 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Reject Message: 'Msg Rejected Reference' is a Struct field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bme-meff-replay-bmegate-v1-6:build
```

