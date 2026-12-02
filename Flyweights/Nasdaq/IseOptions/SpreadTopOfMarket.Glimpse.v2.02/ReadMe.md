# National Association of Securities Dealers Automated Quotations (Nasdaq) ISE Options Spread Top Of Market Glimpse v2.02

Generated Java Flyweights parser for Nasdaq ISE Options Spread Top Of Market Glimpse v2.02.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq ISE](..).

## Usage

Gradle project `:flyweights-nasdaq-iseoptions-spreadtopofmarket-glimpse-v2-02` builds package `omi.flyweights.nasdaq.iseoptions.spreadtopofmarket.glimpse.v2_02`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ComplexStrategyDirectoryMessage` | `messages.application` | `'N'` | 29+ |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `StrategyBestAskUpdateMessage` | `messages.application` | `'d'` | 43 |
| `StrategyBestBidAndAskUpdateMessage` | `messages.application` | `'E'` | 71 |
| `StrategyBestBidUpdateMessage` | `messages.application` | `'c'` | 43 |
| `StrategyTradingActionMessage` | `messages.application` | `'H'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 11 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Message: 'Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-iseoptions-spreadtopofmarket-glimpse-v2-02:build
```

