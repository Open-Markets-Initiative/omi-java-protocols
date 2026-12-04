# AsiaNext Aquis Trading Protocol Atp v1.2

Generated Java Flyweights parser for AsiaNext Aquis Trading Protocol Atp v1.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [AsiaNext Derivatives](..).

## Usage

Gradle project `:flyweights-asianext-asianextderivatives-tradingprotocol-atp-v1-2` builds package `omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginMessage` | `messages.application` | `'\u0001'` | 44 |
| `LoginResponseMessage` | `messages.application` | `'\u0002'` | 9 |
| `LogoutMessage` | `messages.application` | `'\u0004'` | 33 |
| `OrderAddExtendedMessage` | `messages.application` | `'\u0015'` | 71 |
| `OrderAddMessage` | `messages.application` | `'\u0005'` | 46 |
| `OrderCancelMessage` | `messages.application` | `'\u0007'` | 32 |
| `OrderModifyExtendedMessage` | `messages.application` | `'\u0016'` | 61 |
| `OrderModifyMessage` | `messages.application` | `'\t'` | 45 |
| `QuoteAddMessage` | `messages.application` | `'\r'` | 31 |
| `QuoteCancelMessage` | `messages.application` | `'\u000F'` | 10 |
| `QuoteModifyMessage` | `messages.application` | `'\u000E'` | 22 |
| `QuoteRequestMessage` | `messages.application` | `'\u001E'` | 37 |
| `QuoteRequestNotificationMessage` | `messages.application` | `'\u001F'` | 35 |
| `TradeBustMessage` | `messages.application` | `'\f'` | 37 |
| `TradeMessage` | `messages.application` | `'\u000B'` | 52 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Order Add Response Message: its layout is not one the Classes target can lay out either
- Order Cancel Response Message: its layout is not one the Classes target can lay out either
- Order Modify Response Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-asianext-asianextderivatives-tradingprotocol-atp-v1-2:build
```

