# Chicago Board Options Exchange Binary Order Entry Boe v2.10

Generated Java Flyweights parser for Cboe Binary Order Entry Boe v2.10.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe C2 Options](..).

## Usage

Gradle project `:flyweights-cboe-c2options-binaryorderentry-boe-v2-10` builds package `omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddFloorTradeMessage` | `messages.application` |  | 136 |
| `AddFloorTradeRejectedMessage` | `messages.application` |  | 196 |
| `CancelOrderMessage` | `messages.application` |  | 21+ |
| `CancelRejectedMessage` | `messages.application` |  | 91+ |
| `ComplexInstrumentAcceptedMessage` | `messages.application` |  | 43+ |
| `ComplexInstrumentRejectedMessage` | `messages.application` |  | 75+ |
| `CrossOrderAcknowledgmentMessage` | `messages.application` |  | 38+ |
| `CrossOrderCancelledMessage` | `messages.application` |  | 31+ |
| `CrossOrderRejectedMessage` | `messages.application` |  | 91+ |
| `DeleteFloorTradeMessage` | `messages.application` |  | 66 |
| `DeleteFloorTradeRejectedMessage` | `messages.application` |  | 126 |
| `FloorTradeConfirmationMessage` | `messages.application` |  | 73 |
| `FloorTradeConfirmationRejectedMessage` | `messages.application` |  | 133 |
| `FloorTradeNotificationMessage` | `messages.application` |  | 74 |
| `LoginRequestMessage` | `messages.application` |  | 19+ |
| `LoginResponseMessage` | `messages.application` |  | 68+ |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 33 |
| `ModifyOrderMessage` | `messages.application` |  | 41+ |
| `NewComplexInstrumentMessage` | `messages.application` |  | 21+ |
| `NewOrderComplexMessage` | `messages.application` |  | 26+ |
| `NewOrderCrossMessage` | `messages.application` |  | 35+ |
| `NewOrderCrossMultilegMessage` | `messages.application` |  | 35+ |
| `NewOrderMessage` | `messages.application` |  | 26+ |
| `OrderAcknowledgmentMessage` | `messages.application` |  | 38+ |
| `OrderCancelledMessage` | `messages.application` |  | 31+ |
| `OrderExecutionMessage` | `messages.application` |  | 60+ |
| `OrderModifiedMessage` | `messages.application` |  | 38+ |
| `OrderRejectedMessage` | `messages.application` |  | 91+ |
| `OrderRestatedMessage` | `messages.application` |  | 39+ |
| `PurgeOrderMessage` | `messages.application` |  | 2+ |
| `PurgeRejectedMessage` | `messages.application` |  | 71+ |
| `QuoteCancelledMessage` | `messages.application` |  | 40 |
| `QuoteExecutionMessage` | `messages.application` |  | 78 |
| `QuoteRestatedMessage` | `messages.application` |  | 52 |
| `QuoteUpdateAcknowledgmentMessage` | `messages.application` |  | 43+ |
| `QuoteUpdateMessage` | `messages.application` |  | 73+ |
| `QuoteUpdateRejectedMessage` | `messages.application` |  | 42 |
| `ResetRiskAcknowledgmentMessage` | `messages.application` |  | 17 |
| `RiskResetMessage` | `messages.application` |  | 40 |
| `ShortQuoteUpdateMessage` | `messages.application` |  | 41+ |
| `TradeCancelOrCorrectMessage` | `messages.application` |  | 84+ |
| `UserModifyRejectedMessage` | `messages.application` |  | 91+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-c2options-binaryorderentry-boe-v2-10:build
```

