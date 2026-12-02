# Tradelogiq Markets Inc. Omega Tcp Level 2 Itch v2.01

Generated Java Flyweights parser for Tradelogiq Omega Tcp Level 2 Itch v2.01.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Omega ATS](..).

## Usage

Gradle project `:flyweights-tradelogiq-omegaats-tcplevel2-itch-v2-01` builds package `omi.flyweights.tradelogiq.omegaats.tcplevel2.itch.v2_01`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 27 |
| `CrossTradeMessage` | `messages.application` | `'Q'` | 31 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 19 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 15 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 27 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 31 |
| `OrderReplaceMessage` | `messages.application` | `'U'` | 27 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 39 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 11 |
| `TradeAmendMessage` | `messages.application` | `'M'` | 39 |
| `TradeBustMessage` | `messages.application` | `'B'` | 15 |
| `TradeMessage` | `messages.application` | `'P'` | 31 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Extended Stock Directory Message: 'Expiry Date' is a TextClock field, which Flyweights does not read yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tradelogiq-omegaats-tcplevel2-itch-v2-01:build
```

