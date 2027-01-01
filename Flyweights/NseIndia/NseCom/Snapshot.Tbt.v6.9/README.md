# National Stock Exchange of India Ltd Mtbt Order Book Snapshot Recovery Tbt v6.9

Generated Java Flyweights parser for NseIndia Mtbt Order Book Snapshot Recovery Tbt v6.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Commodity Derivatives](..).

## Usage

Gradle project `:flyweights-nseindia-nsecom-snapshot-tbt-v6-9` builds package `omi.flyweights.nseindia.nsecom.snapshot.tbt.v6_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `NewOrderMessage` | `messages.application` | `'N'` | 29 |
| `NewSpreadOrderMessage` | `messages.application` | `'G'` | 29 |
| `OrderBookSnapshotRecoveryRequestMessage` | `messages.application` | `'O'` | 10 |
| `OrderBookSnapshotRecoveryResponseMessage` | `messages.application` | `'B'` | 1 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nseindia-nsecom-snapshot-tbt-v6-9:build
```

