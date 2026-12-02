# National Stock Exchange of India Ltd Drop Copy NnfDirect v1.5

Generated Java Flyweights parser for Nse Drop Copy NnfDirect v1.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Commodity Derivatives](..).

## Usage

Gradle project `:flyweights-nse-nsecom-dropcopy-nnfdirect-v1-5` builds package `omi.flyweights.nse.nsecom.dropcopy.nnfdirect.v1_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `SignOnOutMessage` | `messages.application` |  | 238 |
| `SignonInMessage` | `messages.application` |  | 238 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Dc Download Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Giveup App Confirm Tm Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Giveup Rej Confirm Tm Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancel Confirm Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancel Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modify Confirm Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modify Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsecom-dropcopy-nnfdirect-v1-5:build
```

