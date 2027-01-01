# National Association of Securities Dealers Automated Quotations (Nasdaq) Drop AsciiDrop v2.0

Generated Java Flyweights parser for Nasdaq Drop AsciiDrop v2.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-drop-asciidrop-v2-0` builds package `omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExistingOrderCanceledMessage` | `messages.application` | `'X'` | 80 |
| `ExistingOrderCancelledAiqMessage` | `messages.application` | `'Y'` | 80 |
| `ExistingOrderExecutedMessage` | `messages.application` | `'E'` | 80 |
| `NewOrderAcceptedMessage` | `messages.application` | `'A'` | 80 |
| `PreviousExecutionBrokenMessage` | `messages.application` | `'B'` | 80 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-drop-asciidrop-v2-0:build
```

