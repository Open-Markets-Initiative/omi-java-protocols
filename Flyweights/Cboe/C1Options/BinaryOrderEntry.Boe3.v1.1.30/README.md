# Chicago Board Options Exchange Binary Order Entry Boe3 v1.1.30

Generated Java Flyweights parser for Cboe Binary Order Entry Boe3 v1.1.30.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe C1 Options](..).

## Usage

Gradle project `:flyweights-cboe-c1options-binaryorderentry-boe3-v1-1-30` builds package `omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddFloorTradeMessage` | `messages.application` |  | 123 |
| `AddFloorTradeRejectedMessage` | `messages.application` |  | 91 |
| `CancelOrderMessage` | `messages.application` |  | 30 |
| `CancelRejectedMessage` | `messages.application` |  | 99 |
| `CarriedRestatementMessage` | `messages.application` |  | 240 |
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
| `MassCancelOrderMessage` | `messages.application` |  | 52 |
| `MassCancelRejectedMessage` | `messages.application` |  | 91 |
| `ModifyOrderMessage` | `messages.application` |  | 117 |
| `ModifyRejectedMessage` | `messages.application` |  | 119 |
| `NewComplexInstrumentAcceptedMessage` | `messages.application` |  | 43+ |
| `NewComplexInstrumentMessage` | `messages.application` |  | 27+ |
| `NewComplexInstrumentRejectedMessage` | `messages.application` |  | 95 |
| `NewOrderCrossMessage` | `messages.application` |  | 116+ |
| `NewOrderMessage` | `messages.application` |  | 193 |
| `NewOrderShortMessage` | `messages.application` |  | 117 |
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
| `TradeCancelCorrectMessage` | `messages.application` |  | 122 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- New Complex Order Message: 'Leg Position Effect' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- New Complex Order Short Message: 'Leg Position Effect' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- New Complex Order V 2 Message: 'Leg Position Effect' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- New Order Cross Multileg Message: 'Leg Position Effect' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Purge Orders V 2 Message: 'Custom Group Id' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Reset Risk Message: 'Lockout Reset' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-c1options-binaryorderentry-boe3-v1-1-30:build
```

