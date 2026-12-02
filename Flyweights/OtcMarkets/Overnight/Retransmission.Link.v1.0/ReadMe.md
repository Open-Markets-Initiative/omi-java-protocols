# OTC Markets Group OTC Retransmission Link v1.0

Generated Java Flyweights parser for OtcMarkets OTC Retransmission Link v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [OTC Link Overnight OTC](..).

## Usage

Gradle project `:flyweights-otcmarkets-overnight-retransmission-link-v1-0` builds package `omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfSpinMessage` | `messages.application` | `'\f'` | 17 |
| `EnhancedSpinRequestMessage` | `messages.application` | `'t'` | 4 |
| `EnhancedSpinResponseMessage` | `messages.application` | `'d'` | 9 |
| `HeartbeatMessage` | `messages.application` | `'h'` | 4 |
| `ImbalanceMessage` | `messages.application` | `'\u001C'` | 52 |
| `LoginRequestMessage` | `messages.application` | `'l'` | 32 |
| `LoginResponseMessage` | `messages.application` | `'a'` | 17 |
| `OrderAddMessage` | `messages.application` | `'\u0015'` | 52 |
| `OrderDeleteMessage` | `messages.application` | `'\u0017'` | 18 |
| `OrderExecutionMessage` | `messages.application` | `'\u0018'` | 34 |
| `OrderExecutionWithPriceMessage` | `messages.application` | `'\u0019'` | 42 |
| `OrderUpdateMessage` | `messages.application` | `'\u0016'` | 32 |
| `RetransmissionRequestMessage` | `messages.application` | `'r'` | 9 |
| `RetransmissionResponseMessage` | `messages.application` | `'b'` | 9 |
| `SecurityMessage` | `messages.application` | `'\t'` | 33 |
| `SpinRequestMessage` | `messages.application` | `'s'` | 4 |
| `SpinResponseMessage` | `messages.application` | `'c'` | 5 |
| `StartOfSpinMessage` | `messages.application` | `'\u000B'` | 13 |
| `SystemRecoveryEventMessage` | `messages.application` | `'J'` | 17 |
| `TopOfBookMessage` | `messages.application` | `'\u001B'` | 43 |
| `TradeMessage` | `messages.application` | `'\u001A'` | 47 |
| `TradingSessionMessage` | `messages.application` | `'\u0014'` | 9 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-otcmarkets-overnight-retransmission-link-v1-0:build
```

