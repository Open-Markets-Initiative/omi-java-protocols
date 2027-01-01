# CIX Trading Inc. CIX Tcp Snapshot TcpOut v1.1

Generated Java Flyweights parser for CixAts CIX Tcp Snapshot TcpOut v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [CIX Aspen](..).

## Usage

Gradle project `:flyweights-cixats-cixaspen-snapshot-tcpout-v1-1` builds package `omi.flyweights.cixats.cixaspen.snapshot.tcpout.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfSnapshotMessage` | `messages.application` | `'X'` | 8 |
| `MarketEventMessage` | `messages.application` | `'A'` | 11 |
| `NewOrderAddMessage` | `messages.application` | `'D'` | 50 |
| `OrderCancelAllMessage` | `messages.application` | `'G'` | 16 |
| `OrderExecutedMessage` | `messages.application` | `'J'` | 47 |
| `OrderPartialCancelMessage` | `messages.application` | `'F'` | 24 |
| `SymbolInformationMessage` | `messages.application` | `'B'` | 26 |
| `SymbolStateMessage` | `messages.application` | `'C'` | 27 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cixats-cixaspen-snapshot-tcpout-v1-1:build
```

