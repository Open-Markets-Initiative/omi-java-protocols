# Eurex Exchange Extended Derivatives Clearing Interface Fbe v15.0

Generated Java Flyweights parser for Eurex Extended Derivatives Clearing Interface Fbe v15.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-edci-fbe-v15-0` builds package `omi.flyweights.eurex.t7.edci.fbe.v15_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CrossRequestNotification` | `messages.application` |  | 74 |
| `DeleteOrderBroadcast` | `messages.application` |  | 50+ |
| `EnterClipRequestNotification` | `messages.application` |  | 98+ |
| `ForcedLogoutNotification` | `messages.application` |  | 12+ |
| `Heartbeat` | `messages.application` |  | 2 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `LegalNotificationBroadcast` | `messages.application` |  | 45+ |
| `LogonRequest` | `messages.application` |  | 82 |
| `LogonResponse` | `messages.application` |  | 74 |
| `LogoutRequest` | `messages.application` |  | 10 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `OrderExecReportBroadcast` | `messages.application` |  | 282+ |
| `OrderRejectNotification` | `messages.application` |  | 58 |
| `PartitionListNotification` | `messages.application` |  | 18+ |
| `PartyActionReport` | `messages.application` |  | 74 |
| `PartyEntitlementsUpdateReport` | `messages.application` |  | 82 |
| `Reject` | `messages.application` |  | 33+ |
| `RetransmitRequest` | `messages.application` |  | 34 |
| `RetransmitResponse` | `messages.application` |  | 50 |
| `RfqNotification` | `messages.application` |  | 74 |
| `RiskNotificationBroadcast` | `messages.application` |  | 82 |
| `ServiceAvailabilityMarketBroadcast` | `messages.application` |  | 18 |
| `SessionListNotification` | `messages.application` |  | 18+ |
| `SessionStatusBroadcast` | `messages.application` |  | 58 |
| `StatusBroadcast` | `messages.application` |  | 42 |
| `TradingActionRequest` | `messages.application` |  | 26 |
| `TradingActionResponse` | `messages.application` |  | 34+ |
| `UserLoginRequest` | `messages.application` |  | 50 |
| `UserLoginResponse` | `messages.application` |  | 26 |
| `UserLogoutRequest` | `messages.application` |  | 18 |
| `UserLogoutResponse` | `messages.application` |  | 26 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-edci-fbe-v15-0:build
```

