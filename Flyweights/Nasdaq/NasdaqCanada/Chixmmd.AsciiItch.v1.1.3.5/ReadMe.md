# National Association of Securities Dealers Automated Quotations (Nasdaq) CHIXMMD Multicast Market Data AsciiItch v1.1.3.5

Generated Java Flyweights parser for Nasdaq CHIXMMD Multicast Market Data AsciiItch v1.1.3.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Canada](..).

## Usage

Gradle project `:flyweights-nasdaq-nasdaqcanada-chixmmd-asciiitch-v1-1-3-5` builds package `omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Heartbeat` | `messages.session` |  | 10 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Order Message: 'Order Reference' is a TextInteger field, which Flyweights does not read yet
- Broken Trade Message: 'Trade Reference' is a TextInteger field, which Flyweights does not read yet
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
gradle :flyweights-nasdaq-nasdaqcanada-chixmmd-asciiitch-v1-1-3-5:build
```

