# National Stock Exchange of India Ltd Order Entry NnfTrimmed v6.6

Generated Java Flyweights parser for Nse Order Entry NnfTrimmed v6.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:flyweights-nse-nsecm-orderentry-nnftrimmed-v6-6` builds package `omi.flyweights.nse.nsecm.orderentry.nnftrimmed.v6_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `QuickAcknowledgementMessage` | `messages.application` |  | 22 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Order Entry Request Trimmed Message: 'Nnf Field' is a Float field, which Flyweights does not read yet
- Order Modify Cancel Request Trimmed Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Modify Cancel Response Trimmed Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Trimmed Message: 'Response Order Number' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsecm-orderentry-nnftrimmed-v6-6:build
```

