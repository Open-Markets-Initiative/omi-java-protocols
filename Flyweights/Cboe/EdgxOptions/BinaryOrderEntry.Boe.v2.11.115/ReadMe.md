# Chicago Board Options Exchange Binary Order Entry Boe v2.11.115

Generated Java Flyweights parser for Cboe Binary Order Entry Boe v2.11.115.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edgx Options](..).

## Usage

Gradle project `:flyweights-cboe-edgxoptions-binaryorderentry-boe-v2-11-115` builds package `omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddFloorTradeMessage` | `messages.application` |  | 136 |
| `AddFloorTradeRejectedMessage` | `messages.application` |  | 196 |
| `ComplexQuoteExecutionMessage` | `messages.application` |  | 87 |
| `ComplexQuoteUpdateMessage` | `messages.application` |  | 73+ |
| `ComplexQuoteUpdateShortMessage` | `messages.application` |  | 41+ |
| `DeleteFloorTradeAcknowledgementMessage` | `messages.application` |  | 44 |
| `DeleteFloorTradeMessage` | `messages.application` |  | 66 |
| `DeleteFloorTradeRejectedMessage` | `messages.application` |  | 126 |
| `FloorTradeConfirmationMessage` | `messages.application` |  | 73 |
| `FloorTradeConfirmationRejectedMessage` | `messages.application` |  | 133 |
| `FloorTradeNotificationMessage` | `messages.application` |  | 74 |
| `LoginRequestMessage` | `messages.application` |  | 19+ |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 34 |
| `QuoteCancelledMessage` | `messages.application` |  | 41 |
| `QuoteExecutionMessage` | `messages.application` |  | 78 |
| `QuoteRestatedMessage` | `messages.application` |  | 52 |
| `QuoteUpdateAcknowledgmentMessage` | `messages.application` |  | 43+ |
| `QuoteUpdateMessage` | `messages.application` |  | 73+ |
| `QuoteUpdateRejectedMessage` | `messages.application` |  | 42 |
| `QuoteUpdateShortMessage` | `messages.application` |  | 41+ |
| `ResetRiskAcknowledgmentMessage` | `messages.application` |  | 17 |
| `ResetRiskMessage` | `messages.application` |  | 40 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cancel Order Message: 'Cancel Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Rejected Message: 'Cancel Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Complex Instrument Accepted Message: 'Complex Instrument Accepted Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Complex Instrument Rejected Message: 'Complex Instrument Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Acknowledgment Message: 'Cross Order Acknowledgment Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Cancelled Message: 'Cross Order Cancelled Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Rejected Message: 'Cross Order Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response Message: 'Number Of Param Groups' follows the repeating group 'Units', which Flyweights does not place yet
- Modify Order Message: 'Modify Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Instrument Message: 'New Complex Instrument Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Order Message: 'New Complex Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Message: 'New Order Cross Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Multileg Message: 'New Order Cross Multileg Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Message: 'New Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Acknowledgment Message: 'Order Acknowledgment Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancelled Message: 'Order Cancelled Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Execution Message: 'Order Execution Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modified Message: 'Order Modified Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Rejected Message: 'Order Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'Order Restated Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Notification Message: 'Purge Notification Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Orders Message: 'Purge Orders Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Rejected Message: 'Purge Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Or Correct Message: 'Trade Cancelor Correct Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- User Modify Rejected Message: 'User Modify Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxoptions-binaryorderentry-boe-v2-11-115:build
```

