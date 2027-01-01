# The Members Exchange Risk Control Sbe v1.6

Generated Java Flyweights parser for Memx Risk Control Sbe v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Memx Options](..).

## Usage

Gradle project `:flyweights-memx-memxoptions-riskcontrol-sbe-v1-6` builds package `omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ActiveRiskAcknowledgeRejMessage` | `messages.application` | `'!'` | 36 |
| `ActiveRiskAcknowledgedMessage` | `messages.application` | `' '` | 38 |
| `ActiveRiskAcknowledgementReqMessage` | `messages.application` | `'\u0003'` | 34 |
| `ActiveRiskQuantityUpdateNotificationMessage` | `messages.application` | `'"'` | 67 |
| `ActiveRiskThresholdChangeRejMessage` | `messages.application` | `'\u001F'` | 36 |
| `ActiveRiskThresholdChangeReqMessage` | `messages.application` | `'\u0002'` | 34 |
| `ActiveRiskThresholdStateMessage` | `messages.application` | `'\u001E'` | 38 |
| `BreachClearRejMessage` | `messages.application` | `'3'` | 30 |
| `BreachClearedMessage` | `messages.application` | `'4'` | 28 |
| `CpBreachCountThresholdChangeReqMessage` | `messages.application` | `'\b'` | 40 |
| `CpBreachCountThresholdStateMessage` | `messages.application` | `'\''` | 40 |
| `CpClearBreachReqMessage` | `messages.application` | `'\n'` | 28 |
| `CpDuplicateOrderThresholdChangeReqMessage` | `messages.application` | `'\u0016'` | 41 |
| `CpDuplicateOrderThresholdStateMessage` | `messages.application` | `'@'` | 41 |
| `CpExecutedNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0005'` | 44 |
| `CpExecutedNotionalThresholdStateMessage` | `messages.application` | `'$'` | 44 |
| `CpGrossNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0012'` | 40 |
| `CpGrossNotionalThresholdStateMessage` | `messages.application` | `'<'` | 40 |
| `CpMarketOrderGrossNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0013'` | 40 |
| `CpMarketOrderGrossNotionalThresholdStateMessage` | `messages.application` | `'='` | 40 |
| `CpMarketOrderNetNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0015'` | 40 |
| `CpMarketOrderNetNotionalThresholdStateMessage` | `messages.application` | `'?'` | 40 |
| `CpNetNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0014'` | 40 |
| `CpNetNotionalThresholdStateMessage` | `messages.application` | `'>'` | 40 |
| `CpOrderRateThresholdChangeReqMessage` | `messages.application` | `'\u0017'` | 40 |
| `CpOrderRateThresholdStateMessage` | `messages.application` | `'A'` | 40 |
| `CpPercentOutstandingContractsThresholdChangeReqMessage` | `messages.application` | `'\u0007'` | 38 |
| `CpPercentOutstandingContractsThresholdStateMessage` | `messages.application` | `'&'` | 38 |
| `CpTotalExecutionsThresholdChangeReqMessage` | `messages.application` | `'\u0006'` | 40 |
| `CpTotalExecutionsThresholdStateMessage` | `messages.application` | `'%'` | 40 |
| `CpVolumeThresholdChangeReqMessage` | `messages.application` | `'\u0004'` | 44 |
| `CpVolumeThresholdStateMessage` | `messages.application` | `'#'` | 44 |
| `LoginAcceptedMessage` | `messages.session` | `'\u0001'` | 1 |
| `LoginRejectedMessage` | `messages.session` | `'\u0002'` | 1 |
| `LoginRequestMessage` | `messages.session` | `'d'` | 1+ |
| `ManualCpBreachTriggerDoneMessage` | `messages.application` | `')'` | 44 |
| `ManualCpBreachTriggerPendingMessage` | `messages.application` | `'('` | 40 |
| `ManualCpBreachTriggerRejMessage` | `messages.application` | `'2'` | 34 |
| `ManualCpBreachTriggerReqMessage` | `messages.application` | `'\t'` | 33 |
| `PassiveRiskThresholdNotificationMessage` | `messages.application` | `'+'` | 30 |
| `ReplayAllRequestMessage` | `messages.session` | `'f'` | 8 |
| `ReplayBeginMessage` | `messages.session` | `'\u0005'` | 12 |
| `ReplayCompleteMessage` | `messages.session` | `'\u0007'` | 4 |
| `ReplayRejectedMessage` | `messages.session` | `'\u0006'` | 1 |
| `ReplayRequestMessage` | `messages.session` | `'e'` | 20 |
| `RiskSettingsQueryDoneMessage` | `messages.application` | `'0'` | 24 |
| `RiskSettingsQueryMessage` | `messages.application` | `'\u0001'` | 20 |
| `RiskSettingsQueryRejMessage` | `messages.application` | `'1'` | 22 |
| `RiskThresholdUpdateRejMessage` | `messages.application` | `'*'` | 23 |
| `SingleOrderAllowIsoOrdersChangeReqMessage` | `messages.application` | `'\u000B'` | 33 |
| `SingleOrderAllowIsoOrdersStateMessage` | `messages.application` | `','` | 33 |
| `SingleOrderAllowOrdersInCrossedMarketChangeReqMessage` | `messages.application` | `'\f'` | 33 |
| `SingleOrderAllowOrdersInCrossedMarketStateMessage` | `messages.application` | `'-'` | 33 |
| `SingleOrderMaxContractsChangeReqMessage` | `messages.application` | `'\u000E'` | 36 |
| `SingleOrderMaxContractsThresholdStateMessage` | `messages.application` | `'/'` | 36 |
| `SingleOrderMaxNotionalChangeReqMessage` | `messages.application` | `'\r'` | 40 |
| `SingleOrderMaxNotionalThresholdStateMessage` | `messages.application` | `'.'` | 40 |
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
gradle :flyweights-memx-memxoptions-riskcontrol-sbe-v1-6:build
```

