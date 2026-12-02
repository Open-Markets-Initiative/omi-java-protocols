# Japan Exchange Group Genium Inet Glimpse v2.2

Generated Java Flyweights parser for Jpx Genium Inet Glimpse v2.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Osaka Securities Exchange](..).

## Usage

Gradle project `:flyweights-jpx-osederivatives-geniuminet-glimpse-v2-2` builds package `omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DeletedOrderMessage` | `messages.application` | `'D'` | 17 |
| `EpMessage` | `messages.application` | `'Z'` | 52 |
| `ExecutionNoticeMessage` | `messages.application` | `'E'` | 51 |
| `ExecutionNoticeWithTradeInformationMessage` | `messages.application` | `'C'` | 57 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `NewOrderMessage` | `messages.application` | `'A'` | 36 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `SeriesInformationBasicCombinationMessage` | `messages.application` | `'M'` | 17 |
| `SeriesInformationBasicMessage` | `messages.application` | `'R'` | 128 |
| `SnapshotCompletionMessage` | `messages.application` | `'G'` | 20 |
| `SystemEventDataMessage` | `messages.application` | `'S'` | 5 |
| `TickSizeDataMessage` | `messages.application` | `'L'` | 24 |
| `TradingStatusDataMessage` | `messages.application` | `'O'` | 28 |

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
gradle :flyweights-jpx-osederivatives-geniuminet-glimpse-v2-2:build
```

