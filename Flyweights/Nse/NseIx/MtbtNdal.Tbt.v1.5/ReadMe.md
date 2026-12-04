# National Stock Exchange of India Ltd Multicast Tick By Tick Data Feed Tbt v1.5

Generated Java Flyweights parser for Nse Multicast Tick By Tick Data Feed Tbt v1.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE International Exchange](..).

## Usage

Gradle project `:flyweights-nse-nseix-mtbtndal-tbt-v1-5` builds package `omi.flyweights.nse.nseix.mtbtndal.tbt.v1_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ContractInformationMessage` | `messages.application` | `'c'` | 49 |
| `HeartbeatMessage` | `messages.application` | `'Z'` | 4 |
| `IndicativePriceAndQuantityMessage` | `messages.application` | `'P'` | 21 |
| `MarketStatusMessage` | `messages.application` | `'S'` | 18 |
| `OpenInterestMessage` | `messages.application` | `'o'` | 16 |
| `SpreadContractInformationMessage` | `messages.application` | `'d'` | 34 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Market Statistics Information Message: 'Opening Price' is a Float field, which Flyweights does not read yet
- New Order Message: 'Order Id' is a Float field, which Flyweights does not read yet
- New Spread Order Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Order Cancellation Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Order Modification Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Spread Order Cancellation Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Spread Order Modification Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Spread Trade Message: 'Buy Order Id' is a Float field, which Flyweights does not read yet
- Trade Message: 'Buy Order Id' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nseix-mtbtndal-tbt-v1-5:build
```

