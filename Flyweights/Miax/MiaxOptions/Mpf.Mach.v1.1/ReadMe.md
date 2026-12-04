# Miami International Holdings MIAX Product Feed Mach v1.1

Generated Java Flyweights parser for Miax MIAX Product Feed Mach v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Options](..).

## Usage

Gradle project `:flyweights-miax-miaxoptions-mpf-mach-v1-1` builds package `omi.flyweights.miax.miaxoptions.mpf.mach.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfRefreshNotificationMessage` | `messages.application` | `'E'` | 1 |
| `IndexValueMessage` | `messages.application` | `'I'` | 13 |
| `RefreshRequestMessage` | `messages.application` | `'R'` | 1 |
| `SyntheticFutureValueMessage` | `messages.application` | `'Z'` | 24 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Refresh Response Message: its layout is not one the Classes target can lay out either
- Symbol Definition Message: 'Settlement Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-miaxoptions-mpf-mach-v1-1:build
```

