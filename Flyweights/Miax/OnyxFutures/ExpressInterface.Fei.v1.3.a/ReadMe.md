# Miami International Holdings Express Interface Fei v1.3.a

Generated Java Flyweights parser for Miax Express Interface Fei v1.3.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Futures Onyx](..).

## Usage

Gradle project `:flyweights-miax-onyxfutures-expressinterface-fei-v1-3-a` builds package `omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderRequestMessage` | `messages.application` |  | 99 |
| `CancelOrderResponse` | `messages.application` |  | 76 |
| `CancelReduceSizeOrderNotification` | `messages.application` |  | 102 |
| `ComplexExecutionNotification` | `messages.application` |  | 93 |
| `MassCancelRequest` | `messages.application` |  | 93 |
| `MassCancelResponse` | `messages.application` |  | 44 |
| `ModifyOrderNotification` | `messages.application` |  | 160 |
| `ModifyOrderRequestMessage` | `messages.application` |  | 140 |
| `ModifyOrderResponse` | `messages.application` |  | 80 |
| `NewOrderNotification` | `messages.application` |  | 190 |
| `NewOrderRequestMessage` | `messages.application` |  | 174 |
| `NewOrderResponseMessage` | `messages.application` |  | 56 |
| `OrderStatusUpdateNotification` | `messages.application` |  | 53 |
| `ReserveOrderReplenishmentNotification` | `messages.application` |  | 48 |
| `SimpleExecutionNotification` | `messages.application` |  | 159 |
| `StrategyCreationRequest` | `messages.application` |  | 74+ |
| `StrategyCreationResponseMessage` | `messages.application` |  | 54 |
| `SystemStateNotificationMessage` | `messages.application` |  | 26 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-onyxfutures-expressinterface-fei-v1-3-a:build
```

