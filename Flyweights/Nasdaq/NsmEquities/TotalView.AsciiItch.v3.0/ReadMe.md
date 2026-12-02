# National Association of Securities Dealers Automated Quotations (Nasdaq) TotalView Itch AsciiItch v3.0

Generated Java Flyweights parser for Nasdaq TotalView Itch AsciiItch v3.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-totalview-asciiitch-v3-0` builds package `omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `MarketParticipantPositionMessage` | `messages.application` | `'L'` | 13 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 12 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Order Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Add Order With Mpid Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Broken Trade Message: 'Match Number' is a TextInteger field, which Flyweights does not read yet
- Cross Trade Message: 'Cross Shares' is a TextInteger field, which Flyweights does not read yet
- Debug Packet: 'Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Milliseconds Message: 'Millisecond' is a TextInteger field, which Flyweights does not read yet
- Net Order Imbalance Indicator Message: 'Paired Shares' is a TextInteger field, which Flyweights does not read yet
- Order Cancel Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Order Delete Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Order Executed Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Order Executed With Price Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Seconds Message: 'Second' is a TextInteger field, which Flyweights does not read yet
- Stock Directory Message: 'Round Lot Size' is a TextInteger field, which Flyweights does not read yet
- Trade Message: 'Order Reference Number' is a TextInteger field, which Flyweights does not read yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-totalview-asciiitch-v3-0:build
```

