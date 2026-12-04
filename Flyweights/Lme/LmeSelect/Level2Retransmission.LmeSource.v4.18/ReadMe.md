# The London Metal Exchange LMEsource Level2 Retransmission LmeSource v4.18

Generated Java Flyweights parser for Lme LMEsource Level2 Retransmission LmeSource v4.18.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [LMEselect](..).

## Usage

Gradle project `:flyweights-lme-lmeselect-level2retransmission-lmesource-v4-18` builds package `omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AggregateOrderBookMessage` | `messages.application` |  | 19+ |
| `CrossRequestMessage` | `messages.application` |  | 40 |
| `IndicativeOpeningPriceMessage` | `messages.application` |  | 40 |
| `LogonMessage` | `messages.application` |  | 12 |
| `LogonResponseMessage` | `messages.application` |  | 4 |
| `MarketDataTradeMessage` | `messages.application` |  | 59+ |
| `MarketStateContractMessage` | `messages.application` |  | 42 |
| `MarketStateInstrumentMessage` | `messages.application` |  | 40 |
| `OrderBookClearMessage` | `messages.application` |  | 18 |
| `QuoteRequestMessage` | `messages.application` |  | 26 |
| `RetransmissionRequestMessage` | `messages.application` |  | 12 |
| `RetransmissionResponseMessage` | `messages.application` |  | 12 |
| `SequenceResetMessage` | `messages.application` |  | 4 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lme-lmeselect-level2retransmission-lmesource-v4-18:build
```

