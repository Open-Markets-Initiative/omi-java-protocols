# Miami International Holdings Depth Of Market Mach v1.3.c

Generated Java Flyweights parser for Miax Depth Of Market Mach v1.3.c.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Pearl Equities](..).

## Usage

Gradle project `:flyweights-miax-pearlequities-depthofmarket-mach-v1-3-c` builds package `omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'\u0014'` | 33 |
| `DeleteOrderMessage` | `messages.application` | `'\u0017'` | 16 |
| `EndOfRefreshNotificationMessage` | `messages.application` | `'E'` | 1 |
| `LoginRequest` | `messages.session` | `'l'` | 27+ |
| `LoginResponse` | `messages.session` | `'r'` | 1+ |
| `ModifyOrderMessage` | `messages.application` | `'\u0015'` | 29 |
| `OrderExecutionMessage` | `messages.application` | `'\u0018'` | 37 |
| `RefreshRequestMessage` | `messages.application` | `'R'` | 1 |
| `RefreshResponseMessage` | `messages.application` | `'r'` | 8 |
| `RetransmissionRequest` | `messages.session` | `'a'` | 16 |
| `SecurityTradingStatusNotificationMessage` | `messages.application` | `'\u0004'` | 11 |
| `SymbolClearMessage` | `messages.application` | `'\u0005'` | 8 |
| `SymbolUpdateMessage` | `messages.application` | `'\u0001'` | 41 |
| `SynchronizationComplete` | `messages.session` | `'c'` | 1 |
| `SystemStateMessage` | `messages.application` | `'S'` | 14 |
| `SystemTimeMessage` | `messages.application` | `'1'` | 4 |
| `TradeCancelMessage` | `messages.application` | `'\u000B'` | 29 |
| `TradeMessage` | `messages.application` | `'\n'` | 30 |
| `TradingSessionUpdate` | `messages.session` | `'u'` | 2 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Goodbye Packet: 'Logout Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Request: 'Logout Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Test Packet: 'Test Text' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-pearlequities-depthofmarket-mach-v1-3-c:build
```

