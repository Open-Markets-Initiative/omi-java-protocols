# National Stock Exchange of India Ltd Order Entry NnfTrimmed v9.51

Generated Java Flyweights parser for NseIndia Order Entry NnfTrimmed v9.51.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:flyweights-nseindia-nsefo-orderentry-nnftrimmed-v9-51` builds package `omi.flyweights.nseindia.nsefo.orderentry.nnftrimmed.v9_51`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `QuickAcknowledgementMessage` | `messages.application` |  | 20 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Board Lot In Trimmed Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Confirmation Trimmed Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modify Cancel Trimmed Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Confirmation Trimmed Message: 'Good Till Date' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsefo-orderentry-nnftrimmed-v9-51:build
```

