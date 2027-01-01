# Nation Stock Exchange of Australia NSX Market Data Feed Itch v4.2.55

Generated Java Flyweights parser for NsxAustralia NSX Market Data Feed Itch v4.2.55.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NETS Trading System](..).

## Usage

Gradle project `:flyweights-nsxaustralia-nets-marketdatafeed-itch-v4-2-55` builds package `omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 37 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 13 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `FirmDirectoryMessage` | `messages.application` | `'F'` | 38 |
| `IndexMemberDirectoryMessage` | `messages.application` | `'Y'` | 20 |
| `IndexValueMessage` | `messages.application` | `'Z'` | 16 |
| `IndicativePriceQuantityMessage` | `messages.application` | `'I'` | 57 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `NewsMessage` | `messages.application` | `'N'` | 891 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 12 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 33 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 37 |
| `OrderReplaceMessage` | `messages.application` | `'U'` | 36 |
| `OrderbookAttributeMessage` | `messages.application` | `'X'` | 18 |
| `OrderbookDirectoryMessage` | `messages.application` | `'R'` | 320 |
| `OrderbookTradingActionMessage` | `messages.application` | `'H'` | 10 |
| `PriceTickSizeMessage` | `messages.application` | `'L'` | 24 |
| `QuantityTickSizeMessage` | `messages.application` | `'M'` | 24 |
| `SystemEventMessage` | `messages.application` | `'S'` | 61 |
| `TimestampMessage` | `messages.application` | `'T'` | 8 |
| `TradeMessage` | `messages.application` | `'P'` | 43 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nsxaustralia-nets-marketdatafeed-itch-v4-2-55:build
```

