# Miami International Holdings Depth Of Market Mach v1.3.a

Generated Java Flyweights parser for Miax Depth Of Market Mach v1.3.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Pearl Equities](..).

## Usage

Gradle project `:flyweights-miax-pearlequities-depthofmarket-mach-v1-3-a` builds package `omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'\u0014'` | 33 |
| `DeleteOrderMessage` | `messages.application` | `'\u0017'` | 16 |
| `ModifyOrderMessage` | `messages.application` | `'\u0015'` | 29 |
| `OrderExecutionMessage` | `messages.application` | `'\u0018'` | 37 |
| `SecurityTradingStatusNotificationMessage` | `messages.application` | `'\u0004'` | 11 |
| `SymbolClearMessage` | `messages.application` | `'\u0005'` | 8 |
| `SymbolUpdateMessage` | `messages.application` | `'\u0001'` | 41 |
| `SystemStateMessage` | `messages.application` | `'S'` | 14 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TradeCancelMessage` | `messages.application` | `'\u000B'` | 29 |
| `TradeMessage` | `messages.application` | `'\n'` | 30 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-pearlequities-depthofmarket-mach-v1-3-a:build
```

