# Saudi Exchange TotalView Itch Itch v1.9.Composite

Generated Java Flyweights parser for Tadawul TotalView Itch Itch v1.9.Composite.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Saudi Exchange](..).

## Usage

Gradle project `:flyweights-tadawul-saudiexchange-totalview-itch-v1-9-composite` builds package `omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 33 |
| `BestBidOfferMessage` | `messages.application` | `'Q'` | 32 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `IndexMemberDirectoryMessage` | `messages.application` | `'Y'` | 16 |
| `IndexValueMessage` | `messages.application` | `'Z'` | 16 |
| `IndicativePriceQuantityMessage` | `messages.application` | `'I'` | 29 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 12 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 29 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 38 |
| `OrderReplaceMessage` | `messages.application` | `'U'` | 36 |
| `OrderbookDirectoryMessage` | `messages.application` | `'R'` | 214 |
| `OrderbookPriceMessage` | `messages.application` | `'X'` | 14 |
| `OrderbookTradingActionMessage` | `messages.application` | `'H'` | 10 |
| `PriceTickSizeMessage` | `messages.application` | `'L'` | 16 |
| `QuantityTickSizeMessage` | `messages.application` | `'M'` | 24 |
| `SystemEventMessage` | `messages.application` | `'S'` | 29 |
| `TimestampSecondsMessage` | `messages.application` | `'T'` | 4 |
| `TradeMessage` | `messages.application` | `'P'` | 34 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 1+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- News Message: 'Title' ends at a byte it is searched for, which Flyweights does not search for yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tadawul-saudiexchange-totalview-itch-v1-9-composite:build
```

