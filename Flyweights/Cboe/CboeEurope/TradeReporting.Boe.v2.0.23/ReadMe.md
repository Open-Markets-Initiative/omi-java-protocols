# Chicago Board Options Exchange Boe v2.0.23

Generated Java Flyweights parser for Cboe Boe v2.0.23.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Europe](..).

## Usage

Gradle project `:flyweights-cboe-cboeeurope-tradereporting-boe-v2-0-23` builds package `omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LogoutMessage` | `messages.application` |  | 66+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Login Request V 2 Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response V 2 Message: 'Number Of Param Groups' follows the repeating group 'Units', which Flyweights does not place yet
- Quote Cancel V 2 Message: 'Quote Cancel V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Reject V 2 Message: 'Quote Reject V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Status V 2 Message: 'Quote Status V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote V 2 Message: 'Quote V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Confirm V 2 Message: 'Trade Capture Confirm V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Report Acknowledgment V 2 Message: 'Trade Capture Report Acknowledgment V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Report Decline V 2 Message: 'Trade Capture Report Decline V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Report Reject V 2 Message: 'Trade Capture Report Reject V 2 Return Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Capture Report V 2 Message: 'Trade Capture Report V 2 Bitfield 1' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cboeeurope-tradereporting-boe-v2-0-23:build
```

