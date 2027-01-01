# Box Options Market Sola Trade Reporting Atr v4.5

Generated Java Flyweights parser for Box Sola Trade Reporting Atr v4.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [BOX Options Exchange](..).

## Usage

Gradle project `:flyweights-box-boxoptions-solatradereporting-atr-v4-5` builds package `omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Allocation` | `messages.application` |  | 200 |
| `AllocationCancel` | `messages.application` |  | 200 |
| `ClientSignon` | `messages.application` |  | 36 |
| `ClientSignonAcknowledgment` | `messages.application` |  | 8 |
| `DeleteAllocation` | `messages.application` |  | 25 |
| `DeleteGiveUp` | `messages.application` |  | 25 |
| `ErrorMessage` | `messages.application` |  | 86 |
| `GiveUp` | `messages.application` |  | 208 |
| `GiveUpCancel` | `messages.application` |  | 208 |
| `ModifyAllocation` | `messages.application` |  | 94 |
| `ModifyGiveUp` | `messages.application` |  | 94 |
| `NewAllocation` | `messages.application` |  | 94 |
| `NewGiveUp` | `messages.application` |  | 94 |
| `RestartRequest` | `messages.application` |  | 8 |
| `Trade` | `messages.application` |  | 200 |
| `TradeCancel` | `messages.application` |  | 200 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-box-boxoptions-solatradereporting-atr-v4-5:build
```

