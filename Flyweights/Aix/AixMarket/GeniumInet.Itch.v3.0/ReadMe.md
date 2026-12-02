# Astana International Exchange Genium Inet Itch v3.0

Generated Java Flyweights parser for Aix Genium Inet Itch v3.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Astana International Exchange](..).

## Usage

Gradle project `:flyweights-aix-aixmarket-geniuminet-itch-v3-0` builds package `omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 44 |
| `EquilibriumPriceUpdateMessage` | `messages.application` | `'Z'` | 52 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `OrderBookDirectoryMessage` | `messages.application` | `'R'` | 129 |
| `OrderBookFlushMessage` | `messages.application` | `'Y'` | 8 |
| `OrderBookStateMessage` | `messages.application` | `'O'` | 28 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 17 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 51 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 57 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `ShortSellStatusMessage` | `messages.application` | `'V'` | 9 |
| `SystemEventMessage` | `messages.application` | `'S'` | 5 |
| `TickSizeTableEntryMessage` | `messages.application` | `'L'` | 24 |
| `TradeMessage` | `messages.application` | `'P'` | 49 |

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
gradle :flyweights-aix-aixmarket-geniuminet-itch-v3-0:build
```

