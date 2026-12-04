# National Association of Securities Dealers Automated Quotations (Nasdaq) Top Of Market Glimpse v2.1

Generated Java Flyweights parser for Nasdaq Top Of Market Glimpse v2.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Options Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nomoptions-topofmarket-glimpse-v2-1` builds package `omi.flyweights.nasdaq.nomoptions.topofmarket.glimpse.v2_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestBidAndAskUpdateLongFormMessage` | `messages.application` | `'Q'` | 55 |
| `BestBidAndAskUpdateShortFormMessage` | `messages.application` | `'q'` | 35 |
| `BestBidOrAskUpdateLongFormMessage` | `messages.application` | `'B'` | 35 |
| `BestBidOrAskUpdateShortFormMessage` | `messages.application` | `'b'` | 25 |
| `DerivativeDirectoryMessage` | `messages.application` | `'m'` | 62 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `SnapshotMessage` | `messages.application` | `'M'` | 20 |
| `SystemEventMessage` | `messages.application` | `'S'` | 11 |
| `TradingActionMessage` | `messages.application` | `'H'` | 15 |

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
gradle :flyweights-nasdaq-nomoptions-topofmarket-glimpse-v2-1:build
```

