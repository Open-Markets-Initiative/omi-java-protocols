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
| `SymbolClearMessage` | `messages.application` | `'s'` | 8 |
| `TradingStatusMessage` | `messages.application` | `'H'` | 12 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Add Order Expanded: 'Quantity' is a TextInteger field, which Flyweights does not read yet
- Add Order Message: 'Shares Short' is a TextInteger field, which Flyweights does not read yet
- Add Order Message Long Form: 'Shares Long' is a TextInteger field, which Flyweights does not read yet
- Auction Summary Message: 'Price Long' is a TextDecimal field, which Flyweights does not read yet
- Auction Update Message: 'Reference Price' is a TextDecimal field, which Flyweights does not read yet
- Order Cancel Message: 'Cancelled Shares Short' is a TextInteger field, which Flyweights does not read yet
- Order Cancel Message Long Form: 'Cancelled Shares Long' is a TextInteger field, which Flyweights does not read yet
- Order Executed Message: 'Executed Shares Short' is a TextInteger field, which Flyweights does not read yet
- Order Executed Message Long Form: 'Executed Shares Long' is a TextInteger field, which Flyweights does not read yet
- Statistics Message: 'Price Long' is a TextDecimal field, which Flyweights does not read yet
- Trade Message: 'Shares Short' is a TextInteger field, which Flyweights does not read yet
- Trade Message Extended Form: 'Shares Extended' is a TextInteger field, which Flyweights does not read yet
- Trade Message Long Form: 'Shares Long' is a TextInteger field, which Flyweights does not read yet
- Trade Message Unknown Symbol: 'Shares Extended' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-bxeequities-tcpdepthofbook-asciipitch-v4-16:build
```

