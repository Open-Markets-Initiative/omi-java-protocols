# Bitnomial Pricefeed Btp v3

Generated Java Flyweights parser for Bitnomial Pricefeed Btp v3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Bitnomial Exchange](..).

## Usage

Gradle project `:flyweights-bitnomial-bitnomialexchange-pricefeed-btp-v3` builds package `omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BlockTrade` | `messages.application` | `'X'` | 28 |
| `DisconnectMessage` | `messages.application` |  | 9 |
| `Level` | `messages.application` | `'L'` | 29 |
| `LoginLogoutReject` | `messages.application` | `'R'` | 1 |
| `LoginRequest` | `messages.application` | `'L'` | 41 |
| `LogoutRequest` | `messages.application` | `'K'` | 1 |
| `MarketStateMessage` | `messages.application` |  | 17 |
| `Trade` | `messages.application` | `'T'` | 29 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Book: 'Bid Levels' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bitnomial-bitnomialexchange-pricefeed-btp-v3:build
```

