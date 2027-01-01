# New York Stock Exchange Stream Protocol PillarStream v1.1.7

Generated Java Flyweights parser for Nyse Stream Protocol PillarStream v1.1.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Options](..).

## Usage

Gradle project `:flyweights-nyse-options-streamprotocol-pillarstream-v1-1-7` builds package `omi.flyweights.nyse.options.streamprotocol.pillarstream.v1_1_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClientSeqMsg` | `messages.session` |  | 36+ |
| `Close` | `messages.session` |  | 12 |
| `CloseResponse` | `messages.session` |  | 13 |
| `Heartbeat` | `messages.session` |  | 4 |
| `LoginMessage` | `messages.session` |  | 76 |
| `LoginResponse` | `messages.session` |  | 21 |
| `Open` | `messages.session` |  | 30 |
| `OpenResponse` | `messages.session` |  | 14 |
| `ServerSeqMsg` | `messages.session` |  | 36+ |
| `StreamAvail` | `messages.session` |  | 21 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-options-streamprotocol-pillarstream-v1-1-7:build
```

