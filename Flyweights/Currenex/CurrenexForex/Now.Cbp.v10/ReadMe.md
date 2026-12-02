# Currenex Now Forex Market Data Cbp v10

Generated Java Flyweights parser for Currenex Now Forex Market Data Cbp v10.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Currenex Forex](..).

## Usage

Gradle project `:flyweights-currenex-currenexforex-now-cbp-v10` builds package `omi.flyweights.currenex.currenexforex.now.cbp.v10`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartBeatMessage` | `messages.application` | `'C'` | 4 |
| `InstrumentInfo` | `messages.application` | `'D'` | 35 |
| `InstrumentInfoAckMessage` | `messages.application` | `'E'` | 6 |
| `LogonMessage` | `messages.application` | `'A'` | 44 |
| `LogoutMessage` | `messages.application` | `'B'` | 27 |
| `MassSubscriptionReplyMessage` | `messages.application` | `'Z'` | 55 |
| `MassSubscriptionRequestMessage` | `messages.application` | `'Y'` | 8 |
| `MidActivityIndicatorMessage` | `messages.application` | `'x'` | 3 |
| `PaidGivenMessage` | `messages.application` | `'k'` | 16 |
| `RejectMessage` | `messages.application` | `'K'` | 55 |
| `SubscriptionReplyMessage` | `messages.application` | `'G'` | 57 |
| `SubscriptionRequestMessage` | `messages.application` | `'X'` | 10 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Depth Of Book Message: 'Level' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Wamr With Confidence Factor Message: 'Conf Factor 75' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-currenex-currenexforex-now-cbp-v10:build
```

