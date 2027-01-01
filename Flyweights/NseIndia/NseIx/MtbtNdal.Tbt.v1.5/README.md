# National Stock Exchange of India Ltd Multicast Tick By Tick Data Feed Tbt v1.5

Generated Java Flyweights parser for NseIndia Multicast Tick By Tick Data Feed Tbt v1.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:flyweights-nseindia-nseix-mtbtndal-tbt-v1-5` builds package `omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ContractInformationMessage` | `messages.application` | `'c'` | 49 |
| `HeartbeatMessage` | `messages.application` | `'Z'` | 4 |
| `IndicativePriceAndQuantityMessage` | `messages.application` | `'P'` | 21 |
| `MarketStatisticsInformationMessage` | `messages.application` | `'f'` | 90 |
| `MarketStatusMessage` | `messages.application` | `'S'` | 18 |
| `NewOrderMessage` | `messages.application` | `'N'` | 29 |
| `NewSpreadOrderMessage` | `messages.application` | `'G'` | 29 |
| `OpenInterestMessage` | `messages.application` | `'o'` | 16 |
| `OrderCancellationMessage` | `messages.application` | `'X'` | 29 |
| `OrderModificationMessage` | `messages.application` | `'M'` | 29 |
| `SpreadContractInformationMessage` | `messages.application` | `'d'` | 34 |
| `SpreadOrderCancellationMessage` | `messages.application` | `'J'` | 29 |
| `SpreadOrderModificationMessage` | `messages.application` | `'H'` | 29 |
| `SpreadTradeMessage` | `messages.application` | `'K'` | 36 |
| `TradeMessage` | `messages.application` | `'T'` | 36 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nseix-mtbtndal-tbt-v1-5:build
```

