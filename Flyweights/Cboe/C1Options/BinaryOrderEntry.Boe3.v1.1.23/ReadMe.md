# Chicago Board Options Exchange Binary Order Entry Boe3 v1.1.23

Generated Java Flyweights parser for Cboe Binary Order Entry Boe3 v1.1.23.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe C1 Options](..).

## Usage

Gradle project `:flyweights-cboe-c1options-binaryorderentry-boe3-v1-1-23` builds package `omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddFloorTradeMessage` | `messages.application` |  | 123 |
| `AddFloorTradeRejectedMessage` | `messages.application` |  | 91 |
| `CancelOrderMessage` | `messages.application` |  | 30 |
| `CancelRejectedMessage` | `messages.application` |  | 99 |
| `ComplexQuoteExecutionMessage` | `messages.application` |  | 93 |
| `ComplexQuoteUpdateMessage` | `messages.application` |  | 60+ |
| `ComplexQuoteUpdateShortMessage` | `messages.application` |  | 40+ |
| `CrossOrderAcknowledgmentMessage` | `messages.application` |  | 71+ |
| `CrossOrderCancelledMessage` | `messages.application` |  | 36+ |
| `CrossOrderRejectedMessage` | `messages.application` |  | 95 |
| `DeleteFloorTradeAcknowledgementMessage` | `messages.application` |  | 38 |
| `DeleteFloorTradeMessage` | `messages.application` |  | 52 |
| `DeleteFloorTradeRejectedMessage` | `messages.application` |  | 99 |
| `DoneForDayMessage` | `messages.application` |  | 46 |
| `FloorOrderRepresentedMessage` | `messages.application` |  | 50 |
| `FloorTradeConfirmationMessage` | `messages.application` |  | 60 |
| `FloorTradeConfirmationRejectedMessage` | `messages.application` |  | 99 |
| `FloorTradeNotificationMessage` | `messages.application` |  | 69 |
| `LoginRequestMessage` | `messages.session` |  | 20+ |
| `LoginResponseMessage` | `messages.session` |  | 66+ |
| `LogoutResponseMessage` | `messages.session` |  | 61 |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 42 |
| `MassCancelRejectedMessage` | `messages.application` |  | 91 |
| `ModifyOrderMessage` | `messages.application` |  | 117 |
| `ModifyRejectedMessage` | `messages.application` |  | 119 |
| `NewComplexInstrumentAcceptedMessage` | `messages.application` |  | 43+ |
| `NewComplexInstrumentMessage` | `messages.application` |  | 27+ |
| `NewComplexInstrumentRejectedMessage` | `messages.application` |  | 95 |
| `OrderAcknowledgementMessage` | `messages.application` |  | 93 |
| `OrderCancelledMessage` | `messages.application` |  | 56 |
| `OrderExecutionMessage` | `messages.application` |  | 116 |
| `OrderModifiedMessage` | `messages.application` |  | 136 |
| `OrderRejectedMessage` | `messages.application` |  | 99 |
| `OrderRestatedMessage` | `messages.application` |  | 108 |
| `PurgeAcknowledgementMessage` | `messages.application` |  | 43 |
| `PurgeNotificationMessage` | `messages.application` |  | 46 |
| `PurgeRejectedMessage` | `messages.application` |  | 91 |
| `QuoteCancelledMessage` | `messages.application` |  | 43 |
| `QuoteExecutionMessage` | `messages.application` |  | 84 |
| `QuoteRestatedMessage` | `messages.application` |  | 54 |
| `QuoteUpdateAcknowledgementMessage` | `messages.application` |  | 35+ |
| `QuoteUpdateMessage` | `messages.application` |  | 60+ |
| `QuoteUpdateRejectedMessage` | `messages.application` |  | 27 |
| `QuoteUpdateShortMessage` | `messages.application` |  | 40+ |
| `ResetRiskAcknowledgementMessage` | `messages.application` |  | 27 |
| `ResetRiskMessage` | `messages.application` |  | 39 |
| `TradeCancelCorrectMessage` | `messages.application` |  | 122 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Carried Restatement Message: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Order Message: 'Mass Cancel Inst' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Order Message: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Order Short Message: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Order V 2 Message: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Message: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Multileg Message: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Message: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Short Message: 'Prevent Match' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Orders V 2 Message: 'Mass Cancel Inst' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-c1options-binaryorderentry-boe3-v1-1-23:build
```

