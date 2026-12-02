# National Association of Securities Dealers Automated Quotations (Nasdaq) CHIXMD Market Data AsciiItch v3.4.1.23

Generated Java Flyweights parser for Nasdaq CHIXMD Market Data AsciiItch v3.4.1.23.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Canada](..).

## Usage

Gradle project `:flyweights-nasdaq-nasdaqcanada-chixmd-asciiitch-v3-4-1-23` builds package `omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 31 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 36 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Order Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet
- Broken Trade Message: 'Trade Reference' is a TextInteger field, which Flyweights does not read yet
- Debug Packet: 'Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Long Form Add Order Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet
- Long Form Order Cancel Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet
- Long Form Order Execution Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet
- Long Form Trade Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet
- Order Cancel Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet
- Order Execution Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet
- Stock Status Message: 'Board Lot Size' is a TextInteger field, which Flyweights does not read yet
- Trade Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nasdaqcanada-chixmd-asciiitch-v3-4-1-23:build
```

