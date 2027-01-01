# Coinbase Tcp v1.2

Generated Java Flyweights parser for Coinbase Tcp v1.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Coinbase Derivatives](..).

## Usage

Gradle project `:flyweights-coinbase-coinbasederivatives-session-tcp-v1-2` builds package `omi.flyweights.coinbase.coinbasederivatives.session.tcp.v1_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `GapFillMessage` | `messages.application` |  | 8 |
| `HeartbeatMessage` | `messages.application` |  | 8 |
| `LoggedOutMessage` | `messages.application` |  | 64 |
| `LogonConfMessage` | `messages.application` |  | 4 |
| `LogonMessage` | `messages.application` |  | 49 |
| `LogoutMessage` | `messages.application` |  | 64 |
| `RejectMessage` | `messages.application` |  | 72 |
| `ResendRequestMessage` | `messages.application` |  | 8 |
| `TestRequestMessage` | `messages.application` |  | 8 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-coinbasederivatives-session-tcp-v1-2:build
```

