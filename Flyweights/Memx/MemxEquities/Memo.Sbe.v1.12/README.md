# The Members Exchange Members Orders Sbe v1.12

Generated Java Flyweights parser for Memx Members Orders Sbe v1.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Memx Equities](..).

## Usage

Gradle project `:flyweights-memx-memxequities-memo-sbe-v1-12` builds package `omi.flyweights.memx.memxequities.memo.sbe.v1_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExecutionReportCanceledMessage` | `messages.application` | `'\u000B'` | 78 |
| `ExecutionReportNewMessage` | `messages.application` | `'\u0006'` | 141 |
| `ExecutionReportPendingCancelMessage` | `messages.application` | `'\t'` | 81 |
| `ExecutionReportPendingNewMessage` | `messages.application` | `'\u0005'` | 133 |
| `ExecutionReportPendingReplaceMessage` | `messages.application` | `'\r'` | 104 |
| `ExecutionReportRejectedMessage` | `messages.application` | `'\u0007'` | 58 |
| `ExecutionReportReplacedMessage` | `messages.application` | `'\u000E'` | 112 |
| `ExecutionReportRestatementMessage` | `messages.application` | `'\u0011'` | 75 |
| `ExecutionReportTradeBreakMessage` | `messages.application` | `'\u0010'` | 70 |
| `ExecutionReportTradeCorrectionMessage` | `messages.application` | `'\u000F'` | 82 |
| `ExecutionReportTradeMessage` | `messages.application` | `'\b'` | 84 |
| `LoginAcceptedMessage` | `messages.session` | `'\u0001'` | 1 |
| `LoginRejectedMessage` | `messages.session` | `'\u0002'` | 1 |
| `LoginRequestMessage` | `messages.session` | `'d'` | 1+ |
| `MassCancelDoneMessage` | `messages.application` | `'\f'` | 24 |
| `MassCancelRejectMessage` | `messages.application` | `'\u0014'` | 56 |
| `MassCancelRequestMessage` | `messages.application` | `'\u0004'` | 47 |
| `NewOrderSingleMessage` | `messages.application` | `'\u0001'` | 100 |
| `OrderCancelRejectMessage` | `messages.application` | `'\u0012'` | 30 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0002'` | 71 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0003'` | 52 |
| `PendingMassCancelMessage` | `messages.application` | `'\n'` | 55 |
| `ReplayAllRequestMessage` | `messages.session` | `'f'` | 8 |
| `ReplayBeginMessage` | `messages.session` | `'\u0005'` | 12 |
| `ReplayCompleteMessage` | `messages.session` | `'\u0007'` | 4 |
| `ReplayRejectedMessage` | `messages.session` | `'\u0006'` | 1 |
| `ReplayRequestMessage` | `messages.session` | `'e'` | 20 |
| `StartOfSessionMessage` | `messages.session` | `'\u0003'` | 8 |
| `StreamBeginMessage` | `messages.session` | `'\b'` | 16 |
| `StreamCompleteMessage` | `messages.session` | `'\n'` | 8 |
| `StreamRejectedMessage` | `messages.session` | `'\t'` | 1 |
| `StreamRequestMessage` | `messages.session` | `'g'` | 16 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Message: its layout is not one the Classes target can lay out either
- Unsequenced Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-memx-memxequities-memo-sbe-v1-12:build
```

