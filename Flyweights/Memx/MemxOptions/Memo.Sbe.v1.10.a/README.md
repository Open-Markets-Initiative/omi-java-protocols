# The Members Exchange Members Orders Sbe v1.10.a

Generated Java Flyweights parser for Memx Members Orders Sbe v1.10.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Memx Options](..).

## Usage

Gradle project `:flyweights-memx-memxoptions-memo-sbe-v1-10-a` builds package `omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExecutionReportBulkQuoteComponentNewMessage` | `messages.application` | `'\r'` | 83 |
| `ExecutionReportBulkQuotePendingNewMessage` | `messages.application` | `'\f'` | 56+ |
| `ExecutionReportCanceledMessage` | `messages.application` | `'\u0011'` | 93 |
| `ExecutionReportNewMessage` | `messages.application` | `'\u000B'` | 100+ |
| `ExecutionReportPendingCancelMessage` | `messages.application` | `'\u0010'` | 75 |
| `ExecutionReportPendingReplaceMessage` | `messages.application` | `'\u0012'` | 96 |
| `ExecutionReportRejectedMessage` | `messages.application` | `'\u000E'` | 57 |
| `ExecutionReportReplacedMessage` | `messages.application` | `'\u0013'` | 105 |
| `ExecutionReportRestatementMessage` | `messages.application` | `'\u0016'` | 85 |
| `ExecutionReportTradeBreakMessage` | `messages.application` | `'\u0015'` | 79 |
| `ExecutionReportTradeCorrectionMessage` | `messages.application` | `'\u0014'` | 91 |
| `ExecutionReportTradeMessage` | `messages.application` | `'\u000F'` | 101+ |
| `LoginAcceptedMessage` | `messages.session` | `'\u0001'` | 1 |
| `LoginRejectedMessage` | `messages.session` | `'\u0002'` | 1 |
| `LoginRequestMessage` | `messages.session` | `'d'` | 1+ |
| `LongOneSidedBulkQuoteMessage` | `messages.application` | `'\u0005'` | 43+ |
| `LongTwoSidedBulkQuoteMessage` | `messages.application` | `'\u0003'` | 43+ |
| `MassCancelBulkClearAllLockoutsRequestMessage` | `messages.application` | `' '` | 28 |
| `MassCancelBulkClearLockoutAcceptedMessage` | `messages.application` | `'$'` | 28 |
| `MassCancelBulkClearLockoutRejectMessage` | `messages.application` | `'#'` | 30 |
| `MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage` | `messages.application` | `'!'` | 38 |
| `MassCancelClearLockoutDoneMessage` | `messages.application` | `'\u001F'` | 50 |
| `MassCancelClearLockoutRejectMessage` | `messages.application` | `'\u001E'` | 44 |
| `MassCancelClearLockoutRequestMessage` | `messages.application` | `'\t'` | 42 |
| `MassCancelDoneMessage` | `messages.application` | `'\u0019'` | 40 |
| `MassCancelRejectMessage` | `messages.application` | `'\u0018'` | 52 |
| `MassCancelRequestMessage` | `messages.application` | `'\b'` | 50 |
| `NewOrderSingleMessage` | `messages.application` | `'\u0001'` | 66+ |
| `OrderCancelRejectMessage` | `messages.application` | `'\u001A'` | 41 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0006'` | 79 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0007'` | 66 |
| `PendingMassCancelMessage` | `messages.application` | `'\u0017'` | 58 |
| `ReplayAllRequestMessage` | `messages.session` | `'f'` | 8 |
| `ReplayBeginMessage` | `messages.session` | `'\u0005'` | 12 |
| `ReplayCompleteMessage` | `messages.session` | `'\u0007'` | 4 |
| `ReplayRejectedMessage` | `messages.session` | `'\u0006'` | 1 |
| `ReplayRequestMessage` | `messages.session` | `'e'` | 20 |
| `ShortOneSidedBulkQuoteMessage` | `messages.application` | `'\u0004'` | 43+ |
| `ShortTwoSidedBulkQuoteMessage` | `messages.application` | `'\u0002'` | 43+ |
| `StartOfSessionMessage` | `messages.session` | `'\u0003'` | 8 |
| `StreamBeginMessage` | `messages.session` | `'\b'` | 16 |
| `StreamCompleteMessage` | `messages.session` | `'\n'` | 8 |
| `StreamRejectedMessage` | `messages.session` | `'\t'` | 1 |
| `StreamRequestMessage` | `messages.session` | `'g'` | 16 |
| `UserNotificationMessage` | `messages.application` | `'\u001D'` | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Allocation Instruction Ack Message: its layout is not one the Classes target can lay out either
- Allocation Instruction Alert Message: its layout is not one the Classes target can lay out either
- Allocation Instruction Message: its layout is not one the Classes target can lay out either
- Sequenced Message: its layout is not one the Classes target can lay out either
- Unsequenced Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-memx-memxoptions-memo-sbe-v1-10-a:build
```

