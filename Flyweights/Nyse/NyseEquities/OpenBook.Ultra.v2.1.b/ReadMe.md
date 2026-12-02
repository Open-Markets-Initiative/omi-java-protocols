# New York Stock Exchange Open Book Ultra v2.1.b

Generated Java Flyweights parser for Nyse Open Book Ultra v2.1.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [New York Stock Exchange Equities](..).

## Usage

Gradle project `:flyweights-nyse-nyseequities-openbook-ultra-v2-1-b` builds package `omi.flyweights.nyse.nyseequities.openbook.ultra.v2_1_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BookRefreshRequestMessage` | `messages.application` |  | 36 |
| `ExtendedBookRefreshRequestMessage` | `messages.application` |  | 26 |
| `HeartbeatResponseMessage` | `messages.application` |  | 20 |
| `RequestResponseMessage` | `messages.application` |  | 28 |
| `RetransmissionRequestMessage` | `messages.application` |  | 28 |
| `SequenceNumberResetMessage` | `messages.application` |  | 4 |
| `SymbolIndexMappingRequestMessage` | `messages.application` |  | 24 |
| `SymbolIndexMappingResponseMessage` | `messages.application` |  | 16 |
| `UnavailableMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Delta Update Message: 'Delta Update Message Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Delta Update Message Body: 'Delta Price Point' is not a field of fixed width and position, which is all Flyweights reads yet
- Delta Update Messages: 'Delta Update Message' is counted by a field that is not an integer of its own message
- Full Update Message: 'Full Update Message Body' is not a field of fixed width and position, which is all Flyweights reads yet
- Full Update Message Body: 'Full Price Point' is not a field of fixed width and position, which is all Flyweights reads yet
- Full Update Messages: 'Full Update Message' is counted by a field that is not an integer of its own message

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-nyseequities-openbook-ultra-v2-1-b:build
```

