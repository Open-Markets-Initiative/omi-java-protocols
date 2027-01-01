# Imperative Execution Intelligent Cross Udp Rerequest Aspen v1.08

Generated Java Flyweights parser for Imperative Intelligent Cross Udp Rerequest Aspen v1.08.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Intelligent Cross](..).

## Usage

Gradle project `:flyweights-imperative-intelligentcross-rerequest-aspen-v1-08` builds package `omi.flyweights.imperative.intelligentcross.rerequest.aspen.v1_08`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `RerequestPacket` | `messages.session` |  | 20 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-imperative-intelligentcross-rerequest-aspen-v1-08:build
```

