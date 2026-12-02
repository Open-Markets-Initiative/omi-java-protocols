# National Association of Securities Dealers Automated Quotations (Nasdaq) Rash AsciiRash v1.1.2016

Generated Java Flyweights parser for Nasdaq Rash AsciiRash v1.1.2016.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-rash-asciirash-v1-1-2016` builds package `omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1_2016`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `RejectedOrderMessage` | `messages.application` | `'J'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Accepted Order Message: 'Shares Order Qty' is a TextInteger field, which Flyweights does not read yet
- Accepted Order Message With Cross Functionality: 'Shares Order Qty' is a TextInteger field, which Flyweights does not read yet
- Broken Trade Message: 'Match Number' is a TextInteger field, which Flyweights does not read yet
- Cancel Order Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Canceled Order Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Enter Order Message: 'Shares Order Qty' is a TextInteger field, which Flyweights does not read yet
- Enter Order Message With Cross Functionality: 'Shares Order Qty' is a TextInteger field, which Flyweights does not read yet
- Executed Order Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Executed With Reference Price Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Correction Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-rash-asciirash-v1-1-2016:build
```

