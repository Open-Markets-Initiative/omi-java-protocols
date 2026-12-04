# Miami International Holdings Liquidity Feed Mach v1.2.a

Generated Java Flyweights parser for Miax Liquidity Feed Mach v1.2.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Pearl Options](..).

## Usage

Gradle project `:flyweights-miax-pearloptions-liquidityfeed-mach-v1-2-a` builds package `omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_2_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfRefreshNotificationMessage` | `messages.application` | `'E'` | 1 |
| `OrderCloseMessage` | `messages.application` | `'x'` | 12 |
| `OrderMessage` | `messages.application` | `'F'` | 43 |
| `RefreshRequestMessage` | `messages.application` | `'R'` | 1 |
| `SystemStateMessage` | `messages.application` | `'S'` | 17 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `UnderlyingTradingStatusNotificationMessage` | `messages.application` | `'H'` | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Refresh Response Message: its layout is not one the Classes target can lay out either
- Series Update Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-pearloptions-liquidityfeed-mach-v1-2-a:build
```

