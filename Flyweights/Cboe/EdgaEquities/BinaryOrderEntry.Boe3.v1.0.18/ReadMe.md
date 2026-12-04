# Chicago Board Options Exchange Binary Order Entry Boe3 v1.0.18

Generated Java Flyweights parser for Cboe Binary Order Entry Boe3 v1.0.18.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Edga Equities](..).

## Usage

Gradle project `:flyweights-cboe-edgaequities-binaryorderentry-boe3-v1-0-18` builds package `omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderUsEquitiesV` | `messages.application` |  | 24 |
| `CancelRejectedUsEquitiesV` | `messages.application` |  | 95 |
| `LoginRequestMessage` | `messages.session` |  | 20+ |
| `LoginResponseMessage` | `messages.session` |  | 66+ |
| `LogoutResponseMessage` | `messages.session` |  | 61 |
| `ModifyOrderUsEquitiesV` | `messages.application` |  | 83 |
| `ModifyRejectedUsEquitiesV` | `messages.application` |  | 115 |
| `NewOrderShortUsEquitiesV` | `messages.application` |  | 71 |
| `NewOrderUsEquitiesV` | `messages.application` |  | 141 |
| `OrderAcknowledgementUsEquitiesV` | `messages.application` |  | 82 |
| `OrderCancelledUsEquitiesV` | `messages.application` |  | 35 |
| `OrderExecutionUsEquitiesV` | `messages.application` |  | 83 |
| `OrderModifiedUsEquitiesV` | `messages.application` |  | 125 |
| `OrderRejectedUsEquitiesV` | `messages.application` |  | 95 |
| `OrderRestatedUsEquitiesV` | `messages.application` |  | 108 |
| `PurgeAcknowledgementUsEquitiesV` | `messages.application` |  | 34 |
| `PurgeRejectedUsEquitiesV` | `messages.application` |  | 91 |
| `ResetRiskAcknowledgementUsEquitiesV` | `messages.application` |  | 19 |
| `ResetRiskUsEquitiesV` | `messages.application` |  | 39 |
| `TradeCancelCorrectUsEquitiesV` | `messages.application` |  | 94 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Purge Orders Us Equities V 1: 'Risk Group Id' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-edgaequities-binaryorderentry-boe3-v1-0-18:build
```

