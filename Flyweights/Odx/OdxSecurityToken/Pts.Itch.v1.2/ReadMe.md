# Osaka Digital Exchange Proprietary Trading System Itch v1.2

Generated Java Flyweights parser for Odx Proprietary Trading System Itch v1.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Odx Security Token](..).

## Usage

Gradle project `:flyweights-odx-odxsecuritytoken-pts-itch-v1-2` builds package `omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EquilibriumPriceUpdateMessage` | `messages.application` | `'Z'` | 12 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `OrderAddedMessage` | `messages.application` | `'A'` | 29 |
| `OrderBookStateMessage` | `messages.application` | `'O'` | 28 |
| `OrderDeletedMessage` | `messages.application` | `'D'` | 12 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 29 |
| `OrderReplacedMessage` | `messages.application` | `'U'` | 28 |
| `OrderbookDirectoryMessage` | `messages.application` | `'R'` | 59 |
| `PriceTickSizeMessage` | `messages.application` | `'L'` | 16 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |
| `TradingStateMessage` | `messages.application` | `'H'` | 13 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-odx-odxsecuritytoken-pts-itch-v1-2:build
```

