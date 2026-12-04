# National Association of Securities Dealers Automated Quotations (Nasdaq) PHLX Orders Itch v1.92

Generated Java Flyweights parser for Nasdaq PHLX Orders Itch v1.92.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq PHLX](..).

## Usage

Gradle project `:flyweights-nasdaq-phlxoptions-orders-itch-v1-92` builds package `omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionNotificationMessage` | `messages.application` | `'A'` | 46 |
| `ComplexAuctionNotificationMessage` | `messages.application` | `'C'` | 27 |
| `ComplexOrderMessage` | `messages.application` | `'X'` | 49+ |
| `ComplexOrderStrategyMessage` | `messages.application` | `'R'` | 28+ |
| `ComplexTradingActionMessage` | `messages.application` | `'I'` | 13 |
| `EndOfReplaySequenceMessage` | `messages.application` | `'M'` | 20 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `OptionsDirectoryMessage` | `messages.application` | `'D'` | 40 |
| `SecurityOpenClosedMessage` | `messages.application` | `'P'` | 25 |
| `SecurityTradingActionMessage` | `messages.application` | `'H'` | 25 |
| `SimpleOrderMessage` | `messages.application` | `'O'` | 48 |
| `StrategyOpenClosedMessage` | `messages.application` | `'Q'` | 13 |
| `SystemEventMessage` | `messages.application` | `'S'` | 10 |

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
gradle :flyweights-nasdaq-phlxoptions-orders-itch-v1-92:build
```

