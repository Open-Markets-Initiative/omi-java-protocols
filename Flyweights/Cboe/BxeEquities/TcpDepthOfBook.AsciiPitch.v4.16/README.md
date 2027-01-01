# Chicago Board Options Exchange Tcp Depth Of Book AsciiPitch v4.16

Generated Java Flyweights parser for Cboe Tcp Depth Of Book AsciiPitch v4.16.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe BXE](..).

## Usage

Gradle project `:flyweights-cboe-bxeequities-tcpdepthofbook-asciipitch-v4-16` builds package `omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderExpanded` | `messages.application` | `'t'` | 55 |
| `AddOrderMessage` | `messages.application` | `'A'` | 36 |
| `AddOrderMessageLongForm` | `messages.application` | `'c'` | 51 |
| `AuctionSummaryMessage` | `messages.application` | `'j'` | 38 |
| `AuctionUpdateMessage` | `messages.application` | `'l'` | 59 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 18 |
| `OrderCancelMessageLongForm` | `messages.application` | `'x'` | 22 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 34 |
| `OrderExecutedMessageLongForm` | `messages.application` | `'e'` | 38 |
| `StatisticsMessage` | `messages.application` | `'Z'` | 29 |
| `SymbolClearMessage` | `messages.application` | `'s'` | 8 |
| `TradeMessage` | `messages.application` | `'P'` | 52 |
| `TradeMessageExtendedForm` | `messages.application` | `'O'` | 89 |
| `TradeMessageLongForm` | `messages.application` | `'q'` | 67 |
| `TradeMessageUnknownSymbol` | `messages.application` | `'k'` | 93 |
| `TradingStatusMessage` | `messages.application` | `'H'` | 12 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-bxeequities-tcpdepthofbook-asciipitch-v4-16:build
```

