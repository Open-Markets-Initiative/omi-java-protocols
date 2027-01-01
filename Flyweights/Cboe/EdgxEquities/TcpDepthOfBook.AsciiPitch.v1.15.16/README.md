# Chicago Board Options Exchange Tcp Depth Of Book AsciiPitch v1.15.16

Generated Java Flyweights parser for Cboe Tcp Depth Of Book AsciiPitch v1.15.16.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edgx Equities](..).

## Usage

Gradle project `:flyweights-cboe-edgxequities-tcpdepthofbook-asciipitch-v1-15-16` builds package `omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderExtendedMessage` | `messages.application` | `'1'` | 47 |
| `AddOrderLongMessage` | `messages.application` | `'d'` | 43 |
| `AddOrderShortMessage` | `messages.application` | `'A'` | 36 |
| `AuctionSummaryMessage` | `messages.application` | `'J'` | 29 |
| `AuctionUpdateMessage` | `messages.application` | `'I'` | 59 |
| `ExtendedAuctionSummaryMessage` | `messages.application` | `'4'` | 33 |
| `ExtendedAuctionUpdateMessage` | `messages.application` | `'3'` | 71 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 18 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 30 |
| `RetailPriceImprovementMessage` | `messages.application` | `'R'` | 9 |
| `SymbolClearMessage` | `messages.application` | `'s'` | 8 |
| `TimeReferenceMessage` | `messages.application` | `'T'` | 28 |
| `TradeBreakMessage` | `messages.application` | `'B'` | 12 |
| `TradeExtendedMessage` | `messages.application` | `'2'` | 53 |
| `TradeLongMessage` | `messages.application` | `'r'` | 49 |
| `TradeShortMessage` | `messages.application` | `'P'` | 47 |
| `TradingStatusMessage` | `messages.application` | `'H'` | 12 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxequities-tcpdepthofbook-asciipitch-v1-15-16:build
```

