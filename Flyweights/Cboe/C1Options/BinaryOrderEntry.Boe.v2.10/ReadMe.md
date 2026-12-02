# Chicago Board Options Exchange Binary Order Entry Boe v2.10

Generated Java Flyweights parser for Cboe Binary Order Entry Boe v2.10.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe C1 Options](..).

## Usage

Gradle project `:flyweights-cboe-c1options-binaryorderentry-boe-v2-10` builds package `omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddFloorTradeMessage` | `messages.application` |  | 136 |
| `AddFloorTradeRejectedMessage` | `messages.application` |  | 196 |
| `DeleteFloorTradeMessage` | `messages.application` |  | 66 |
| `DeleteFloorTradeRejectedMessage` | `messages.application` |  | 126 |
| `FloorTradeConfirmationMessage` | `messages.application` |  | 73 |
| `FloorTradeConfirmationRejectedMessage` | `messages.application` |  | 133 |
| `FloorTradeNotificationMessage` | `messages.application` |  | 74 |
| `LoginRequestMessage` | `messages.application` |  | 19+ |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 33 |
| `QuoteCancelledMessage` | `messages.application` |  | 40 |
| `QuoteExecutionMessage` | `messages.application` |  | 78 |
| `QuoteRestatedMessage` | `messages.application` |  | 52 |
| `QuoteUpdateAcknowledgmentMessage` | `messages.application` |  | 43+ |
| `QuoteUpdateMessage` | `messages.application` |  | 73+ |
| `QuoteUpdateRejectedMessage` | `messages.application` |  | 42 |
| `ResetRiskAcknowledgmentMessage` | `messages.application` |  | 17 |
| `RiskResetMessage` | `messages.application` |  | 40 |
| `ShortQuoteUpdateMessage` | `messages.application` |  | 41+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cancel Order Message: 'Cancel Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Rejected Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Complex Instrument Accepted Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Complex Instrument Rejected Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Acknowledgment Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Cancelled Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Rejected Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response Message: 'Number Of Param Groups' follows the repeating group 'Unit Sequence', which Flyweights does not place yet
- Modify Order Message: 'Modify Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Instrument Message: 'New Complex Instrument Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Complex Message: 'New Complex Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Message: 'New Order Cross Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Multileg Message: 'New Order Cross Multileg Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Message: 'New Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Acknowledgment Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancelled Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Execution Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modified Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Rejected Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Order Message: 'Purge Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Rejected Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Or Correct Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- User Modify Rejected Message: 'Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-c1options-binaryorderentry-boe-v2-10:build
```

