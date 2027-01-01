# Aquis Exchange Aquis Trading Protocol Atp v4.2

Generated Java Flyweights parser for Aquis Aquis Trading Protocol Atp v4.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Aquis Equities](..).

## Usage

Gradle project `:flyweights-aquis-aquisequities-tradingprotocol-atp-v4-2` builds package `omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `IcebergOrderRefreshMessage` | `messages.application` | `'\u0017'` | 16 |
| `IoiAddMessage` | `messages.application` | `'\u001B'` | 99 |
| `IoiFirmupMessage` | `messages.application` | `'\u001D'` | 29 |
| `IoiInviteMessage` | `messages.application` | `'\u001C'` | 36 |
| `LoginMessage` | `messages.application` | `'\u0001'` | 40 |
| `LoginResponseMessage` | `messages.application` | `'\u0002'` | 5 |
| `LogoutMessage` | `messages.application` | `'\u0004'` | 33 |
| `OrderAddExtendedMessage` | `messages.application` | `'\u0015'` | 78 |
| `OrderAddMessage` | `messages.application` | `'\u0005'` | 43 |
| `OrderCancelMessage` | `messages.application` | `'\u0007'` | 28 |
| `OrderModifyExtendedMessage` | `messages.application` | `'\u0016'` | 57 |
| `OrderModifyMessage` | `messages.application` | `'\t'` | 41 |
| `TradeBustMessage` | `messages.application` | `'\f'` | 29 |
| `TradeCaptureMessage` | `messages.application` | `'\u0011'` | 27 |
| `TradeCaptureResponseMessage` | `messages.application` | `'\u0012'` | 19 |
| `TradeMessage` | `messages.application` | `'\u000B'` | 42 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Order Add Response Message: its layout is not one the Classes target can lay out either
- Order Cancel Response Message: its layout is not one the Classes target can lay out either
- Order Modify Response Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-aquis-aquisequities-tradingprotocol-atp-v4-2:build
```

