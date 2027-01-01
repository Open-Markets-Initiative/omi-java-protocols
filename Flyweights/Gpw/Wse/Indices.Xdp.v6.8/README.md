# Giełda Papierów Wartościowych w Warszawie Warsaw Stock Exchange Indices Xdp v6.8

Generated Java Flyweights parser for Gpw Warsaw Stock Exchange Indices Xdp v6.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Warsaw Stock Exchange](..).

## Usage

Gradle project `:flyweights-gpw-wse-indices-xdp-v6-8` builds package `omi.flyweights.gpw.wse.indices.xdp.v6_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `IndexSummaryMessage` | `messages.application` |  | 100 |
| `RealTimeIndexMessage` | `messages.application` |  | 108 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Index Portfolio Message: 'Index Portfolio Component' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-gpw-wse-indices-xdp-v6-8:build
```

