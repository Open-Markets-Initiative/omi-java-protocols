# Chicago Board Options Exchange Boe v2.0.57

Generated Java Flyweights parser for Cboe Boe v2.0.57.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe CXE](..).

## Usage

Gradle project `:flyweights-cboe-cxeequities-binaryorderentry-boe-v2-0-57` builds package `omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_57`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentV2Message` | `messages.application` |  | 33 |
| `PurgeRejectedV2Message` | `messages.application` |  | 70 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cancel Order V 2 Message: 'Cancel Order V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Rejected V 2 Message: 'Cancel Rejected V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Request V 2 Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response V 2 Message: 'Number Of Param Groups' follows the repeating group 'Units', which Flyweights does not place yet
- Modify Order V 2 Message: 'Modify Order V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order V 2 Message: 'New Order V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Acknowledgment V 2 Message: 'Order Acknowledgment V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancelled V 2 Message: 'Order Cancelled V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Execution V 2 Message: 'Order Execution V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modified V 2 Message: 'Order Modified V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Rejected V 2 Message: 'Order Rejected V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated V 2 Message: 'Order Restated V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Orders V 2 Message: 'Purge Orders V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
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
gradle :flyweights-cboe-cxeequities-binaryorderentry-boe-v2-0-57:build
```

