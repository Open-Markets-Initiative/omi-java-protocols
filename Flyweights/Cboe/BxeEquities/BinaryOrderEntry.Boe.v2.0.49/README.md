# Chicago Board Options Exchange Boe v2.0.49

Generated Java Flyweights parser for Cboe Boe v2.0.49.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe BXE](..).

## Usage

Gradle project `:flyweights-cboe-bxeequities-binaryorderentry-boe-v2-0-49` builds package `omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_49`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderV2Message` | `messages.application` |  | 21+ |
| `CancelRejectedV2Message` | `messages.application` |  | 91+ |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentV2Message` | `messages.application` |  | 33 |
| `ModifyOrderV2Message` | `messages.application` |  | 41+ |
| `OrderAcknowledgmentV2Message` | `messages.application` |  | 38+ |
| `OrderCancelledV2Message` | `messages.application` |  | 31+ |
| `OrderModifiedV2Message` | `messages.application` |  | 38+ |
| `OrderRejectedV2Message` | `messages.application` |  | 91+ |
| `OrderRestatedV2Message` | `messages.application` |  | 39+ |
| `PurgeRejectedV2Message` | `messages.application` |  | 70 |
| `TradeCancelOrCorrectV2Message` | `messages.application` |  | 84+ |
| `UserModifyRejectedV2Message` | `messages.application` |  | 91+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Login Request V 2 Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response V 2 Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order V 2 Message: 'Routing Inst' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Order Execution V 2 Message: 'Routing Inst' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Purge Orders V 2 Message: the repeating group 'Custom Group I Ds' follows the optional 'Purge Orders V 2 Bitfield 1', which Flyweights does not place yet
- Trade Capture Confirm V 2 Message: the repeating group 'Trade Capture Confirm V 2 Trd Cap Ack Side Grp' follows the optional 'Trade Capture Confirm V 2 Return Bitfield 1', which Flyweights does not place yet
- Trade Capture Report Acknowledgment V 2 Message: the repeating group 'Trd Cap Ack Side Grp' follows the optional 'Trade Capture Report Acknowledgment V 2 Return Bitfield 1', which Flyweights does not place yet
- Trade Capture Report Decline V 2 Message: the repeating group 'Trade Capture Report Decline V 2 Trd Cap Ack Side Grp' follows the optional 'Trade Capture Report Decline V 2 Return Bitfield 1', which Flyweights does not place yet
- Trade Capture Report Reject V 2 Message: the repeating group 'Trade Capture Report Reject V 2 Trd Cap Ack Side Grp' follows the optional 'Trade Capture Report Reject V 2 Return Bitfield 1', which Flyweights does not place yet
- Trade Capture Report V 2 Message: the repeating group 'Trd Cap Rpt Side Grp' follows the optional 'Trade Capture Report V 2 Bitfield 1', which Flyweights does not place yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-bxeequities-binaryorderentry-boe-v2-0-49:build
```

