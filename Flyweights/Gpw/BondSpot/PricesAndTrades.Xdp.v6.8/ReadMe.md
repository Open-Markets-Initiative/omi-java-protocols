# Giełda Papierów Wartościowych w Warszawie BondSpot Prices and Trades Xdp v6.8

Generated Java Flyweights parser for Gpw BondSpot Prices and Trades Xdp v6.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BondSpot](..).

## Usage

Gradle project `:flyweights-gpw-bondspot-pricesandtrades-xdp-v6-8` builds package `omi.flyweights.gpw.bondspot.pricesandtrades.xdp.v6_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `PriceUpdateMessage` | `messages.application` |  | 40 |
| `TradeFullInformationMessage` | `messages.application` |  | 272 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-gpw-bondspot-pricesandtrades-xdp-v6-8:build
```

