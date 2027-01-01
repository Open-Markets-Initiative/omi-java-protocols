# Hong Kong Exchanges and Clearing Orion Market Data Derivatives FullTick Retransmission Omd v2.0

Generated Java Flyweights parser for Hkex Orion Market Data Derivatives FullTick Retransmission Omd v2.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Hkex Derivatives Market](..).

## Usage

Gradle project `:flyweights-hkex-hkexderivatives-fulltickretrans-omd-v2-0` builds package `omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrder` | `messages.application` |  | 32 |
| `AggregateImpliedOrder` | `messages.application` |  | 22 |
| `CalculatedOpeningPriceMessage` | `messages.application` |  | 24 |
| `ClassDefinition` | `messages.application` |  | 116 |
| `CombinationDefinition` | `messages.application` |  | 16 |
| `CommodityAndClassStatus` | `messages.application` |  | 10 |
| `CommodityDefinition` | `messages.application` |  | 82 |
| `DeleteOrder` | `messages.application` |  | 14 |
| `DisasterRecoverySignalMessage` | `messages.application` |  | 4 |
| `InstrumentDefinition` | `messages.application` |  | 116 |
| `InstrumentStatus` | `messages.application` |  | 8 |
| `Logon` | `messages.application` |  | 12 |
| `LogonResponse` | `messages.application` |  | 4 |
| `MarketStatus` | `messages.application` |  | 36 |
| `ModifyOrder` | `messages.application` |  | 32 |
| `OrderbookClearMessage` | `messages.application` |  | 4 |
| `QuoteRequest` | `messages.application` |  | 12 |
| `RefreshComplete` | `messages.application` |  | 4 |
| `RetransmissionRequest` | `messages.application` |  | 12 |
| `RetransmissionResponse` | `messages.application` |  | 12 |
| `SequenceReset` | `messages.application` |  | 4 |
| `ThmTrigger` | `messages.application` |  | 14 |
| `Trade` | `messages.application` |  | 54 |
| `TradeAmendmentMessage` | `messages.application` |  | 36 |
| `VcmEnd` | `messages.application` |  | 20 |
| `VcmTrigger` | `messages.application` |  | 46 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Market Alert Message: 'Content' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-hkex-hkexderivatives-fulltickretrans-omd-v2-0:build
```

