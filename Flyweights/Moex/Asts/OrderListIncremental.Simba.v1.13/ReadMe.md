# Moscow Exchange SIMBA ASTS Order List Refresh Simba v1.13

Generated Java Flyweights parser for Moex SIMBA ASTS Order List Refresh Simba v1.13.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [ASTS](..).

## Usage

Gradle project `:flyweights-moex-asts-orderlistincremental-simba-v1-13` builds package `omi.flyweights.moex.asts.orderlistincremental.simba.v1_13`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `OrderExecutionMessage` | `messages.application` |  | 74 |
| `OrderUpdateMessage` | `messages.application` |  | 50 |
| `TradeMessage` | `messages.application` |  | 49 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Best Prices Message: 'Best Prices Message No M D Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-moex-asts-orderlistincremental-simba-v1-13:build
```

