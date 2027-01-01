# National Stock Exchange of India Ltd Drop Copy NnfDirect v1.7

Generated Java Flyweights parser for NseIndia Drop Copy NnfDirect v1.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Currency Derivatives](..).

## Usage

Gradle project `:flyweights-nseindia-nsecd-dropcopy-nnfdirect-v1-7` builds package `omi.flyweights.nseindia.nsecd.dropcopy.nnfdirect.v1_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DcDownloadRequestMessage` | `messages.application` |  | 8 |
| `GiveupAppConfirmTmMessage` | `messages.application` |  | 82 |
| `GiveupRejConfirmTmMessage` | `messages.application` |  | 82 |
| `SignOnOutMessage` | `messages.application` |  | 238 |
| `SignonInMessage` | `messages.application` |  | 238 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Trade Cancel Confirm Message: 'Gtd' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Cancel Reject Message: 'Gtd' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Confirmation Message: 'Gtd' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Modify Confirm Message: 'Gtd' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Modify Reject Message: 'Gtd' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsecd-dropcopy-nnfdirect-v1-7:build
```

