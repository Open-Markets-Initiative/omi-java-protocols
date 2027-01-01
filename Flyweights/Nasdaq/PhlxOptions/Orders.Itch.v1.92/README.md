# National Association of Securities Dealers Automated Quotations (Nasdaq) PHLX Orders Itch v1.92

Generated Java Flyweights parser for Nasdaq PHLX Orders Itch v1.92.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq PHLX](..).

## Usage

Gradle project `:flyweights-nasdaq-phlxoptions-orders-itch-v1-92` builds package `omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionNotificationMessage` | `messages.application` | `'A'` | 46 |
| `ComplexAuctionNotificationMessage` | `messages.application` | `'C'` | 27 |
| `ComplexOrderMessage` | `messages.application` | `'X'` | 49+ |
| `ComplexOrderStrategyMessage` | `messages.application` | `'R'` | 28+ |
| `ComplexTradingActionMessage` | `messages.application` | `'I'` | 13 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EndOfReplaySequenceMessage` | `messages.application` | `'M'` | 20 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `OptionsDirectoryMessage` | `messages.application` | `'D'` | 40 |
| `SecurityOpenClosedMessage` | `messages.application` | `'P'` | 25 |
| `SecurityTradingActionMessage` | `messages.application` | `'H'` | 25 |
| `SimpleOrderMessage` | `messages.application` | `'O'` | 48 |
| `StrategyOpenClosedMessage` | `messages.application` | `'Q'` | 13 |
| `SystemEventMessage` | `messages.application` | `'S'` | 10 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-phlxoptions-orders-itch-v1-92:build
```

