# National Stock Exchange of India Ltd Drop Copy NnfDirect v1.6

Generated Java Flyweights parser for Nse Drop Copy NnfDirect v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:flyweights-nse-nseix-dropcopy-nnfdirect-v1-6` builds package `omi.flyweights.nse.nseix.dropcopy.nnfdirect.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `SignOnOutMessage` | `messages.application` |  | 174 |
| `SignonInMessage` | `messages.application` |  | 174 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Batch Order Cancel Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Batch Spread Order Cancel Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Board Lot Out Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Dc Download Request Message: 'Sequence Number' is a Float field, which Flyweights does not read yet
- Dc Ord Trd Request Message: 'Order Trade Sequence Number' is a Float field, which Flyweights does not read yet
- Dc Order Request Message: 'Order Sequence Number' is a Float field, which Flyweights does not read yet
- Freeze To Control Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Giveup App Confirm Tm Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Giveup Rej Confirm Tm Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Net Order Error Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Nlt Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Nlt Cxl Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Nlt Cxl Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Nlt Mod Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Nlt Mod Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Nlt Trade Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Nlt Trd Cxl Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Nlt Trd Cxl Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Nlt Trd Mod Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Nlt Trd Mod Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Out Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Error Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod Out Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Sp Net Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Sp Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Spread Cxl Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Spread Cxl Reject Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Spread Mod Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Spread Mod Reject Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Spread Order Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Thrl Net Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Thrl Order Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Thrl Order Cxl Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Thrl Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Trade Cancel Confirm Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancel Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modify Confirm Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Trade Modify Reject Message: 'Response Order Number' is a Float field, which Flyweights does not read yet
- Twol Net Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Twol Order Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Twol Order Cxl Confirmation Message: 'Order Number 1' is a Float field, which Flyweights does not read yet
- Twol Order Error Message: 'Order Number 1' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nseix-dropcopy-nnfdirect-v1-6:build
```

