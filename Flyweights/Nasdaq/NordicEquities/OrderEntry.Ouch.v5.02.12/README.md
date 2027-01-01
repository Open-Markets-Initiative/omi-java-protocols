# National Association of Securities Dealers Automated Quotations (Nasdaq) Nordic Ouch 5 Order Entry Ouch v5.02.12

Generated Java Flyweights parser for Nasdaq Nordic Ouch 5 Order Entry Ouch v5.02.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Nordic Equities](..).

## Usage

Gradle project `:flyweights-nasdaq-nordicequities-orderentry-ouch-v5-02-12` builds package `omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AccountQueryResponseMessage` | `messages.application` | `'Q'` | 12 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 20 |
| `CancelOrderMessage` | `messages.application` | `'X'` | 14 |
| `CancelPendingMessage` | `messages.application` | `'P'` | 13 |
| `CancelRejectedMessage` | `messages.application` | `'I'` | 14 |
| `CancelledOrderMessage` | `messages.application` | `'C'` | 17 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `ExecutedOrderMessage` | `messages.application` | `'E'` | 35 |
| `GtcCancelledMessage` | `messages.application` | `'G'` | 22 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `MmiNotificationRequestMessage` | `messages.application` | `'M'` | 20 |
| `MmoRefreshRequestMessage` | `messages.application` | `'W'` | 17 |
| `PendingOrderMessage` | `messages.application` | `'M'` | 13 |
| `RejectedOrderMessage` | `messages.application` | `'J'` | 14 |
| `ReplacePendingMessage` | `messages.application` | `'N'` | 17 |
| `ResponseToMmiNotificationMessage` | `messages.application` | `'R'` | 29 |
| `StreamStatusMessage` | `messages.application` | `'D'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Enter Order Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Accepted Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Replaced Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Restated Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Replace Order Message: 'TagValue' is not a field of fixed width and position, which is all Flyweights reads yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nordicequities-orderentry-ouch-v5-02-12:build
```

