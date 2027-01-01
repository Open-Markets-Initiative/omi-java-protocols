# Bolsas y Mercados Españoles BME Fixed Income Market And Order BmeGate v1.6

Generated Java Flyweights parser for Bme BME Fixed Income Market And Order BmeGate v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BME Fixed Income](..).

## Usage

Gradle project `:flyweights-bme-bmefixedincome-marketandorder-bmegate-v1-6` builds package `omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` |  | 83 |
| `ExecutionPrivateInformation1LegBuyMarketOrderMessage` | `messages.application` |  | 163 |
| `ExecutionPrivateInformation1LegSellMarketOrderMessage` | `messages.application` |  | 163 |
| `ExecutionPrivateInformation2LegsMessage` | `messages.application` |  | 184 |
| `HeartbeatMessage` | `messages.application` |  | 4 |
| `IndicationOfInterestMessage` | `messages.application` |  | 35 |
| `LogonMessage` | `messages.application` |  | 53 |
| `LogonResponseMessage` | `messages.application` |  | 26 |
| `LogoutResponseMessage` | `messages.application` |  | 5 |
| `MassOrderquoteCancellationCompletionMessage` | `messages.application` |  | 19 |
| `MassOrderquoteCancellationMessage` | `messages.application` |  | 48 |
| `MassOrderquoteCancellationRejectMessage` | `messages.application` |  | 14 |
| `NetworkStatusMessage` | `messages.application` |  | 5 |
| `NewQuoteMessage` | `messages.application` |  | 34 |
| `NewsMessage` | `messages.application` |  | 82 |
| `OrderAndQuoteClientDataMessage` | `messages.application` |  | 64 |
| `OrderAndQuoteClientDataParametersAckNackMessage` | `messages.application` |  | 69 |
| `OrderBookClearMessage` | `messages.application` |  | 16 |
| `OrderCancelRejectMessage` | `messages.application` |  | 23 |
| `OrderCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 12 |
| `OrderMarketPreTransparencyInformationMessage` | `messages.application` |  | 49 |
| `QuoteCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `QuoteCancellationRequestMessage` | `messages.application` |  | 10 |
| `QuoteMarketPreTransparencyInformationMessage` | `messages.application` |  | 72 |
| `QuoteModificationRequestMessage` | `messages.application` |  | 26 |
| `QuoteStatusMessage` | `messages.application` |  | 108 |
| `RejectMessage` | `messages.application` |  | 70 |
| `RfqMarketPreTransparencyInformationMessage` | `messages.application` |  | 189 |
| `SecurityListCancellationReportMessage` | `messages.application` |  | 50 |
| `SecurityListMessage` | `messages.application` |  | 450 |
| `SecurityListUpdateReportMessage` | `messages.application` |  | 450 |
| `SecurityStatusMessage` | `messages.application` |  | 59 |
| `SimpleNewOrderMessage` | `messages.application` |  | 28 |
| `SimpleNewOrderWithClientDataMessage` | `messages.application` |  | 84 |
| `SimpleOrderModificationMessage` | `messages.application` |  | 27 |
| `SimpleOrderModificationWithClientDataMessage` | `messages.application` |  | 83 |
| `SimpleOrderStatusMessage` | `messages.application` |  | 70 |
| `StatisticsMessage` | `messages.application` |  | 17+ |
| `TopOfBookMessage` | `messages.application` |  | 60 |
| `TradeMarketPostTransparencyInformationFullDepthMessage` | `messages.application` |  | 142 |
| `TradeMarketPostTransparencyInformationTopOfBookMessage` | `messages.application` |  | 78 |
| `TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage` | `messages.application` |  | 255 |
| `TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage` | `messages.application` |  | 255 |
| `TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage` | `messages.application` |  | 367 |
| `TradeTradeAmendmentOrCancellationMessage` | `messages.application` |  | 125 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bme-bmefixedincome-marketandorder-bmegate-v1-6:build
```

