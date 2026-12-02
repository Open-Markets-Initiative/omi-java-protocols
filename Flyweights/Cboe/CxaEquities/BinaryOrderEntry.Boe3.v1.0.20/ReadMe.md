# Chicago Board Options Exchange Binary Order Entry Boe3 v1.0.20

Generated Java Flyweights parser for Cboe Binary Order Entry Boe3 v1.0.20.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Australia](..).

## Usage

Gradle project `:flyweights-cboe-cxaequities-binaryorderentry-boe3-v1-0-20` builds package `omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelOrderAuEquitiesV` | `messages.application` |  | 22 |
| `CancelRejectedAuEquitiesV` | `messages.application` |  | 91 |
| `CarriedRestatementAuEquitiesV` | `messages.application` |  | 182 |
| `DoneForDayAuEquitiesV` | `messages.application` |  | 34 |
| `ExecutionRestatementAuEquitiesV` | `messages.application` |  | 73 |
| `LoginRequestMessage` | `messages.session` |  | 20+ |
| `LoginResponseMessage` | `messages.session` |  | 66+ |
| `LogoutResponseMessage` | `messages.session` |  | 61 |
| `ModifyOrderAuEquitiesV1` | `messages.application` |  | 76 |
| `ModifyOrderAuEquitiesV2` | `messages.application` |  | 80 |
| `ModifyRejectedAuEquitiesV` | `messages.application` |  | 111 |
| `NewOrderAuEquitiesV1` | `messages.application` |  | 160 |
| `NewOrderAuEquitiesV2` | `messages.application` |  | 166 |
| `OrderAcknowledgementAuEquitiesV` | `messages.application` |  | 192 |
| `OrderCancelledAuEquitiesV` | `messages.application` |  | 31 |
| `OrderExecutionAuEquitiesV` | `messages.application` |  | 104 |
| `OrderModifiedAuEquitiesV1` | `messages.application` |  | 105 |
| `OrderModifiedAuEquitiesV2` | `messages.application` |  | 109 |
| `OrderRejectedAuEquitiesV` | `messages.application` |  | 91 |
| `OrderRestatedAuEquitiesV` | `messages.application` |  | 76 |
| `PurgeAcknowledgementAuEquitiesV` | `messages.application` |  | 32 |
| `PurgeRejectedAuEquitiesV` | `messages.application` |  | 89 |
| `TradeCancelCorrectAuEquitiesV` | `messages.application` |  | 88 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Purge Orders Au Equities V 1: 'Risk Group Id' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cxaequities-binaryorderentry-boe3-v1-0-20:build
```

