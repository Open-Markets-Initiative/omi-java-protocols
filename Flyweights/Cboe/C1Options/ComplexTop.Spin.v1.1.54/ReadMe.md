# Chicago Board Options Exchange Complex Top Spin v1.1.54

Generated Java Flyweights parser for Cboe Complex Top Spin v1.1.54.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe C1 Options](..).

## Usage

Gradle project `:flyweights-cboe-c1options-complextop-spin-v1-1-54` builds package `omi.flyweights.cboe.c1options.complextop.spin.v1_1_54`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ComplexInstrumentDefinitionExpandedMessage` | `messages.application` |  | 23+ |
| `ExchangeDesignatedComplexInstrumentDefinitionMessage` | `messages.application` |  | 61+ |
| `InstrumentDefinitionRequestMessage` | `messages.application` |  | 4 |
| `InstrumentDefinitionResponseMessage` | `messages.application` |  | 9 |
| `LoginMessage` | `messages.application` |  | 20 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `SingleSideUpdateExpandedLongMessage` | `messages.application` |  | 28 |
| `SingleSideUpdateExpandedShortMessage` | `messages.application` |  | 18 |
| `SpinFinishedMessage` | `messages.application` |  | 4 |
| `SpinImageAvailableMessage` | `messages.application` |  | 4 |
| `SpinRequestMessage` | `messages.application` |  | 4 |
| `SpinResponseMessage` | `messages.application` |  | 9 |
| `SymbolMappingMessage` | `messages.application` |  | 36 |
| `TimeMessage` | `messages.application` |  | 8 |
| `TopTradeMessage` | `messages.application` |  | 35 |
| `TradingStatusMessage` | `messages.application` |  | 16 |
| `TwoSideUpdateExpandedLongMessage` | `messages.application` |  | 43 |
| `TwoSideUpdateExpandedShortMessage` | `messages.application` |  | 23 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-c1options-complextop-spin-v1-1-54:build
```

