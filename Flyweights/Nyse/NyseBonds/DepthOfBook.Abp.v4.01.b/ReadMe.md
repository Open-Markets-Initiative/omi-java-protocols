# New York Stock Exchange DepthOfBook Abp v4.01.b

Generated Java Flyweights parser for Nyse DepthOfBook Abp v4.01.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse Bonds](..).

## Usage

Gradle project `:flyweights-nyse-nysebonds-depthofbook-abp-v4-01-b` builds package `omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'N'` | 76 |
| `DeleteOrderMessage` | `messages.application` | `'K'` | 60 |
| `HeartbeatResponseMessage` | `messages.session` | `'H'` | 1 |
| `LoginAcceptedMessage` | `messages.application` | `'Q'` | 6 |
| `LoginMessage` | `messages.session` | `'L'` | 34 |
| `LoginRejectedMessage` | `messages.application` | `'R'` | 2 |
| `LogoffMessage` | `messages.session` | `'O'` | 1 |
| `ModifyOrderMessage` | `messages.application` | `'C'` | 76 |
| `SystemEventMessage` | `messages.application` | `'Y'` | 52 |
| `TestRequestMessage` | `messages.session` | `'T'` | 21 |
| `TestResponseMessage` | `messages.application` | `'S'` | 20 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Imbalance Message: 'Auction Time' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-nysebonds-depthofbook-abp-v4-01-b:build
```

