# CME Group Streamlined Market Data Sbe v5.9

Generated Java Flyweights parser for Cme Streamlined Market Data Sbe v5.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [CME Globex](..).

## Usage

Gradle project `:flyweights-cme-globex-streamlined-sbe-v5-9` builds package `omi.flyweights.cme.globex.streamlined.sbe.v5_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdminLogin` | `messages.application` |  | 1 |
| `AdminLogout` | `messages.application` |  | 180 |
| `MdIncrementalRefreshIndices` | `messages.application` |  | 16+ |
| `MdInstrumentDefinitionIndices` | `messages.application` |  | 71+ |
| `MdNewsIndices` | `messages.application` |  | 66+ |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Md Incremental Refresh Eris: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Eris Original: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Eris Reference Data And Daily Statistics: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Otc: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Otc Original: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Trade Blocks: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Trade Blocks Legacy: its layout is not one the Classes target can lay out either
- Md Incremental Refresh Trade Blocks Original: its layout is not one the Classes target can lay out either
- Md Instrument Definition Eris: its layout is not one the Classes target can lay out either
- Quote Request: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-globex-streamlined-sbe-v5-9:build
```

