# Chicago Board Options Exchange Binary Order Entry Boe v2.4.55

Generated Java Flyweights parser for Cboe Binary Order Entry Boe v2.4.55.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edga Equities](..).

## Usage

Gradle project `:flyweights-cboe-edgaequities-binaryorderentry-boe-v2-4-55` builds package `omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_55`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderMessage` | `messages.application` |  | 21+ |
| `CancelRejectedMessage` | `messages.application` |  | 91+ |
| `LogoutMessage` | `messages.application` |  | 66+ |
| `MassCancelAcknowledgmentMessage` | `messages.application` |  | 33 |
| `ModifyOrderMessage` | `messages.application` |  | 41+ |
| `NewOrderMessage` | `messages.application` |  | 26+ |
| `OrderAcknowledgmentMessage` | `messages.application` |  | 38+ |
| `OrderCancelledMessage` | `messages.application` |  | 31+ |
| `OrderExecutionMessage` | `messages.application` |  | 60+ |
| `OrderModifiedMessage` | `messages.application` |  | 38+ |
| `OrderRejectedMessage` | `messages.application` |  | 91+ |
| `OrderRestatedMessage` | `messages.application` |  | 39+ |
| `PurgeRejectedMessage` | `messages.application` |  | 71+ |
| `TradeCancelOrCorrectMessage` | `messages.application` |  | 84+ |
| `UserModifyRejectedMessage` | `messages.application` |  | 91+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Login Request Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Response Message: an entry of 'Param Group' holds a member Flyweights does not read: 'ParamGroupPayload' is not a field of fixed width and position, which is all Flyweights reads yet
- Purge Orders Message: the repeating group 'Risk Group I Ds' follows the optional 'Purge Orders Bitfield 1', which Flyweights does not place yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgaequities-binaryorderentry-boe-v2-4-55:build
```

