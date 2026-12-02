# Investors Exchange Session Sbe v1.01

Generated Java Flyweights parser for Iex Session Sbe v1.01.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [IEX Options](..).

## Usage

Gradle project `:flyweights-iex-iexoptions-session-sbe-v1-01` builds package `omi.flyweights.iex.iexoptions.session.sbe.v1_01`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginRequestMessage` | `messages.application` |  | 48 |
| `LoginResponseMessage` | `messages.application` |  | 17 |
| `SequencedMessageHeaderMessage` | `messages.application` |  | 20 |
| `SubsessionJoinMessage` | `messages.application` |  | 16 |
| `SubsessionJoinResponseMessage` | `messages.application` |  | 9 |
| `SubsessionLeaveMessage` | `messages.application` |  | 8 |
| `SubsessionLeaveResponseMessage` | `messages.application` |  | 9 |
| `TerminateMessage` | `messages.application` |  | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Client Session Message: its layout is not one the Classes target can lay out either
- Gateway Heartbeat Message: 'Sub Sessions Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Server Session Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-iex-iexoptions-session-sbe-v1-01:build
```

