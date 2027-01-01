# Bolsas y Mercados Españoles BME Equities Market And Order BmeGate v1.6

Generated Java Flyweights parser for Bme BME Equities Market And Order BmeGate v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BME Equities](..).

## Usage

Gradle project `:flyweights-bme-bmeequities-marketandorder-bmegate-v1-6` builds package `omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` |  | 83 |
| `ExecutionPrivateInformation1LegBuyMarketOrderMessage` | `messages.application` |  | 125 |
| `ExecutionPrivateInformation1LegSellMarketOrderMessage` | `messages.application` |  | 125 |
| `ExecutionPrivateInformation2LegsMessage` | `messages.application` |  | 145 |
| `HeartbeatMessage` | `messages.application` |  | 4 |
| `LogonMessage` | `messages.application` |  | 53 |
| `LogonResponseMessage` | `messages.application` |  | 26 |
| `LogoutResponseMessage` | `messages.application` |  | 5 |
| `MassOrderquoteCancellationCompletionMessage` | `messages.application` |  | 18 |
| `MassOrderquoteCancellationMessage` | `messages.application` |  | 38 |
| `MassOrderquoteCancellationRejectMessage` | `messages.application` |  | 14 |
| `NetworkStatusMessage` | `messages.application` |  | 5 |
| `NewQuoteMessage` | `messages.application` |  | 34 |
| `NewsMessage` | `messages.application` |  | 82 |
| `OrderAndQuoteClientDataMessage` | `messages.application` |  | 97 |
| `OrderAndQuoteClientDataParametersAckNackMessage` | `messages.application` |  | 102 |
| `OrderBookClearMessage` | `messages.application` |  | 16 |
| `OrderCancelRejectMessage` | `messages.application` |  | 23 |
| `OrderCancellationMarketMemberMessage` | `messages.application` |  | 25 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 12 |
| `OrderMarketPreTransparencyInformationMessage` | `messages.application` |  | 42 |
| `QuoteCancellationMarketMemberMessage` | `messages.application` |  | 25 |
| `QuoteCancellationRequestMessage` | `messages.application` |  | 10 |
| `QuoteMarketPreTransparencyInformationMessage` | `messages.application` |  | 57 |
| `QuoteModificationRequestMessage` | `messages.application` |  | 26 |
| `QuoteStatusMessage` | `messages.application` |  | 92 |
| `RejectMessage` | `messages.application` |  | 70 |
| `SecurityListCancellationReportMessage` | `messages.application` |  | 50 |
| `SecurityListMessage` | `messages.application` |  | 976 |
| `SecurityListUpdateReportMessage` | `messages.application` |  | 976 |
| `SecurityStatusMessage` | `messages.application` |  | 115 |
| `SimpleNewOrderMessage` | `messages.application` |  | 29 |
| `SimpleNewOrderWithClientDataMessage` | `messages.application` |  | 118 |
| `SimpleOrderModificationMessage` | `messages.application` |  | 27 |
| `SimpleOrderModificationWithClientDataMessage` | `messages.application` |  | 116 |
| `SimpleOrderStatusMessage` | `messages.application` |  | 62 |
| `StatisticsMessage` | `messages.application` |  | 17+ |
| `TopOfBookMessage` | `messages.application` |  | 44 |
| `TradeMarketPostTransparencyInformationFullDepthMessage` | `messages.application` |  | 105 |
| `TradeMarketPostTransparencyInformationTopOfBookMessage` | `messages.application` |  | 55 |
| `TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage` | `messages.application` |  | 317 |
| `TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage` | `messages.application` |  | 317 |
| `TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage` | `messages.application` |  | 536 |
| `TradeTradeAmendmentOrCancellationMessage` | `messages.application` |  | 98 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bme-bmeequities-marketandorder-bmegate-v1-6:build
```

