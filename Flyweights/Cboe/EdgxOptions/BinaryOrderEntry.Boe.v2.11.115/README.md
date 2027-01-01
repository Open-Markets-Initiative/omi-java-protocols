# Chicago Board Options Exchange Binary Order Entry Boe v2.11.115

Generated Java Flyweights parser for Cboe Binary Order Entry Boe v2.11.115.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edgx Options](..).

## Usage

Gradle project `:flyweights-cboe-edgxoptions-binaryorderentry-boe-v2-11-115` builds package `omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddFloorTradeMessage` | `messages.application` |  | 136 |
| `AddFloorTradeRejectedMessage` | `messages.application` |  | 196 |
| `CancelOrderMessage` | `messages.application` |  | 21+ |
| `CancelRejectedMessage` | `messages.application` |  | 91+ |
| `ComplexInstrumentRejectedMessage` | `messages.application` |  | 95+ |
| `ComplexQuoteExecutionMessage` | `messages.application` |  | 87 |
| `ComplexQuoteUpdateMessage` | `messages.application` |  | 73+ |
| `ComplexQuoteUpdateShortMessage` | `messages.application` |  | 41+ |
| `CrossOrderRejectedMessage` | `messages.application` |  | 91+ |
| `DeleteFloorTradeAcknowledgementMessage` | `messages.application` |  | 44 |
| `DeleteFloorTradeMessage` | `messages.application` |  | 66 |
| `DeleteFloorTradeRejectedMessage` | `messages.application` |  | 126 |
| `FloorTradeConfirmationMessage` | `messages.application` |  | 73 |
| `FloorTradeConfirmationRejectedMessage` | `messages.application` |  | 133 |
| `FloorTradeNotificationMessage` | `messages.application` |  | 74 |
| `LoginRequestMessage` | `messages.application` |  | 19+ |
| `LoginResponseMessage` | `messages.application` |  | 68+ |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 34 |
| `ModifyOrderMessage` | `messages.application` |  | 41+ |
| `NewOrderMessage` | `messages.application` |  | 26+ |
| `OrderAcknowledgmentMessage` | `messages.application` |  | 39+ |
| `OrderCancelledMessage` | `messages.application` |  | 31+ |
| `OrderExecutionMessage` | `messages.application` |  | 60+ |
| `OrderModifiedMessage` | `messages.application` |  | 38+ |
| `OrderRejectedMessage` | `messages.application` |  | 91+ |
| `OrderRestatedMessage` | `messages.application` |  | 39+ |
| `PurgeNotificationMessage` | `messages.application` |  | 47+ |
| `PurgeRejectedMessage` | `messages.application` |  | 71+ |
| `QuoteCancelledMessage` | `messages.application` |  | 41 |
| `QuoteExecutionMessage` | `messages.application` |  | 78 |
| `QuoteRestatedMessage` | `messages.application` |  | 52 |
| `QuoteUpdateAcknowledgmentMessage` | `messages.application` |  | 43+ |
| `QuoteUpdateMessage` | `messages.application` |  | 73+ |
| `QuoteUpdateRejectedMessage` | `messages.application` |  | 42 |
| `QuoteUpdateShortMessage` | `messages.application` |  | 41+ |
| `ResetRiskAcknowledgmentMessage` | `messages.application` |  | 17 |
| `ResetRiskMessage` | `messages.application` |  | 40 |
| `TradeCancelOrCorrectMessage` | `messages.application` |  | 85+ |
| `UserModifyRejectedMessage` | `messages.application` |  | 91+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Complex Instrument Accepted Message: the repeating group 'Complex Leg' follows the optional 'Complex Instrument Accepted Return Bitfield 1', which Flyweights does not place yet
- Cross Order Acknowledgment Message: the repeating group 'Cross Order Acknowledgment Order Allocations' follows the optional 'Cross Order Acknowledgment Return Bitfield 1', which Flyweights does not place yet
- Cross Order Cancelled Message: the repeating group 'Cross Order Cancelled Order Allocations' follows the optional 'Cross Order Cancelled Return Bitfield 1', which Flyweights does not place yet
- New Complex Instrument Message: the repeating group 'Complex Leg' follows the optional 'New Complex Instrument Bitfield 1', which Flyweights does not place yet
- New Complex Order Message: the repeating group 'Complex Leg Order Info' follows the optional 'New Complex Order Bitfield 1', which Flyweights does not place yet
- New Order Cross Message: the repeating group 'Order Allocations' follows the optional 'New Order Cross Bitfield 1', which Flyweights does not place yet
- New Order Cross Multileg Message: the repeating group 'New Order Cross Multileg Order Allocations' follows the optional 'New Order Cross Multileg Bitfield 1', which Flyweights does not place yet
- Purge Orders Message: the repeating group 'Custom Group I Ds' follows the optional 'Purge Orders Bitfield 1', which Flyweights does not place yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxoptions-binaryorderentry-boe-v2-11-115:build
```

