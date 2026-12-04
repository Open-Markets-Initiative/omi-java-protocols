# Athens Exchange Group Iocp Control Channel Iocp v5.1

Generated Java Flyweights parser for Athex Iocp Control Channel Iocp v5.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [OASIS](..).

## Usage

Gradle project `:flyweights-athex-oasis-controlchannel-iocp-v5-1` builds package `omi.flyweights.athex.oasis.controlchannel.iocp.v5_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClientChannelStatusMessage` | `messages.session` |  | 5 |
| `ClientCloseConnectionMessage` | `messages.session` |  | 5 |
| `ClientRetransmissionMessage` | `messages.session` |  | 19 |
| `ClientTransmissionMessage` | `messages.session` |  | 10 |
| `ServerAuthenticationChallengeMessage` | `messages.session` |  | 8 |
| `ServerChannelStatusMessage` | `messages.session` |  | 7 |
| `ServerCloseConnectionMessage` | `messages.session` |  | 7 |
| `ServerGeneralErrorMessage` | `messages.session` |  | 7 |
| `ServerGeneralNotificationMessage` | `messages.session` |  | 11 |
| `ServerLoginMessage` | `messages.session` |  | 6 |
| `ServerRetransmissionMessage` | `messages.session` |  | 19 |
| `ServerTransmissionMessage` | `messages.session` |  | 11 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Client Login Message: 'Usernamehash' is a Struct field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-athex-oasis-controlchannel-iocp-v5-1:build
```

