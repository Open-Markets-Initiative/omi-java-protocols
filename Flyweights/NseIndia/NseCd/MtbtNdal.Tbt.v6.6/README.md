# National Stock Exchange of India Ltd Multicast Tick By Tick Data Feed Tbt v6.6

Generated Java Flyweights parser for NseIndia Multicast Tick By Tick Data Feed Tbt v6.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Currency Derivatives](..).

## Usage

Gradle project `:flyweights-nseindia-nsecd-mtbtndal-tbt-v6-6` builds package `omi.flyweights.nseindia.nsecd.mtbtndal.tbt.v6_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatMessage` | `messages.application` | `'Z'` | 4 |
| `NewOrderMessage` | `messages.application` | `'N'` | 29 |
| `NewSpreadOrderMessage` | `messages.application` | `'G'` | 29 |
| `OrderCancellationMessage` | `messages.application` | `'X'` | 29 |
| `OrderModificationMessage` | `messages.application` | `'M'` | 29 |
| `SpreadOrderCancellationMessage` | `messages.application` | `'J'` | 29 |
| `SpreadOrderModificationMessage` | `messages.application` | `'H'` | 29 |
| `SpreadTradeMessage` | `messages.application` | `'K'` | 36 |
| `TradeCancelMessage` | `messages.application` | `'C'` | 36 |
| `TradeMessage` | `messages.application` | `'T'` | 36 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsecd-mtbtndal-tbt-v6-6:build
```

