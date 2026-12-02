# CME Group Derived Market Data Sbe v12.0

Generated Java Flyweights parser for Cme Derived Market Data Sbe v12.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [CME Globex](..).

## Usage

Gradle project `:flyweights-cme-globex-derived-sbe-v12-0` builds package `omi.flyweights.cme.globex.derived.sbe.v12_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `GlobalDayRoll` | `messages.application` |  | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Md Incremental Refresh Spectrum: 'Incremental Refresh Spectrum Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Ticker: 'Incremental Refresh Ticker Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Snapshot Refresh Spectrum: 'Snapshot Refresh Spectrum Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Snapshot Refresh Ticker: 'Snapshot Refresh Ticker Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-globex-derived-sbe-v12-0:build
```

