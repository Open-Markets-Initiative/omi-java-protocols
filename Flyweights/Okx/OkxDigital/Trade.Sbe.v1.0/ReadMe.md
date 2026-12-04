# OKX Trade Sbe v1.0

Generated Java Flyweights parser for Okx Trade Sbe v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [OKX Digital](..).

## Usage

Gradle project `:flyweights-okx-okxdigital-trade-sbe-v1-0` builds package `omi.flyweights.okx.okxdigital.trade.sbe.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AmendOrderMessage` | `messages.application` |  | 67 |
| `AmendOrderResponseMessage` | `messages.application` |  | 64 |
| `CancelOrderMessage` | `messages.application` |  | 32 |
| `CancelOrderResponseMessage` | `messages.application` |  | 52 |
| `PlaceOrderMessage` | `messages.application` |  | 62 |
| `PlaceOrderResponseMessage` | `messages.application` |  | 72 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Amend Orders Message: 'Amend Orders Message Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Amend Orders Response Message: 'Amend Orders Response Message Data Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Orders Message: 'Cancel Orders Message Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Cancel Orders Response Message: 'Cancel Orders Response Message Data Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Place Orders Message: 'Place Orders Message Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Place Orders Response Message: 'Place Orders Response Message Data Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-okx-okxdigital-trade-sbe-v1-0:build
```

