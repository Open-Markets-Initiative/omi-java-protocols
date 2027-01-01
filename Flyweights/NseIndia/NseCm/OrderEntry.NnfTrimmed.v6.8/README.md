# National Stock Exchange of India Ltd Order Entry NnfTrimmed v6.8

Generated Java Flyweights parser for NseIndia Order Entry NnfTrimmed v6.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:flyweights-nseindia-nsecm-orderentry-nnftrimmed-v6-8` builds package `omi.flyweights.nseindia.nsecm.orderentry.nnftrimmed.v6_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `OrderModifyCancelRequestTrimmedMessage` | `messages.application` |  | 178 |
| `OrderModifyCancelResponseTrimmedMessage` | `messages.application` |  | 214 |
| `QuickAcknowledgementMessage` | `messages.application` |  | 20 |
| `TradeConfirmationTrimmedMessage` | `messages.application` |  | 190 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Order Entry Request Trimmed Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsecm-orderentry-nnftrimmed-v6-8:build
```

