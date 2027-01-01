# Bolsas y Mercados Españoles BME Equities Replay BmeGate v1.6

Generated Java Flyweights parser for Bme BME Equities Replay BmeGate v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BME Equities](..).

## Usage

Gradle project `:flyweights-bme-bmeequities-replay-bmegate-v1-6` builds package `omi.flyweights.bme.bmeequities.replay.bmegate.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatMessage` | `messages.application` |  | 4 |
| `LogonMessage` | `messages.application` |  | 53 |
| `LogonResponseMessage` | `messages.application` |  | 26 |
| `LogoutResponseMessage` | `messages.application` |  | 5 |
| `NetworkStatusMessage` | `messages.application` |  | 5 |
| `NewsMessage` | `messages.application` |  | 82 |
| `OrderBookClearMessage` | `messages.application` |  | 16 |
| `OrderCancellationMarketMemberMessage` | `messages.application` |  | 25 |
| `OrderMarketPreTransparencyInformationMessage` | `messages.application` |  | 42 |
| `QuoteCancellationMarketMemberMessage` | `messages.application` |  | 25 |
| `QuoteMarketPreTransparencyInformationMessage` | `messages.application` |  | 57 |
| `RejectMessage` | `messages.application` |  | 70 |
| `ReplayRequestAckNackMessage` | `messages.application` |  | 17 |
| `ReplayRequestMessage` | `messages.application` |  | 12 |
| `SecurityListCancellationReportMessage` | `messages.application` |  | 50 |
| `SecurityListMessage` | `messages.application` |  | 976 |
| `SecurityListUpdateReportMessage` | `messages.application` |  | 976 |
| `SecurityStatusMessage` | `messages.application` |  | 115 |
| `StatisticsMessage` | `messages.application` |  | 17+ |
| `TopOfBookMessage` | `messages.application` |  | 44 |
| `TradeMarketPostTransparencyInformationFullDepthMessage` | `messages.application` |  | 105 |
| `TradeMarketPostTransparencyInformationTopOfBookMessage` | `messages.application` |  | 55 |
| `TradeTradeAmendmentOrCancellationMessage` | `messages.application` |  | 98 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bme-bmeequities-replay-bmegate-v1-6:build
```

