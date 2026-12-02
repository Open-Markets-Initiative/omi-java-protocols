# Chicago Board Options Exchange Europe Derivatives Binary Order Entry Boe v2.32

Generated Java Flyweights parser for Cboe Europe Derivatives Binary Order Entry Boe v2.32.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Europe Derivatives](..).

## Usage

Gradle project `:flyweights-cboe-cedxderivatives-binaryorderentry-boe-v2-32` builds package `omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 33 |
| `QuoteCancelledMessage` | `messages.application` |  | 41 |
| `QuoteExecutionMessage` | `messages.application` |  | 75 |
| `QuoteRestatedMessage` | `messages.application` |  | 52 |
| `QuoteUpdateAcknowledgmentMessage` | `messages.application` |  | 43+ |
| `QuoteUpdateMessage` | `messages.application` |  | 65+ |
| `QuoteUpdateRejectedMessage` | `messages.application` |  | 42 |
| `ResetRiskAcknowledgmentMessage` | `messages.application` |  | 17 |
| `ResetRiskMessage` | `messages.application` |  | 40 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cancel Order V 2 Message: 'Cancel Order V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Rejected V 2 Message: 'Cancel Rejected V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Complex Instrument Accepted Message: 'Complex Instrument Accepted Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Complex Instrument Rejected Message: 'Complex Instrument Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Acknowledgment Message: 'Cross Order Acknowledgment Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Cancelled Message: 'Cross Order Cancelled Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cross Order Rejected Message: 'Cross Order Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Request V 2 Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response V 2 Message: 'Number Of Param Groups' follows the repeating group 'Units', which Flyweights does not place yet
- Modify Order V 2 Message: 'Modify Order V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Instrument Message: 'New Complex Instrument Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Complex Order Message: 'New Complex Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Message: 'New Order Cross Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Multileg Message: 'New Order Cross Multileg Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order V 2 Message: 'New Order V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Acknowledgment V 2 Message: 'Order Acknowledgment V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancelled V 2 Message: 'Order Cancelled V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Execution V 2 Message: 'Order Execution V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modified V 2 Message: 'Order Modified V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Rejected V 2 Message: 'Order Rejected V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'Order Restated V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Orders Message: 'Purge Orders Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Rejected Message: 'Purge Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Or Correct V 2 Message: 'Trade Cancelor Correct V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Confirm V 2 Message: 'Trade Capture Confirm V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Report Acknowledgment V 2 Message: 'Trade Capture Report Acknowledgment V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Report Decline V 2 Message: 'Trade Capture Report Decline V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Report Reject V 2 Message: 'Trade Capture Report Reject V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Report V 2 Message: 'Trade Capture Report V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- User Modify Rejected V 2 Message: 'User Modify Rejected V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cedxderivatives-binaryorderentry-boe-v2-32:build
```

