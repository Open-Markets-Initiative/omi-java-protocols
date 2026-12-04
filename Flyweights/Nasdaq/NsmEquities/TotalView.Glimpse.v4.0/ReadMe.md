# National Association of Securities Dealers Automated Quotations (Nasdaq) TotalView Itch Glimpse v4.0

Generated Java Flyweights parser for Nasdaq TotalView Itch Glimpse v4.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-totalview-glimpse-v4-0` builds package `omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 27 |
| `AddOrderMpidAttributionMessage` | `messages.application` | `'F'` | 31 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 17 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 16 |
| `SystemEventMessage` | `messages.application` | `'S'` | 5 |
| `TimestampSecondsMessage` | `messages.application` | `'T'` | 4 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- End Of Snapshot Message: 'Itch Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-totalview-glimpse-v4-0:build
```

