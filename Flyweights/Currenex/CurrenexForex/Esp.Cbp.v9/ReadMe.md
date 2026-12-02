# Currenex Executable Streaming Prices Cbp v9

Generated Java Flyweights parser for Currenex Executable Streaming Prices Cbp v9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Currenex Forex](..).

## Usage

Gradle project `:flyweights-currenex-currenexforex-esp-cbp-v9` builds package `omi.flyweights.currenex.currenexforex.esp.cbp.v9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Heartbeat` | `messages.application` | `'C'` | 4 |
| `InstrumentInfo` | `messages.application` | `'D'` | 35 |
| `InstrumentInfoAck` | `messages.application` | `'E'` | 6 |
| `Logon` | `messages.application` | `'A'` | 44 |
| `Logout` | `messages.application` | `'B'` | 27 |
| `PriceCancelMessage` | `messages.application` | `'I'` | 6 |
| `PriceMessage` | `messages.application` | `'H'` | 32 |
| `RejectMessage` | `messages.application` | `'K'` | 55 |
| `SubscriptionReply` | `messages.application` | `'G'` | 57 |
| `SubscriptionRequest` | `messages.application` | `'F'` | 8 |
| `TradeTickerMessage` | `messages.application` | `'J'` | 15 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-currenex-currenexforex-esp-cbp-v9:build
```

