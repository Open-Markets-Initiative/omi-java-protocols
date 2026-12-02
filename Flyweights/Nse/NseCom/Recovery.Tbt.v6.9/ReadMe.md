# National Stock Exchange of India Ltd Mtbt Tick Data Recovery Tbt v6.9

Generated Java Flyweights parser for Nse Mtbt Tick Data Recovery Tbt v6.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [NSE Commodity Derivatives](..).

## Usage

Gradle project `:flyweights-nse-nsecom-recovery-tbt-v6-9` builds package `omi.flyweights.nse.nsecom.recovery.tbt.v6_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `HeartbeatMessage` | `messages.application` | `'Z'` | 4 |
| `TickDataRecoveryRequestMessage` | `messages.application` | `'R'` | 10 |
| `TickDataRecoveryResponseMessage` | `messages.application` | `'Y'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- New Order Message: 'Order Id' is a Float field, which Flyweights does not read yet
- New Spread Order Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Order Cancellation Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Order Modification Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Spread Order Cancellation Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Spread Order Modification Message: 'Order Id' is a Float field, which Flyweights does not read yet
- Spread Trade Message: 'Buy Order Id' is a Float field, which Flyweights does not read yet
- Trade Cancel Message: 'Buy Order Id' is a Float field, which Flyweights does not read yet
- Trade Message: 'Buy Order Id' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nse-nsecom-recovery-tbt-v6-9:build
```

