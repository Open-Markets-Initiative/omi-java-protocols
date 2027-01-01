# Giełda Papierów Wartościowych w Warszawie Warsaw Stock Exchange Native Order Gateway Wats v1.7.6.20

Generated Java Flyweights parser for Gpw Warsaw Stock Exchange Native Order Gateway Wats v1.7.6.20.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Warsaw Stock Exchange](..).

## Usage

Gradle project `:flyweights-gpw-wse-orderentry-wats-v1-7-6-20` builds package `omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BidOfferUpdate` | `messages.application` |  | 29 |
| `ConnectionClose` | `messages.application` |  | 1 |
| `Login` | `messages.application` |  | 20 |
| `LoginResponse` | `messages.application` |  | 11 |
| `MarketMakerCommand` | `messages.application` |  | 5 |
| `MarketMakerCommandResponse` | `messages.application` |  | 7 |
| `OrderAdd` | `messages.application` |  | 151 |
| `OrderAddResponse` | `messages.application` |  | 56 |
| `OrderCancel` | `messages.application` |  | 43 |
| `OrderCancelResponse` | `messages.application` |  | 32 |
| `OrderExecute` | `messages.application` |  | 64 |
| `OrderMassCancel` | `messages.application` |  | 39 |
| `OrderMassCancelResponse` | `messages.application` |  | 48 |
| `OrderModify` | `messages.application` |  | 83 |
| `OrderModifyResponse` | `messages.application` |  | 40 |
| `Reject` | `messages.application` |  | 5 |
| `RequestForExecution` | `messages.application` |  | 5 |
| `Test` | `messages.application` |  | 8 |
| `TestEvent` | `messages.application` |  | 201 |
| `TradeBust` | `messages.application` |  | 4 |
| `TradeCaptureReportResponse` | `messages.application` |  | 40 |
| `TradeCaptureReportSingle` | `messages.application` |  | 182 |
| `TradingSessionStatus` | `messages.application` |  | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Mass Quote: 'Items Quotes Array' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Mass Quote Response: 'Items Quote Order Response Array' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Trade Capture Report Dual: two of its fields would both be read as 'clientShortCode()' once its nested records are read in place

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-gpw-wse-orderentry-wats-v1-7-6-20:build
```

