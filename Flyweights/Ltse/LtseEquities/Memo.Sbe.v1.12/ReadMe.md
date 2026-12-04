# Long-Term Stock Exchange Members Orders Sbe v1.12

Generated Java Flyweights parser for Ltse Members Orders Sbe v1.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Ltse Equities](..).

## Usage

Gradle project `:flyweights-ltse-ltseequities-memo-sbe-v1-12` builds package `omi.flyweights.ltse.ltseequities.memo.sbe.v1_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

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
| `MassCancelDoneMessage` | `messages.application` | `'\f'` | 24 |
| `MassCancelRejectMessage` | `messages.application` | `'\u0014'` | 56 |
| `MassCancelRequestMessage` | `messages.application` | `'\u0004'` | 47 |
| `NewOrderSingleMessage` | `messages.application` | `'\u0001'` | 100 |
| `OrderCancelRejectMessage` | `messages.application` | `'\u0012'` | 30 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'\u0002'` | 71 |
| `OrderCancelRequestMessage` | `messages.application` | `'\u0003'` | 52 |
| `PendingMassCancelMessage` | `messages.application` | `'\n'` | 55 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-ltse-ltseequities-memo-sbe-v1-12:build
```

