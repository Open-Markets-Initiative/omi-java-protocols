# Blue Ocean Technologies Members Orders Sbe v1.14

Generated Java Flyweights parser for BlueOceanAts Members Orders Sbe v1.14.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Blue Equities](..).

## Usage

Gradle project `:flyweights-blueoceanats-blueequities-memo-sbe-v1-14` builds package `omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExecutionReportCanceledMessage` | `messages.application` | `'\u000B'` | 80+ |
| `ExecutionReportNewMessage` | `messages.application` | `'\u0006'` | 139+ |
| `ExecutionReportPendingCancelMessage` | `messages.application` | `'\t'` | 83+ |
| `ExecutionReportPendingNewMessage` | `messages.application` | `'\u0005'` | 131+ |
| `ExecutionReportPendingReplaceMessage` | `messages.application` | `'\r'` | 106+ |
| `ExecutionReportRejectedMessage` | `messages.application` | `'\u0007'` | 60+ |
| `ExecutionReportReplacedMessage` | `messages.application` | `'\u000E'` | 114+ |
| `ExecutionReportRestatementMessage` | `messages.application` | `'\u0011'` | 77+ |
| `ExecutionReportTradeBreakMessage` | `messages.application` | `'\u0010'` | 72+ |
| `ExecutionReportTradeCorrectionMessage` | `messages.application` | `'\u000F'` | 84+ |
| `ExecutionReportTradeMessage` | `messages.application` | `'\b'` | 89+ |
| `MassCancelDoneMessage` | `messages.application` | `'\f'` | 24 |
| `MassCancelRejectMessage` | `messages.application` | `'\u0014'` | 56 |
| `MassCancelRequestMessage` | `messages.application` | `'\u0004'` | 47 |
| `NewOrderSingleMessage` | `messages.application` | `'\u0001'` | 98+ |
| `OrderCancelRejectMessage` | `messages.application` | `'\u0012'` | 30 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0002'` | 71 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0003'` | 52 |
| `PendingMassCancelMessage` | `messages.application` | `'\n'` | 55 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-blueoceanats-blueequities-memo-sbe-v1-14:build
```

