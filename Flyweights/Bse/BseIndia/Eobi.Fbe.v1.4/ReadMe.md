# BSE Limited Enhanced Order Book Interface Fbe v1.4

Generated Java Flyweights parser for Bse Enhanced Order Book Interface Fbe v1.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BSE India](..).

## Usage

Gradle project `:flyweights-bse-bseindia-eobi-fbe-v1-4` builds package `omi.flyweights.bse.bseindia.eobi.fbe.v1_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionBestBidOfferMessage` | `messages.application` |  | 32 |
| `AuctionClearingPriceMessage` | `messages.application` |  | 32 |
| `ExecutionSummaryMessage` | `messages.application` |  | 56 |
| `FullOrderExecutionMessage` | `messages.application` |  | 56 |
| `HeartbeatMessage` | `messages.application` |  | 8 |
| `InstrumentInfoMessage` | `messages.application` |  | 40 |
| `InstrumentStateChangeMessage` | `messages.application` |  | 24 |
| `LppRangeMessage` | `messages.application` |  | 24 |
| `OrderMassDeleteMessage` | `messages.application` |  | 16 |
| `PartialOrderExecutionMessage` | `messages.application` |  | 56 |
| `ProductStateChangeMessage` | `messages.application` |  | 16 |
| `ProductSummaryMessage` | `messages.application` |  | 8 |
| `TopOfBookMessage` | `messages.application` |  | 32 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Complex Instrument Message: 'Instrmt Leg Grp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Instrument Summary Message: 'Md Instrument Entry Grp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Order Add Message: 'Order Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Delete Message: 'Order Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modify Message: 'Order Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Modify Same Priority Message: 'Order Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Order Message: 'Order Details' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Reversal Message: 'Md Trade Entry Grp' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bse-bseindia-eobi-fbe-v1-4:build
```

