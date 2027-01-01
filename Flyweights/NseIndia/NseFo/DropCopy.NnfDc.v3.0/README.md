# National Stock Exchange of India Ltd Drop Copy NnfDc v3.0

Generated Java Flyweights parser for NseIndia Drop Copy NnfDc v3.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:flyweights-nseindia-nsefo-dropcopy-nnfdc-v3-0` builds package `omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BatchOrderCancelMessage` | `messages.application` |  | 116 |
| `BatchSpreadCxlOutMessage` | `messages.application` |  | 132 |
| `DcErrorResponseOrderMessage` | `messages.application` |  | 128 |
| `DcErrorResponseTradeMessage` | `messages.application` |  | 128 |
| `DcOntSubscriptionRequestMessage` | `messages.application` |  | 8 |
| `DcSignOffMessage` | `messages.application` |  | 12 |
| `DcSignonInMessage` | `messages.application` |  | 16 |
| `DcSignonOutMessage` | `messages.application` |  | 12 |
| `DcTrdSubscriptionRequestMessage` | `messages.application` |  | 8 |
| `FreezeToControlMessage` | `messages.application` |  | 116 |
| `GiveupAppConfirmMessage` | `messages.application` |  | 132 |
| `GiveupRejConfirmMessage` | `messages.application` |  | 132 |
| `OnStopNotificationMessage` | `messages.application` |  | 116 |
| `OrderCancelConfirmationMessage` | `messages.application` |  | 116 |
| `OrderCancelRejectMessage` | `messages.application` |  | 116 |
| `OrderConfirmationMessage` | `messages.application` |  | 116 |
| `OrderErrorMessage` | `messages.application` |  | 116 |
| `OrderModConfirmationMessage` | `messages.application` |  | 116 |
| `OrderModRejectMessage` | `messages.application` |  | 116 |
| `PriceConfirmationMessage` | `messages.application` |  | 116 |
| `SpOrderConfirmationMessage` | `messages.application` |  | 132 |
| `SpOrderCxlConfirmationMessage` | `messages.application` |  | 132 |
| `SpOrderCxlRejectedMessage` | `messages.application` |  | 132 |
| `SpOrderModConfirmationMessage` | `messages.application` |  | 132 |
| `SpOrderModRejectMessage` | `messages.application` |  | 132 |
| `SpOrderRejectedMessage` | `messages.application` |  | 132 |
| `ThrlOrderConfirmationMessage` | `messages.application` |  | 132 |
| `ThrlOrderCxlConfirmationMessage` | `messages.application` |  | 132 |
| `ThrlOrderErrorMessage` | `messages.application` |  | 132 |
| `TradeCancelConfirmMessage` | `messages.application` |  | 132 |
| `TradeCancelRejectMessage` | `messages.application` |  | 132 |
| `TradeConfirmationMessage` | `messages.application` |  | 132 |
| `TradeModifyConfirmMessage` | `messages.application` |  | 132 |
| `TradeModifyRejectedMessage` | `messages.application` |  | 132 |
| `TwolOrderConfirmationMessage` | `messages.application` |  | 132 |
| `TwolOrderCxlConfirmationMessage` | `messages.application` |  | 132 |
| `TwolOrderErrorMessage` | `messages.application` |  | 132 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Gr Response Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsefo-dropcopy-nnfdc-v3-0:build
```

