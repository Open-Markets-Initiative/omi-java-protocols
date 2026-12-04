# National Stock Exchange of India Ltd Drop Copy NnfDc v3.0

Generated Java Flyweights parser for Nse Drop Copy NnfDc v3.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:flyweights-nse-nsecm-dropcopy-nnfdc-v3-0` builds package `omi.flyweights.nse.nsecm.dropcopy.nnfdc.v3_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DcErrorResponseOrderMessage` | `messages.application` |  | 128 |
| `DcErrorResponseTradeMessage` | `messages.application` |  | 128 |
| `DcOntSubscriptionRequestMessage` | `messages.application` |  | 8 |
| `DcSignonInMessage` | `messages.application` |  | 16 |
| `DcSignonOutMessage` | `messages.application` |  | 12 |
| `DcTrdSubscriptionRequestMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Batch Order Cancel Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Freeze To Control Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Gr Response Message: its layout is not one the Classes target can lay out either
- On Stop Notification Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Cancel Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Error Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Order Mod Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Price Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancel Confirm Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Trade Cancel Reject Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Trade Confirmation Message: 'Order Number' is a Float field, which Flyweights does not read yet
- Trade Modify Confirm Message: 'Order Number' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsecm-dropcopy-nnfdc-v3-0:build
```

