# National Association of Securities Dealers Automated Quotations (Nasdaq) Genium INET Depth Of Book Glimpse v2.22.4

Generated Java Flyweights parser for Nasdaq Genium INET Depth Of Book Glimpse v2.22.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Nordic Derivatives](..).

## Usage

Gradle project `:flyweights-nasdaq-nordicderivatives-depthofbook-glimpse-v2-22-4` builds package `omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMpidAttribution` | `messages.application` | `'F'` | 43 |
| `AddOrderNoMpidAttribution` | `messages.application` | `'A'` | 36 |
| `CombinationOrderBookDirectory` | `messages.application` | `'M'` | 260 |
| `EndOfSnapshotMessage` | `messages.application` | `'G'` | 20 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `OrderBookDirectory` | `messages.application` | `'R'` | 112 |
| `OrderBookStateMessage` | `messages.application` | `'O'` | 28 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `TickSizeTableEntry` | `messages.application` | `'L'` | 24 |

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
gradle :flyweights-nasdaq-nordicderivatives-depthofbook-glimpse-v2-22-4:build
```

