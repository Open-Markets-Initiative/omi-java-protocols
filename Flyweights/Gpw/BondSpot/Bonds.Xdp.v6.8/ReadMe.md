# Giełda Papierów Wartościowych w Warszawie BondSpot Bonds Xdp v6.8

Generated Java Flyweights parser for Gpw BondSpot Bonds Xdp v6.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BondSpot](..).

## Usage

Gradle project `:flyweights-gpw-bondspot-bonds-xdp-v6-8` builds package `omi.flyweights.gpw.bondspot.bonds.xdp.v6_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `YieldToMaturityMessage` | `messages.application` |  | 44 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Accrued Interest Message: 'Accrued Interest Group' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Interest For Settlement Day Message: 'Settlement Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-gpw-bondspot-bonds-xdp-v6-8:build
```

