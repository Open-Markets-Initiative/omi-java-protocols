# Chicago Board Options Exchange Multicast Depth Of Book Spin v1.0.6

Generated Java Flyweights parser for Cboe Multicast Depth Of Book Spin v1.0.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Japan](..).

## Usage

Gradle project `:flyweights-cboe-cxjequities-multicastdepthofbook-spin-v1-0-6` builds package `omi.flyweights.cboe.cxjequities.multicastdepthofbook.spin.v1_0_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` |  | 36 |
| `LoginMessage` | `messages.application` |  | 20 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `SpinFinishedMessage` | `messages.application` |  | 4 |
| `SpinImageAvailableMessage` | `messages.application` |  | 4 |
| `SpinRequestMessage` | `messages.application` |  | 4 |
| `SpinResponseMessage` | `messages.application` |  | 9 |
| `TradingStatusMessage` | `messages.application` |  | 16 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cxjequities-multicastdepthofbook-spin-v1-0-6:build
```

