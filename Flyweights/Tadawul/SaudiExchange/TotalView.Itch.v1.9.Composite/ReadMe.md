# Saudi Exchange TotalView Itch Itch v1.9.Composite

Generated Java Flyweights parser for Tadawul TotalView Itch Itch v1.9.Composite.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Saudi Exchange](..).

## Usage

Gradle project `:flyweights-tadawul-saudiexchange-totalview-itch-v1-9-composite` builds package `omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 33 |
| `BestBidOfferMessage` | `messages.application` | `'Q'` | 32 |
| `IndexMemberDirectoryMessage` | `messages.application` | `'Y'` | 16 |
| `IndexValueMessage` | `messages.application` | `'Z'` | 16 |
| `IndicativePriceQuantityMessage` | `messages.application` | `'I'` | 29 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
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

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- News Message: its layout is not one the Classes target can lay out either
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tadawul-saudiexchange-totalview-itch-v1-9-composite:build
```

