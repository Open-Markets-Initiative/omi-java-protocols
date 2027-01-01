# National Stock Exchange of India Ltd Drop Copy NnfDirect v1.6

Generated Java Flyweights parser for NseIndia Drop Copy NnfDirect v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:flyweights-nseindia-nseix-dropcopy-nnfdirect-v1-6` builds package `omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BatchOrderCancelMessage` | `messages.application` |  | 276 |
| `BoardLotOutMessage` | `messages.application` |  | 276 |
| `DcDownloadRequestMessage` | `messages.application` |  | 8 |
| `DcOrdTrdRequestMessage` | `messages.application` |  | 8 |
| `DcOrderRequestMessage` | `messages.application` |  | 8 |
| `FreezeToControlMessage` | `messages.application` |  | 276 |
| `GiveupAppConfirmTmMessage` | `messages.application` |  | 82 |
| `GiveupRejConfirmTmMessage` | `messages.application` |  | 82 |
| `NetOrderErrorMessage` | `messages.application` |  | 276 |
| `NltConfirmationMessage` | `messages.application` |  | 276 |
| `NltCxlConfirmationMessage` | `messages.application` |  | 276 |
| `NltCxlRejectMessage` | `messages.application` |  | 276 |
| `NltModConfirmationMessage` | `messages.application` |  | 276 |
| `NltModRejectMessage` | `messages.application` |  | 276 |
| `NltTradeConfirmationMessage` | `messages.application` |  | 256 |
| `NltTrdCxlConfirmationMessage` | `messages.application` |  | 256 |
| `NltTrdCxlRejectMessage` | `messages.application` |  | 256 |
| `NltTrdModConfirmationMessage` | `messages.application` |  | 256 |
| `NltTrdModRejectMessage` | `messages.application` |  | 256 |
| `OrderCancelConfirmationMessage` | `messages.application` |  | 276 |
| `OrderCancelOutMessage` | `messages.application` |  | 276 |
| `OrderCancelRejectMessage` | `messages.application` |  | 276 |
| `OrderConfirmationMessage` | `messages.application` |  | 276 |
| `OrderErrorMessage` | `messages.application` |  | 276 |
| `OrderModConfirmationMessage` | `messages.application` |  | 276 |
| `OrderModOutMessage` | `messages.application` |  | 276 |
| `OrderModRejectMessage` | `messages.application` |  | 276 |
| `SignOnOutMessage` | `messages.application` |  | 174 |
| `SignonInMessage` | `messages.application` |  | 174 |
| `TradeCancelConfirmMessage` | `messages.application` |  | 256 |
| `TradeCancelRejectMessage` | `messages.application` |  | 256 |
| `TradeConfirmationMessage` | `messages.application` |  | 256 |
| `TradeModifyConfirmMessage` | `messages.application` |  | 256 |
| `TradeModifyRejectMessage` | `messages.application` |  | 256 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Batch Spread Order Cancel Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Sp Net Order Error Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Sp Order Error Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Spread Cxl Confirmation Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Spread Cxl Reject Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Spread Mod Confirmation Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Spread Mod Reject Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Spread Order Confirmation Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Thrl Net Order Error Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Thrl Order Confirmation Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Thrl Order Cxl Confirmation Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Thrl Order Error Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Twol Net Order Error Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Twol Order Confirmation Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Twol Order Cxl Confirmation Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place
- Twol Order Error Message: two of its fields would both be read as 'contractDescInstrumentName()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nseix-dropcopy-nnfdirect-v1-6:build
```

