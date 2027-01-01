# Hong Kong Exchanges and Clearing Orion Market Data Derivatives FullTick Refresh Omd v2.2

Generated Java Flyweights parser for Hkex Orion Market Data Derivatives FullTick Refresh Omd v2.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Hkex Derivatives Market](..).

## Usage

Gradle project `:flyweights-hkex-hkexderivatives-fulltickrefresh-omd-v2-2` builds package `omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrder` | `messages.application` |  | 40 |
| `AggregateImpliedOrder` | `messages.application` |  | 22 |
| `CalculatedOpeningPriceMessage` | `messages.application` |  | 24 |
| `ClassDefinition` | `messages.application` |  | 106 |
| `CombinationDefinition` | `messages.application` |  | 16 |
| `CommodityAndClassStatus` | `messages.application` |  | 10 |
| `CommodityDefinition` | `messages.application` |  | 89 |
| `InstrumentDefinition` | `messages.application` |  | 118 |
| `InstrumentStatus` | `messages.application` |  | 8 |
| `MarketStatus` | `messages.application` |  | 54 |
| `OpenInterestMessage` | `messages.application` |  | 28 |
| `RefreshComplete` | `messages.application` |  | 4 |
| `ThmTrigger` | `messages.application` |  | 16 |
| `VcmTrigger` | `messages.application` |  | 46 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Market Alert Message: 'Content' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-hkex-hkexderivatives-fulltickrefresh-omd-v2-2:build
```

