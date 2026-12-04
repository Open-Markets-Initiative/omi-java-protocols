# Blue Ocean Technologies Members Orders Sbe v1.13

Generated Java Flyweights parser for BlueOceanAts Members Orders Sbe v1.13.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Blue Equities](..).

## Usage

Gradle project `:flyweights-blueoceanats-blueequities-memo-sbe-v1-13` builds package `omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `MassCancelDoneMessage` | `messages.application` | `'\f'` | 24 |
| `MassCancelRejectMessage` | `messages.application` | `'\u0014'` | 56 |
| `MassCancelRequestMessage` | `messages.application` | `'\u0004'` | 47 |
| `OrderCancelRejectMessage` | `messages.application` | `'\u0012'` | 30 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0002'` | 71 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0003'` | 52 |
| `PendingMassCancelMessage` | `messages.application` | `'\n'` | 55 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Execution Report Canceled Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report New Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Pending Cancel Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Pending New Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Pending Replace Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Rejected Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Replaced Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Restatement Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Break Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Correction Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-blueoceanats-blueequities-memo-sbe-v1-13:build
```

