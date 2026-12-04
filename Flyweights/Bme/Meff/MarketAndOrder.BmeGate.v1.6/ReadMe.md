# Bolsas y Mercados Españoles MEFF Market And Order BmeGate v1.6

Generated Java Flyweights parser for Bme MEFF Market And Order BmeGate v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MEFF](..).

## Usage

Gradle project `:flyweights-bme-meff-marketandorder-bmegate-v1-6` builds package `omi.flyweights.bme.meff.marketandorder.bmegate.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` |  | 83 |
| `DeltaProtectionParametersAckNackMessage` | `messages.application` |  | 17 |
| `DeltaProtectionParametersMessage` | `messages.application` |  | 12 |
| `ExecutionPrivateInformation1LegBuyMarketOrderMessage` | `messages.application` |  | 124 |
| `ExecutionPrivateInformation1LegSellMarketOrderMessage` | `messages.application` |  | 124 |
| `ExecutionPrivateInformation2LegsMessage` | `messages.application` |  | 144 |
| `FamilyStatusMessage` | `messages.application` |  | 21 |
| `HeartbeatMessage` | `messages.application` |  | 4 |
| `IndicationOfInterestMessage` | `messages.application` |  | 36 |
| `LogonMessage` | `messages.application` |  | 53 |
| `LogonResponseMessage` | `messages.application` |  | 26 |
| `LogoutResponseMessage` | `messages.application` |  | 5 |
| `MassOrderquoteCancellationCompletionMessage` | `messages.application` |  | 18 |
| `MassOrderquoteCancellationMessage` | `messages.application` |  | 18 |
| `MassOrderquoteCancellationRejectMessage` | `messages.application` |  | 14 |
| `NetworkStatusMessage` | `messages.application` |  | 5 |
| `NewQuoteMessage` | `messages.application` |  | 34 |
| `NewsMessage` | `messages.application` |  | 82 |
| `OrderAndQuoteClientDataMessage` | `messages.application` |  | 78 |
| `OrderAndQuoteClientDataParametersAckNackMessage` | `messages.application` |  | 83 |
| `OrderBookClearMessage` | `messages.application` |  | 16 |
| `OrderCancelRejectMessage` | `messages.application` |  | 23 |
| `OrderCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 12 |
| `OrderMarketPreTransparencyInformationMessage` | `messages.application` |  | 42 |
| `QuoteCancellationMarketMemberMessage` | `messages.application` |  | 24 |
| `QuoteCancellationRequestMessage` | `messages.application` |  | 10 |
| `QuoteMarketPreTransparencyInformationMessage` | `messages.application` |  | 56 |
| `QuoteModificationRequestMessage` | `messages.application` |  | 26 |
| `QuoteStatusMessage` | `messages.application` |  | 92 |
| `RfqMarketPreTransparencyInformationMessage` | `messages.application` |  | 189 |
| `SecurityListCancellationReportMessage` | `messages.application` |  | 50 |
| `SecurityListMessage` | `messages.application` |  | 713 |
| `SecurityListUpdateReportMessage` | `messages.application` |  | 713 |
| `SecurityStatusMessage` | `messages.application` |  | 34 |
| `SimpleNewOrderMessage` | `messages.application` |  | 28 |
| `SimpleNewOrderWithClientDataMessage` | `messages.application` |  | 98 |
| `SimpleOrderModificationMessage` | `messages.application` |  | 27 |
| `SimpleOrderModificationWithClientDataMessage` | `messages.application` |  | 97 |
| `SimpleOrderStatusMessage` | `messages.application` |  | 62 |
| `StatisticsMessage` | `messages.application` |  | 17+ |
| `TopOfBookMessage` | `messages.application` |  | 46 |
| `TradeMarketPostTransparencyInformationFullDepthMessage` | `messages.application` |  | 104 |
| `TradeMarketPostTransparencyInformationTopOfBookMessage` | `messages.application` |  | 54 |
| `TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage` | `messages.application` |  | 255 |
| `TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage` | `messages.application` |  | 255 |
| `TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage` | `messages.application` |  | 398 |
| `TradeTradeAmendmentOrCancellationMessage` | `messages.application` |  | 89 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Reject Message: 'Msg Rejected Reference' is a Struct field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bme-meff-marketandorder-bmegate-v1-6:build
```

