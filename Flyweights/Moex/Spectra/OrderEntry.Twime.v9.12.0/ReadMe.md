# Moscow Exchange TWIME Spectra Order Entry Twime v9.12.0

Generated Java Flyweights parser for Moex TWIME Spectra Order Entry Twime v9.12.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MOEX Derivatives Market](..).

## Usage

Gradle project `:flyweights-moex-spectra-orderentry-twime-v9-12-0` builds package `omi.flyweights.moex.spectra.orderentry.twime.v9_12_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessMessageRejectMessage` | `messages.application` |  | 20 |
| `EmptyBookMessage` | `messages.application` |  | 12 |
| `EstablishMessage` | `messages.application` |  | 32 |
| `EstablishmentAckMessage` | `messages.application` |  | 20 |
| `EstablishmentRejectMessage` | `messages.application` |  | 9 |
| `ExecutionMultilegReportMessage` | `messages.application` |  | 85 |
| `ExecutionSingleReportMessage` | `messages.application` |  | 77 |
| `FloodRejectMessage` | `messages.application` |  | 16 |
| `NewOrderIcebergMessage` | `messages.application` |  | 54 |
| `NewOrderIcebergResponseMessage` | `messages.application` |  | 90 |
| `NewOrderIcebergXMessage` | `messages.application` |  | 55 |
| `NewOrderSingleMessage` | `messages.application` |  | 47 |
| `NewOrderSingleResponseMessage` | `messages.application` |  | 74 |
| `OrderCancelRequestMessage` | `messages.application` |  | 28 |
| `OrderCancelResponseMessage` | `messages.application` |  | 52 |
| `OrderIcebergCancelRequestMessage` | `messages.application` |  | 28 |
| `OrderIcebergReplaceRequestMessage` | `messages.application` |  | 41 |
| `OrderMassCancelByBfLimitRequestMessage` | `messages.application` |  | 15 |
| `OrderMassCancelRequestMessage` | `messages.application` |  | 50 |
| `OrderMassCancelResponseMessage` | `messages.application` |  | 20 |
| `OrderReplaceRequestMessage` | `messages.application` |  | 46 |
| `OrderReplaceResponseMessage` | `messages.application` |  | 69 |
| `RetransmissionMessage` | `messages.application` |  | 20 |
| `RetransmitRequestMessage` | `messages.application` |  | 20 |
| `SequenceMessage` | `messages.application` |  | 8 |
| `SessionRejectMessage` | `messages.application` |  | 13 |
| `SystemEventMessage` | `messages.application` |  | 21 |
| `TerminateMessage` | `messages.application` |  | 1 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-moex-spectra-orderentry-twime-v9-12-0:build
```

