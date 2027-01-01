# National Stock Exchange of India Ltd Drop Copy NnfDc v3.0

Generated Java Flyweights parser for NseIndia Drop Copy NnfDc v3.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Capital Market](..).

## Usage

Gradle project `:flyweights-nseindia-nsecm-dropcopy-nnfdc-v3-0` builds package `omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BatchOrderCancelMessage` | `messages.application` |  | 112 |
| `DcErrorResponseOrderMessage` | `messages.application` |  | 128 |
| `DcErrorResponseTradeMessage` | `messages.application` |  | 128 |
| `DcOntSubscriptionRequestMessage` | `messages.application` |  | 8 |
| `DcSignonInMessage` | `messages.application` |  | 16 |
| `DcSignonOutMessage` | `messages.application` |  | 12 |
| `DcTrdSubscriptionRequestMessage` | `messages.application` |  | 8 |
| `FreezeToControlMessage` | `messages.application` |  | 112 |
| `OnStopNotificationMessage` | `messages.application` |  | 112 |
| `OrderCancelConfirmationMessage` | `messages.application` |  | 112 |
| `OrderCancelRejectMessage` | `messages.application` |  | 112 |
| `OrderConfirmationMessage` | `messages.application` |  | 112 |
| `OrderErrorMessage` | `messages.application` |  | 112 |
| `OrderModConfirmationMessage` | `messages.application` |  | 112 |
| `OrderModRejectMessage` | `messages.application` |  | 112 |
| `PriceConfirmationMessage` | `messages.application` |  | 112 |
| `TradeCancelConfirmMessage` | `messages.application` |  | 116 |
| `TradeCancelRejectMessage` | `messages.application` |  | 116 |
| `TradeConfirmationMessage` | `messages.application` |  | 116 |
| `TradeModifyConfirmMessage` | `messages.application` |  | 116 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Gr Response Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsecm-dropcopy-nnfdc-v3-0:build
```

