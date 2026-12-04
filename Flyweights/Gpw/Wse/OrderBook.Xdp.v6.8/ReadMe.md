# Giełda Papierów Wartościowych w Warszawie Warsaw Stock Exchange Order Book Xdp v6.8

Generated Java Flyweights parser for Gpw Warsaw Stock Exchange Order Book Xdp v6.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Warsaw Stock Exchange](..).

## Usage

Gradle project `:flyweights-gpw-wse-orderbook-xdp-v6-8` builds package `omi.flyweights.gpw.wse.orderbook.xdp.v6_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `OrderBookRetransmissionDelimiterMessage` | `messages.application` |  | 12 |
| `OrderUpdateMarketSheetMessage` | `messages.application` |  | 60 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-gpw-wse-orderbook-xdp-v6-8:build
```

