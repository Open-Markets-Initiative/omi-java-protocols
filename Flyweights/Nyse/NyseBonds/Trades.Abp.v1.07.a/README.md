# New York Stock Exchange Trades Abp v1.07.a

Generated Java Flyweights parser for Nyse Trades Abp v1.07.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nyse Bonds](..).

## Usage

Gradle project `:flyweights-nyse-nysebonds-trades-abp-v1-07-a` builds package `omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatResponseMessage` | `messages.session` | `'H'` | 1 |
| `LastSaleMessage` | `messages.application` | `'X'` | 64 |
| `LoginAcceptedMessage` | `messages.application` | `'Q'` | 6 |
| `LoginMessage` | `messages.session` | `'L'` | 40 |
| `LoginRejectedMessage` | `messages.application` | `'R'` | 2 |
| `LogoffMessage` | `messages.session` | `'O'` | 1 |
| `NyseBondClosingPriceMessage` | `messages.application` | `'Z'` | 64 |
| `TestRequestMessage` | `messages.session` | `'T'` | 21 |
| `TestResponseMessage` | `messages.application` | `'S'` | 20 |
| `TradeBustOrCorrectionMessage` | `messages.application` | `'U'` | 64 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nyse-nysebonds-trades-abp-v1-07-a:build
```

