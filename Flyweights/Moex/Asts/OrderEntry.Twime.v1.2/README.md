# Moscow Exchange ASTS Order Entry Twime v1.2

Generated Java Flyweights parser for Moex ASTS Order Entry Twime v1.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [ASTS](..).

## Usage

Gradle project `:flyweights-moex-asts-orderentry-twime-v1-2` builds package `omi.flyweights.moex.asts.orderentry.twime.v1_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` |  | 38 |
| `ChangePasswordAckMessage` | `messages.application` |  | 32 |
| `ChangePasswordMessage` | `messages.application` |  | 24 |
| `ChangePasswordRejectMessage` | `messages.application` |  | 26 |
| `EstablishMessage` | `messages.application` |  | 30 |
| `EstablishmentAckMessage` | `messages.application` |  | 34 |
| `EstablishmentRejectMessage` | `messages.application` |  | 26 |
| `ExecutionReportMessage` | `messages.application` |  | 241 |
| `NewOrderSingleMessage` | `messages.application` |  | 136 |
| `OrderCancelRequestMessage` | `messages.application` |  | 32 |
| `OrderMassCancelReportMessage` | `messages.application` |  | 44 |
| `OrderMassCancelRequestMessage` | `messages.application` |  | 69 |
| `OrderReplaceRequestMessage` | `messages.application` |  | 122 |
| `RetransmissionMessage` | `messages.application` |  | 28 |
| `RetransmitRequestMessage` | `messages.application` |  | 20 |
| `SequenceMessage` | `messages.application` |  | 16 |
| `SessionRejectMessage` | `messages.application` |  | 21 |
| `TerminateMessage` | `messages.application` |  | 9 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-moex-asts-orderentry-twime-v1-2:build
```

