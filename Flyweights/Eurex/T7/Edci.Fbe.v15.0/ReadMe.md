# Eurex Exchange Extended Derivatives Clearing Interface Fbe v15.0

Generated Java Flyweights parser for Eurex Extended Derivatives Clearing Interface Fbe v15.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [T7](..).

## Usage

Gradle project `:flyweights-eurex-t7-edci-fbe-v15-0` builds package `omi.flyweights.eurex.t7.edci.fbe.v15_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CrossRequestNotification` | `messages.application` |  | 74 |
| `DeleteOrderBroadcast` | `messages.application` |  | 50+ |
| `EnterClipRequestNotification` | `messages.application` |  | 98+ |
| `Heartbeat` | `messages.application` |  | 2 |
| `HeartbeatNotification` | `messages.application` |  | 10 |
| `LogonRequest` | `messages.application` |  | 82 |
| `LogonResponse` | `messages.application` |  | 74 |
| `LogoutRequest` | `messages.application` |  | 10 |
| `LogoutResponse` | `messages.application` |  | 26 |
| `OrderExecReportBroadcast` | `messages.application` |  | 282+ |
| `OrderRejectNotification` | `messages.application` |  | 58 |
| `PartitionListNotification` | `messages.application` |  | 18+ |
| `PartyEntitlementsUpdateReport` | `messages.application` |  | 82 |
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

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Forced Logout Notification: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Legal Notification Broadcast: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Party Action Report: two of its fields would both be read as 'partyIdExecutingUnit()' once its nested records are read in place
- Reject: 'Var Text' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-eurex-t7-edci-fbe-v15-0:build
```

