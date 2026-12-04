# National Stock Exchange of India Ltd Order Entry NnfTrimmed v9.51

Generated Java Flyweights parser for Nse Order Entry NnfTrimmed v9.51.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:flyweights-nse-nsefo-orderentry-nnftrimmed-v9-51` builds package `omi.flyweights.nse.nsefo.orderentry.nnftrimmed.v9_51`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `QuickAcknowledgementMessage` | `messages.application` |  | 20 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Board Lot In Trimmed Message: 'Nnf Field' is a Float field, which Flyweights does not read yet
- Order Confirmation Trimmed Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modify Cancel Trimmed Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Trimmed Message: 'Timestamp 1 Double' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsefo-orderentry-nnftrimmed-v9-51:build
```

