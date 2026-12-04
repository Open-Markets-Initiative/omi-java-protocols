# The London Metal Exchange LMEsource Level3 Retransmission LmeSource v4.18

Generated Java Flyweights parser for Lme LMEsource Level3 Retransmission LmeSource v4.18.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [LMEselect](..).

## Usage

Gradle project `:flyweights-lme-lmeselect-level3retransmission-lmesource-v4-18` builds package `omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CrossRequestMessage` | `messages.application` |  | 40 |
| `IndicativeOpeningPriceMessage` | `messages.application` |  | 40 |
| `LogonMessage` | `messages.application` |  | 12 |
| `LogonResponseMessage` | `messages.application` |  | 4 |
| `MarketStateContractMessage` | `messages.application` |  | 42 |
| `MarketStateInstrumentMessage` | `messages.application` |  | 40 |
| `OrderAddMessage` | `messages.application` |  | 68 |
| `OrderAmendMessage` | `messages.application` |  | 68 |
| `OrderBookClearMessage` | `messages.application` |  | 18 |
| `OrderCancelMessage` | `messages.application` |  | 52 |
| `QuoteRequestMessage` | `messages.application` |  | 26 |
| `RetransmissionRequestMessage` | `messages.application` |  | 12 |
| `RetransmissionResponseMessage` | `messages.application` |  | 12 |
| `SequenceResetMessage` | `messages.application` |  | 4 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Order Executed Message: 'Executed Legs' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lme-lmeselect-level3retransmission-lmesource-v4-18:build
```

