# Euronext Drop Copy Gateway Sbe v5.56

Generated Java Flyweights parser for Euronext Drop Copy Gateway Sbe v5.56.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:flyweights-euronext-optiq-dropcopygateway-sbe-v5-56` builds package `omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DcClearBookMessage` | `messages.application` |  | 38 |
| `DcDeclarationNewMessage` | `messages.application` |  | 221 |
| `DcMarketStatusChangeMessage` | `messages.application` |  | 79 |
| `DcPriceUpdateMessage` | `messages.application` |  | 67 |
| `DcShortDeclarationCancelMessage` | `messages.application` |  | 107 |
| `DcShortDeclarationFillMessage` | `messages.application` |  | 228 |
| `DcShortDeclarationRejectMessage` | `messages.application` |  | 102 |
| `DcShortTradeCancellationMessage` | `messages.application` |  | 77 |
| `DcShortTradeDeclarationCancellationMessage` | `messages.application` |  | 61 |
| `DcTradeBustDeclarationMessage` | `messages.application` |  | 208 |
| `DcafqrfeMessage` | `messages.application` |  | 59 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Dc Quote Message: 'D C Quote Message Bid Quoterep Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Dc Quote Request Message: 'D C Quote Request Message Non Modifiable Short Codes Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Dc Short Order Reject Message: 'D C Short Order Reject Message Modifiable Short Codes Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Dc Short Trade Declaration Message: 'D C Short Trade Declaration Message Short Trade Declarations Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Dc Static Collars Message: 'D C Static Collars Message Static Collarsrep Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Dc Trade Message: 'D C Trade Message Matched Orders Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Long Order Message: 'Long Order Free Text Section Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Bust Notification Message: 'Trade Bust Notification Short Codes Details Non Modifiable Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-euronext-optiq-dropcopygateway-sbe-v5-56:build
```

