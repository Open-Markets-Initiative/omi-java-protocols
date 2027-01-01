# Miami International Holdings Express Orders Meo v1.3.a

Generated Java Flyweights parser for Miax Express Orders Meo v1.3.a.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [MIAX Sapphire Options](..).

## Usage

Gradle project `:flyweights-miax-sapphireoptions-expressorders-meo-v1-3-a` builds package `omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `Arm2FirmLevelProtectionNotification` | `messages.application` |  | 33 |
| `Arm2UnderlyingLevelProtectionNotification` | `messages.application` |  | 48 |
| `Arm2UnderlyingLevelProtectionSettingsNotification` | `messages.application` |  | 48 |
| `Arm2UnderlyingLevelProtectionSettingsUpdateRequest` | `messages.application` |  | 28 |
| `Arm2UnderlyingLevelProtectionSettingsUpdateResponse` | `messages.application` |  | 20 |
| `ArmProtectionSettingsNotification` | `messages.application` |  | 59 |
| `ArmSettingsUpdateRequest` | `messages.application` |  | 54 |
| `ArmSettingsUpdateResponse` | `messages.application` |  | 20 |
| `CancelNotification` | `messages.application` |  | 48 |
| `ComplexBinaryOrderRequest` | `messages.application` |  | 51 |
| `ComplexBinaryOrderResponse` | `messages.application` |  | 33 |
| `ComplexStrategyDefinitionNotification` | `messages.application` |  | 37+ |
| `ExecutionNotification` | `messages.application` |  | 64 |
| `GoodbyePacket` | `messages.session` | `'G'` | 1+ |
| `LiquidityMassCancelRequest` | `messages.application` |  | 35 |
| `LiquidityMassCancelResponse` | `messages.application` |  | 9 |
| `LiquidityProtectionResetRequest` | `messages.application` |  | 31 |
| `LiquidityProtectionResetResponse` | `messages.application` |  | 9 |
| `LiquidityProtectionTriggerNotification` | `messages.application` |  | 24 |
| `LoginRequest` | `messages.session` | `'L'` | 35 |
| `LoginResponse` | `messages.session` | `'R'` | 10 |
| `LogoutRequest` | `messages.session` | `'X'` | 1+ |
| `OpeningWidthReliefNotification` | `messages.application` |  | 23 |
| `RetransmissionRequest` | `messages.session` | `'A'` | 16 |
| `SeriesAssignmentRequest` | `messages.application` |  | 13 |
| `SeriesAssignmentResponse` | `messages.application` |  | 9 |
| `SeriesUpdate` | `messages.application` |  | 76 |
| `SimpleBulkLiquidityMessageResponse` | `messages.application` |  | 15+ |
| `SingleSideLiquidityProtectionResetRequest` | `messages.application` |  | 18 |
| `SingleSideLiquidityProtectionResetResponse` | `messages.application` |  | 13 |
| `SingleSideLiquidityProtectionTriggerNotification` | `messages.application` |  | 27 |
| `SlapProtectionTriggerNotification` | `messages.application` |  | 35 |
| `StockLegExecutionNotification` | `messages.application` |  | 67 |
| `SystemStateNotification` | `messages.application` |  | 18 |
| `TestPacket` | `messages.session` | `'T'` | 0+ |
| `UnderlyingTradingStatusNotification` | `messages.application` |  | 29 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Simple Bulk Liquidity Message: an entry of 'Liquidity Units' holds a member Flyweights does not read: 'Liquidity Unit' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-miax-sapphireoptions-expressorders-meo-v1-3-a:build
```

