# The Members Exchange Members Orders Sbe v1.10.a

Generated Java Flyweights parser for Memx Members Orders Sbe v1.10.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Memx Options](..).

## Usage

Gradle project `:flyweights-memx-memxoptions-memo-sbe-v1-10-a` builds package `omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExecutionReportBulkQuoteComponentNewMessage` | `messages.application` | `'\r'` | 83 |
| `ExecutionReportCanceledMessage` | `messages.application` | `'\u0011'` | 93 |
| `ExecutionReportPendingCancelMessage` | `messages.application` | `'\u0010'` | 75 |
| `ExecutionReportPendingReplaceMessage` | `messages.application` | `'\u0012'` | 96 |
| `ExecutionReportRejectedMessage` | `messages.application` | `'\u000E'` | 57 |
| `ExecutionReportReplacedMessage` | `messages.application` | `'\u0013'` | 105 |
| `ExecutionReportRestatementMessage` | `messages.application` | `'\u0016'` | 85 |
| `ExecutionReportTradeBreakMessage` | `messages.application` | `'\u0015'` | 79 |
| `ExecutionReportTradeCorrectionMessage` | `messages.application` | `'\u0014'` | 91 |
| `LoginAcceptedMessage` | `messages.session` | `'\u0001'` | 1 |
| `LoginRejectedMessage` | `messages.session` | `'\u0002'` | 1 |
| `LoginRequestMessage` | `messages.session` | `'d'` | 2 |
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
| `OrderCancelRejectMessage` | `messages.application` | `'\u001A'` | 41 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0006'` | 79 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0007'` | 66 |
| `PendingMassCancelMessage` | `messages.application` | `'\u0017'` | 58 |
| `ReplayAllRequestMessage` | `messages.session` | `'f'` | 8 |
| `ReplayBeginMessage` | `messages.session` | `'\u0005'` | 12 |
| `ReplayCompleteMessage` | `messages.session` | `'\u0007'` | 8 |
| `ReplayRejectedMessage` | `messages.session` | `'\u0006'` | 1 |
| `ReplayRequestMessage` | `messages.session` | `'e'` | 20 |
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
- Execution Report Bulk Quote Pending New Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report New Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Long One Sided Bulk Quote Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Long Two Sided Bulk Quote Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Single Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Sequenced Message: its layout is not one the Classes target can lay out either
- Short One Sided Bulk Quote Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Short Two Sided Bulk Quote Message: 'Parties Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-memx-memxoptions-memo-sbe-v1-10-a:build
```

