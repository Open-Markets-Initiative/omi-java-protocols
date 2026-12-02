# National Association of Securities Dealers Automated Quotations (Nasdaq) Nordic Ouch 5 Order Entry Ouch v5.02.11

Generated Java Flyweights parser for Nasdaq Nordic Ouch 5 Order Entry Ouch v5.02.11.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Nordic Equities](..).

## Usage

Gradle project `:flyweights-nasdaq-nordicequities-orderentry-ouch-v5-02-11` builds package `omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AccountQueryResponseMessage` | `messages.application` | `'Q'` | 12 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 20 |
| `CancelOrderMessage` | `messages.application` | `'X'` | 14 |
| `CancelPendingMessage` | `messages.application` | `'P'` | 13 |
| `CancelRejectedMessage` | `messages.application` | `'I'` | 14 |
| `CancelledOrderMessage` | `messages.application` | `'C'` | 17 |
| `ExecutedOrderMessage` | `messages.application` | `'E'` | 35 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `PendingOrderMessage` | `messages.application` | `'M'` | 13 |
| `RejectedOrderMessage` | `messages.application` | `'J'` | 14 |
| `ReplacePendingMessage` | `messages.application` | `'N'` | 17 |
| `StreamStatusMessage` | `messages.application` | `'D'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Enter Order Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Gtc Cancelled Message: 'Original Order Entry Date' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Mmi Notification Request Message: 'Firm' is not a field of fixed width and position, which is all Flyweights reads yet
- Mmo Refresh Request Message: 'Firm' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Accepted Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Replaced Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Replace Order Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Response To Mmi Notification Message: 'Firm' is not a field of fixed width and position, which is all Flyweights reads yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nordicequities-orderentry-ouch-v5-02-11:build
```

