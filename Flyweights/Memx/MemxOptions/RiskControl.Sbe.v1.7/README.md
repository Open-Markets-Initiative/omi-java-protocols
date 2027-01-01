# The Members Exchange Risk Control Sbe v1.7

Generated Java Flyweights parser for Memx Risk Control Sbe v1.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Memx Options](..).

## Usage

Gradle project `:flyweights-memx-memxoptions-riskcontrol-sbe-v1-7` builds package `omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ActiveRiskAcknowledgeAllRequestMessage` | `messages.application` | `'\u001A'` | 30 |
| `ActiveRiskAcknowledgeRejectedMessage` | `messages.application` | `'!'` | 36 |
| `ActiveRiskAcknowledgedMessage` | `messages.application` | `' '` | 38 |
| `ActiveRiskAcknowledgementRequestMessage` | `messages.application` | `'\u0003'` | 34 |
| `ActiveRiskQuantityUpdateNotificationMessage` | `messages.application` | `'"'` | 67 |
| `ActiveRiskThresholdChangeRejectedMessage` | `messages.application` | `'\u001F'` | 36 |
| `ActiveRiskThresholdChangeRequestMessage` | `messages.application` | `'\u0002'` | 34 |
| `ActiveRiskThresholdStateMessage` | `messages.application` | `'\u001E'` | 38 |
| `BreachClearAllAcceptedMessage` | `messages.application` | `'5'` | 20 |
| `BreachClearAllByEfidOrUnderlierAcceptedMessage` | `messages.application` | `'6'` | 30 |
| `BreachClearAllByEfidOrUnderlierRejectedMessage` | `messages.application` | `'D'` | 32 |
| `BreachClearAllRejectedMessage` | `messages.application` | `'E'` | 22 |
| `BreachClearRejectedMessage` | `messages.application` | `'3'` | 30 |
| `BreachClearedMessage` | `messages.application` | `'4'` | 28 |
| `CpBreachCountThresholdChangeRequestMessage` | `messages.application` | `'\b'` | 40 |
| `CpBreachCountThresholdStateMessage` | `messages.application` | `'\''` | 40 |
| `CpClearAllBreachesByEfidOrUnderlierRequestMessage` | `messages.application` | `'\u0019'` | 30 |
| `CpClearAllBreachesRequestMessage` | `messages.application` | `'\u0018'` | 20 |
| `CpClearBreachRequestMessage` | `messages.application` | `'\n'` | 28 |
| `CpDuplicateOrderThresholdChangeRequestMessage` | `messages.application` | `'\u0016'` | 41 |
| `CpDuplicateOrderThresholdStateMessage` | `messages.application` | `'@'` | 41 |
| `CpExecutedNotionalThresholdChangeRequestMessage` | `messages.application` | `'\u0005'` | 44 |
| `CpExecutedNotionalThresholdStateMessage` | `messages.application` | `'$'` | 44 |
| `CpGrossNotionalThresholdChangeRequestMessage` | `messages.application` | `'\u0012'` | 40 |
| `CpGrossNotionalThresholdStateMessage` | `messages.application` | `'<'` | 40 |
| `CpMarketOrderGrossNotionalThresholdChangeRequestMessage` | `messages.application` | `'\u0013'` | 40 |
| `CpMarketOrderGrossNotionalThresholdStateMessage` | `messages.application` | `'='` | 40 |
| `CpMarketOrderNetNotionalThresholdChangeRequestMessage` | `messages.application` | `'\u0015'` | 40 |
| `CpMarketOrderNetNotionalThresholdStateMessage` | `messages.application` | `'?'` | 40 |
| `CpNetNotionalThresholdChangeRequestMessage` | `messages.application` | `'\u0014'` | 40 |
| `CpNetNotionalThresholdStateMessage` | `messages.application` | `'>'` | 40 |
| `CpOrderRateThresholdChangeRequestMessage` | `messages.application` | `'\u0017'` | 40 |
| `CpOrderRateThresholdStateMessage` | `messages.application` | `'A'` | 40 |
| `CpPercentOutstandingContractsThresholdChangeRequestMessage` | `messages.application` | `'\u0007'` | 38 |
| `CpPercentOutstandingContractsThresholdStateMessage` | `messages.application` | `'&'` | 38 |
| `CpTotalExecutionsThresholdChangeRequestMessage` | `messages.application` | `'\u0006'` | 40 |
| `CpTotalExecutionsThresholdStateMessage` | `messages.application` | `'%'` | 40 |
| `CpVolumeThresholdChangeRequestMessage` | `messages.application` | `'\u0004'` | 44 |
| `CpVolumeThresholdStateMessage` | `messages.application` | `'#'` | 44 |
| `LoginAcceptedMessage` | `messages.session` | `'\u0001'` | 1 |
| `LoginRejectedMessage` | `messages.session` | `'\u0002'` | 1 |
| `LoginRequestMessage` | `messages.session` | `'d'` | 1+ |
| `ManualCpBreachTriggerDoneMessage` | `messages.application` | `')'` | 44 |
| `ManualCpBreachTriggerPendingMessage` | `messages.application` | `'('` | 32 |
| `ManualCpBreachTriggerRejectedMessage` | `messages.application` | `'2'` | 34 |
| `ManualCpBreachTriggerRequestMessage` | `messages.application` | `'\t'` | 33 |
| `PassiveRiskThresholdNotificationMessage` | `messages.application` | `'+'` | 30 |
| `ReplayAllRequestMessage` | `messages.session` | `'f'` | 8 |
| `ReplayBeginMessage` | `messages.session` | `'\u0005'` | 12 |
| `ReplayCompleteMessage` | `messages.session` | `'\u0007'` | 4 |
| `ReplayRejectedMessage` | `messages.session` | `'\u0006'` | 1 |
| `ReplayRequestMessage` | `messages.session` | `'e'` | 20 |
| `RiskSettingsQueryDoneMessage` | `messages.application` | `'0'` | 24 |
| `RiskSettingsQueryMessage` | `messages.application` | `'\u0001'` | 20 |
| `RiskSettingsQueryRejectedMessage` | `messages.application` | `'1'` | 22 |
| `RiskThresholdUpdateRejectedMessage` | `messages.application` | `'*'` | 23 |
| `SingleOrderAllowIsoOrdersChangeRequestMessage` | `messages.application` | `'\u000B'` | 33 |
| `SingleOrderAllowIsoOrdersStateMessage` | `messages.application` | `','` | 33 |
| `SingleOrderAllowMarketOrdersChangeRequestMessage` | `messages.application` | `'\u000F'` | 33 |
| `SingleOrderAllowMarketOrdersStateMessage` | `messages.application` | `'B'` | 33 |
| `SingleOrderAllowOrdersInCrossedMarketChangeRequestMessage` | `messages.application` | `'\f'` | 33 |
| `SingleOrderAllowOrdersInCrossedMarketStateMessage` | `messages.application` | `'-'` | 33 |
| `SingleOrderMaxContractsChangeRequestMessage` | `messages.application` | `'\u000E'` | 36 |
| `SingleOrderMaxContractsThresholdStateMessage` | `messages.application` | `'/'` | 36 |
| `SingleOrderMaxNotionalChangeRequestMessage` | `messages.application` | `'\r'` | 40 |
| `SingleOrderMaxNotionalThresholdStateMessage` | `messages.application` | `'.'` | 40 |
| `SingleOrderRestrictedUnderlierChangeRequestMessage` | `messages.application` | `'\u0010'` | 33 |
| `SingleOrderRestrictedUnderlierStateMessage` | `messages.application` | `'C'` | 33 |
| `StartOfSessionMessage` | `messages.session` | `'\u0003'` | 8 |
| `StreamBeginMessage` | `messages.session` | `'\b'` | 16 |
| `StreamCompleteMessage` | `messages.session` | `'\n'` | 8 |
| `StreamRejectedMessage` | `messages.session` | `'\t'` | 1 |
| `StreamRequestMessage` | `messages.session` | `'g'` | 16 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Message: its layout is not one the Classes target can lay out either
- Unsequenced Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-memx-memxoptions-riskcontrol-sbe-v1-7:build
```

