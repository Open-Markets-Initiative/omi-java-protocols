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
| `RetailPriceImprovementMessage` | `messages.application` | `'R'` | 9 |
| `SymbolClearMessage` | `messages.application` | `'s'` | 8 |
| `TradeBreakMessage` | `messages.application` | `'B'` | 12 |
| `TradingStatusMessage` | `messages.application` | `'H'` | 12 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Order Extended Message: 'Shares Short' is a TextInteger field, which Flyweights does not read yet
- Add Order Long Message: 'Shares Short' is a TextInteger field, which Flyweights does not read yet
- Add Order Short Message: 'Shares Short' is a TextInteger field, which Flyweights does not read yet
- Auction Summary Message: 'Price Short' is a TextDecimal field, which Flyweights does not read yet
- Auction Update Message: 'Reference Price Short' is a TextDecimal field, which Flyweights does not read yet
- Extended Auction Summary Message: 'Price Long' is a TextDecimal field, which Flyweights does not read yet
- Extended Auction Update Message: 'Reference Price Long' is a TextDecimal field, which Flyweights does not read yet
- Order Cancel Message: 'Canceled Shares' is a TextInteger field, which Flyweights does not read yet
- Order Executed Message: 'Executed Shares' is a TextInteger field, which Flyweights does not read yet
- Time Reference Message: 'Midnight Reference' is a TextInteger field, which Flyweights does not read yet
- Trade Extended Message: 'Shares Short' is a TextInteger field, which Flyweights does not read yet
- Trade Long Message: 'Shares Short' is a TextInteger field, which Flyweights does not read yet
- Trade Short Message: 'Shares Short' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgxequities-tcpdepthofbook-asciipitch-v1-15-16:build
```

