# National Association of Securities Dealers Automated Quotations (Nasdaq) Drop AsciiDrop v2.3

Generated Java Flyweights parser for Nasdaq Drop AsciiDrop v2.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-drop-asciidrop-v2-3` builds package `omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Existing Order Canceled Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Existing Order Cancelled Aiq Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Existing Order Executed Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Existing Order Modified Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Existing Order Replaced Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- New Order Accepted Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Previous Execution Broken Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Trade Correction Message: 'Shares' is a TextInteger field, which Flyweights does not read yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-drop-asciidrop-v2-3:build
```

