# Chicago Board Options Exchange Futures Multicast Depth Of Book Spin v1.2.19

Generated Java Flyweights parser for Cboe Futures Multicast Depth Of Book Spin v1.2.19.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Futures Exchange](..).

## Usage

Gradle project `:flyweights-cboe-cfefutures-multicastdepthofbook-spin-v1-2-19` builds package `omi.flyweights.cboe.cfefutures.multicastdepthofbook.spin.v1_2_19`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderLongMessage` | `messages.application` |  | 31 |
| `AddOrderShortMessage` | `messages.application` |  | 23 |
| `EndOfDaySummaryMessage` | `messages.application` |  | 63 |
| `FuturesInstrumentDefinitionMessage` | `messages.application` |  | 43+ |
| `FuturesVarianceSymbolMappingMessage` | `messages.application` |  | 38 |
| `LoginMessage` | `messages.application` |  | 20 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `PriceLimitsMessage` | `messages.application` |  | 26 |
| `SettlementMessage` | `messages.application` |  | 23 |
| `SpinFinishedMessage` | `messages.application` |  | 4 |
| `SpinImageAvailableMessage` | `messages.application` |  | 4 |
| `SpinRequestMessage` | `messages.application` |  | 4 |
| `SpinResponseMessage` | `messages.application` |  | 9 |
| `TimeMessage` | `messages.application` |  | 8 |
| `TimeReferenceMessage` | `messages.application` |  | 16 |
| `TradingStatusMessage` | `messages.application` |  | 16 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cfefutures-multicastdepthofbook-spin-v1-2-19:build
```

