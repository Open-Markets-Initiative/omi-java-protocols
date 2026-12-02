# Miami International Holdings Express Orders Meo v2.7.a

Generated Java Flyweights parser for Miax Express Orders Meo v2.7.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Pearl Equities](..).

## Usage

Gradle project `:flyweights-miax-pearlequities-expressorders-meo-v2-7-a` builds package `omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AggressiveSidePurgeRequest` | `messages.application` |  | 55 |
| `AggressiveSidePurgeResponse` | `messages.application` |  | 49 |
| `CancelOrderByExchangeOrderIdRequest` | `messages.application` |  | 54 |
| `CancelOrderByExchangeOrderIdResponseMessage` | `messages.application` |  | 59 |
| `CancelOrderRequest` | `messages.application` |  | 66 |
| `CancelOrderResponse` | `messages.application` |  | 79 |
| `CancelReduceSizeOrderNotification` | `messages.application` |  | 71 |
| `ExecutionNotification` | `messages.application` |  | 103 |
| `LoginRequest` | `messages.session` | `'l'` | 27+ |
| `LoginResponse` | `messages.session` | `'r'` | 1+ |
| `MassCancelRequest` | `messages.application` |  | 44 |
| `ModifyOrderNotification` | `messages.application` |  | 121 |
| `ModifyOrderRequestMessage` | `messages.application` |  | 109 |
| `ModifyOrderResponse` | `messages.application` |  | 87 |
| `NewOrderNotification` | `messages.application` |  | 137 |
| `NewOrderRequestMessage` | `messages.application` |  | 129 |
| `NewOrderResponseMessage` | `messages.application` |  | 67 |
| `OrderPriceUpdateNotification` | `messages.application` |  | 58 |
| `ReserveOrderReplenishmentNotification` | `messages.application` |  | 42 |
| `RetransmissionRequest` | `messages.session` | `'a'` | 16 |
| `SymbolUpdateMessage` | `messages.application` |  | 59 |
| `SynchronizationComplete` | `messages.session` | `'c'` | 1 |
| `SystemStateNotification` | `messages.application` |  | 26 |
| `TradingSessionUpdate` | `messages.session` | `'u'` | 2 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Goodbye Packet: 'Logout Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Logout Request: 'Logout Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Cancel Response: 'Reserved 10' follows the repeating group 'Matching Engine', which Flyweights does not place yet
- Test Packet: 'Test Text' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-pearlequities-expressorders-meo-v2-7-a:build
```

