# Currenex Order Service Cbp v26

Generated Java Flyweights parser for Currenex Order Service Cbp v26.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Currenex Forex](..).

## Usage

Gradle project `:flyweights-currenex-currenexforex-orderservice-cbp-v26` builds package `omi.flyweights.currenex.currenexforex.orderservice.cbp.v26`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `GapFill` | `messages.application` | `'4'` | 5 |
| `Heartbeat` | `messages.application` | `'C'` | 4 |
| `InstrumentInfo` | `messages.application` | `'D'` | 35 |
| `InstrumentInfoRequest` | `messages.application` | `'E'` | 4 |
| `Logon` | `messages.application` | `'A'` | 44 |
| `Logout` | `messages.application` | `'B'` | 27 |
| `NewOrderAck` | `messages.application` | `'M'` | 15 |
| `NewOrderRequest` | `messages.application` | `'L'` | 37 |
| `OrderCancelReject` | `messages.application` | `'O'` | 10 |
| `OrderCancelRequest` | `messages.application` | `'N'` | 10 |
| `OrderCanceledOrExpired` | `messages.application` | `'R'` | 15 |
| `OrderReplaceOrCancelAck` | `messages.application` | `'Q'` | 11 |
| `OrderReplaceOrCancelRequest` | `messages.application` | `'P'` | 22 |
| `PendingFill` | `messages.application` | `'U'` | 33 |
| `PendingFillCancel` | `messages.application` | `'V'` | 16 |
| `ResendRequest` | `messages.application` | `'2'` | 4 |
| `Trade` | `messages.application` | `'T'` | 85 |
| `TradePending` | `messages.application` | `'t'` | 34 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-currenex-currenexforex-orderservice-cbp-v26:build
```

