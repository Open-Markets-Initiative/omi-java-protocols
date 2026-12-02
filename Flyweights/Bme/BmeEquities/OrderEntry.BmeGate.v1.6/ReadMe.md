# Bolsas y Mercados Españoles BME Equities Order Entry BmeGate v1.6

Generated Java Flyweights parser for Bme BME Equities Order Entry BmeGate v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BME Equities](..).

## Usage

Gradle project `:flyweights-bme-bmeequities-orderentry-bmegate-v1-6` builds package `omi.flyweights.bme.bmeequities.orderentry.bmegate.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` |  | 83 |
| `ExecutionPrivateInformation1LegBuyOrderEntryMessage` | `messages.application` |  | 100 |
| `ExecutionPrivateInformation1LegSellOrderEntryMessage` | `messages.application` |  | 100 |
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
| `OrderCancelRejectMessage` | `messages.application` |  | 23 |
| `OrderCancellationMarketMemberMessage` | `messages.application` |  | 25 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 12 |
| `QuoteCancellationMarketMemberMessage` | `messages.application` |  | 25 |
| `QuoteCancellationRequestMessage` | `messages.application` |  | 10 |
| `QuoteModificationRequestMessage` | `messages.application` |  | 26 |
| `QuoteStatusMessage` | `messages.application` |  | 92 |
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
| `TradeTradeAmendmentOrCancellation1LegBuyPrivateInformationMessage` | `messages.application` |  | 317 |
| `TradeTradeAmendmentOrCancellation1LegSellPrivateInformationMessage` | `messages.application` |  | 317 |
| `TradeTradeAmendmentOrCancellation2LegsPrivateInformationMessage` | `messages.application` |  | 536 |
| `TradingSessionStatusMessage` | `messages.application` |  | 15 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Reject Message: 'Msg Rejected Reference' is a Struct field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bme-bmeequities-orderentry-bmegate-v1-6:build
```

