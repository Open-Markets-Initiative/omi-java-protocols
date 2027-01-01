# Miami International Holdings Express Orders Meo v2.7.b

Generated Java Flyweights parser for Miax Express Orders Meo v2.7.b.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Pearl Equities](..).

## Usage

Gradle project `:flyweights-miax-pearlequities-expressorders-meo-v2-7-b` builds package `omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AggressiveSidePurgeRequestMessage` | `messages.application` |  | 55 |
| `AggressiveSidePurgeResponseMessage` | `messages.application` |  | 49 |
| `CancelOrderByExchangeOrderIdRequestMessage` | `messages.application` |  | 54 |
| `CancelOrderByExchangeOrderIdResponseMessage` | `messages.application` |  | 59 |
| `CancelOrderRequestMessage` | `messages.application` |  | 66 |
| `CancelOrderResponseMessage` | `messages.application` |  | 79 |
| `CancelReduceSizeOrderNotificationMessage` | `messages.application` |  | 71 |
| `ExecutionNotificationMessage` | `messages.application` |  | 103 |
| `GoodbyePacket` | `messages.session` | `'G'` | 1+ |
| `LoginRequest` | `messages.session` | `'l'` | 27+ |
| `LoginResponse` | `messages.session` | `'r'` | 1+ |
| `LogoutRequest` | `messages.session` | `'X'` | 1+ |
| `MassCancelRequestMessage` | `messages.application` |  | 44 |
| `MassCancelResponseMessage` | `messages.application` |  | 43+ |
| `ModifyOrderNotificationMessage` | `messages.application` |  | 121 |
| `ModifyOrderRequestMessage` | `messages.application` |  | 109 |
| `ModifyOrderResponseMessage` | `messages.application` |  | 87 |
| `NewOrderNotificationMessage` | `messages.application` |  | 137 |
| `NewOrderRequestMessage` | `messages.application` |  | 129 |
| `NewOrderResponseMessage` | `messages.application` |  | 67 |
| `OrderPriceUpdateNotificationMessage` | `messages.application` |  | 58 |
| `ReserveOrderReplenishmentNotificationMessage` | `messages.application` |  | 42 |
| `RetransmissionRequest` | `messages.session` | `'a'` | 16 |
| `SymbolUpdateMessage` | `messages.application` |  | 59 |
| `SynchronizationComplete` | `messages.session` | `'c'` | 1 |
| `SystemStateNotificationMessage` | `messages.application` |  | 26 |
| `TestPacket` | `messages.session` | `'T'` | 0+ |
| `TradingSessionUpdate` | `messages.session` | `'u'` | 2 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-pearlequities-expressorders-meo-v2-7-b:build
```

