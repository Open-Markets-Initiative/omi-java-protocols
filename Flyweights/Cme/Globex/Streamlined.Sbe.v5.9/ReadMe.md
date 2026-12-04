# CME Group Streamlined Market Data Sbe v5.9

Generated Java Flyweights parser for Cme Streamlined Market Data Sbe v5.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [CME Globex](..).

## Usage

Gradle project `:flyweights-cme-globex-streamlined-sbe-v5-9` builds package `omi.flyweights.cme.globex.streamlined.sbe.v5_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdminLogin` | `messages.application` |  | 1 |
| `AdminLogout` | `messages.application` |  | 180 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Md Incremental Refresh Eris 351: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Eris 353: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Eris Reference Data And Daily Statistics: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Indices: 'Incremental Refresh Indices Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md Incremental Refresh Ot C 356: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Ot C 366: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Trade Blocks 340: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Trade Blocks 349: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Trade Blocks 365: its layout is not one the Classes target can lay out either
- Md Instrument Definition Eris: its layout is not one the Classes target can lay out either
- Md Instrument Definition Indices: 'Inst Attrib Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Md News Indices: 'News Indices Related Sym Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Request: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-globex-streamlined-sbe-v5-9:build
```

