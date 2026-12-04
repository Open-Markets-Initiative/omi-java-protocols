# Imperative Execution Intelligent Cross Tcp Snapshot Aspen v1.08

Generated Java Flyweights parser for Imperative Intelligent Cross Tcp Snapshot Aspen v1.08.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Intelligent Cross](..).

## Usage

Gradle project `:flyweights-imperative-intelligentcross-snapshot-aspen-v1-08` builds package `omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfSnapshotMessage` | `messages.session` | `'X'` | 8 |
| `LoginRejectMessage` | `messages.session` | `'J'` | 1 |
| `MarketEventMessage` | `messages.application` | `'A'` | 11 |
| `NewOrderAddMessage` | `messages.application` | `'D'` | 46 |
| `OrderCancelAllMessage` | `messages.application` | `'G'` | 18 |
| `OrderExecutedMessage` | `messages.application` | `'J'` | 39 |
| `OrderPartialCancelMessage` | `messages.application` | `'F'` | 22 |
| `OrderUpdatedMessage` | `messages.application` | `'H'` | 30 |
| `SymbolInformationMessage` | `messages.application` | `'B'` | 27 |
| `SymbolStateMessage` | `messages.application` | `'C'` | 27 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Login Message: 'Market Day Identifier' is a TextInteger field, which Flyweights does not read yet
- Successful Login Message: 'Market Day Identifier' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-imperative-intelligentcross-snapshot-aspen-v1-08:build
```

