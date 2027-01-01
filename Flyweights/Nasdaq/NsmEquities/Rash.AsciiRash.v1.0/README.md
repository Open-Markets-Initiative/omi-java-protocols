# National Association of Securities Dealers Automated Quotations (Nasdaq) Rash AsciiRash v1.0

Generated Java Flyweights parser for Nasdaq Rash AsciiRash v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-rash-asciirash-v1-0` builds package `omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AcceptedOrderMessage` | `messages.application` | `'A'` | 146 |
| `AcceptedOrderMessageWithCrossFunctionality` | `messages.application` | `'R'` | 148 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 24 |
| `CancelOrderMessage` | `messages.application` | `'X'` | 20 |
| `CanceledOrderMessage` | `messages.application` | `'C'` | 21 |
| `EnterOrderMessage` | `messages.application` | `'O'` | 137 |
| `EnterOrderMessageWithCrossFunctionality` | `messages.application` | `'Q'` | 140 |
| `ExecutedOrderMessage` | `messages.application` | `'E'` | 40 |
| `ExecutedWithReferencePriceMessage` | `messages.application` | `'G'` | 51 |
| `RejectedOrderMessage` | `messages.application` | `'J'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |
| `TradeCorrectionMessage` | `messages.application` | `'F'` | 41 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-rash-asciirash-v1-0:build
```

