# Giełda Papierów Wartościowych w Warszawie BondSpot Market Information Xdp v6.8

Generated Java Flyweights parser for Gpw BondSpot Market Information Xdp v6.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BondSpot](..).

## Usage

Gradle project `:flyweights-gpw-bondspot-marketinformation-xdp-v6-8` builds package `omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClassStateChangeMessage` | `messages.application` |  | 24 |
| `CollarsMessage` | `messages.application` |  | 32 |
| `EndReferentialMessage` | `messages.application` |  | 4 |
| `MailMessage` | `messages.application` |  | 1098 |
| `SessionSummaryMessage` | `messages.application` |  | 260 |
| `StartReferentialMessage` | `messages.application` |  | 4 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Referential Message: 'Depositary List' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Session Timetable Message: 'Class Phase' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-gpw-bondspot-marketinformation-xdp-v6-8:build
```

