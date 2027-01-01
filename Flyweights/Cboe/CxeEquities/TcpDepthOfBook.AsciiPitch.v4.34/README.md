# Chicago Board Options Exchange Tcp Depth Of Book AsciiPitch v4.34

Generated Java Flyweights parser for Cboe Tcp Depth Of Book AsciiPitch v4.34.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe CXE](..).

## Usage

Gradle project `:flyweights-cboe-cxeequities-tcpdepthofbook-asciipitch-v4-34` builds package `omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'K'` | 36 |
| `AddOrderMessageLongForm` | `messages.application` | `'M'` | 51 |
| `AuctionSummaryMessage` | `messages.application` | `'f'` | 38 |
| `AuctionUpdateMessage` | `messages.application` | `'b'` | 59 |
| `OrderCancelMessage` | `messages.application` | `'F'` | 18 |
| `OrderCancelMessageLongForm` | `messages.application` | `'G'` | 22 |
| `OrderExecutedMessage` | `messages.application` | `'N'` | 34 |
| `OrderExecutedMessageLongForm` | `messages.application` | `'g'` | 38 |
| `StatisticsMessage` | `messages.application` | `'Y'` | 29 |
| `SymbolClearMessage` | `messages.application` | `'h'` | 8 |
| `TradeMessage` | `messages.application` | `'V'` | 52 |
| `TradeMessageExtendedForm` | `messages.application` | `'v'` | 89 |
| `TradeMessageLongForm` | `messages.application` | `'W'` | 67 |
| `TradeMessageUnknownSymbol` | `messages.application` | `'w'` | 93 |
| `TradingStatusMessage` | `messages.application` | `'a'` | 12 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cxeequities-tcpdepthofbook-asciipitch-v4-34:build
```

