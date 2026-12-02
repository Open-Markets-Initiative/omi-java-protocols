# Chicago Board Options Exchange Binary Order Entry Boe v2.4.57

Generated Java Flyweights parser for Cboe Binary Order Entry Boe v2.4.57.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edga Equities](..).

## Usage

Gradle project `:flyweights-cboe-edgaequities-binaryorderentry-boe-v2-4-57` builds package `omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 33 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Cancel Order Message: 'Cancel Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Rejected Message: 'Cancel Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Request Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response Message: 'Number Of Param Groups' follows the repeating group 'Units', which Flyweights does not place yet
- Modify Order Message: 'Modify Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Message: 'New Order Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Acknowledgment Message: 'Order Acknowledgment Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancelled Message: 'Order Cancelled Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Execution Message: 'Order Execution Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modified Message: 'Order Modified Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Rejected Message: 'Order Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'Order Restated Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Order Message: 'Purge Orders Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Rejected Message: 'Purge Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Or Correct Message: 'Trade Cancelor Correct Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- User Modify Rejected Message: 'User Modify Rejected Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgaequities-binaryorderentry-boe-v2-4-57:build
```

