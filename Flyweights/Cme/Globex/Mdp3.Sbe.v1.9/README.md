# CME Group Market Data Platform 3 Sbe v1.9

Generated Java Flyweights parser for Cme Market Data Platform 3 Sbe v1.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [CME Globex](..).

## Usage

Gradle project `:flyweights-cme-globex-mdp3-sbe-v1-9` builds package `omi.flyweights.cme.globex.mdp3.sbe.v1_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AdminLogin` | `messages.application` |  | 1 |
| `AdminLogout` | `messages.application` |  | 180 |
| `ChannelReset` | `messages.application` |  | 12+ |
| `MarketDataRequest` | `messages.application` |  | 11+ |
| `MdIncrementalRefreshBook` | `messages.application` |  | 22+ |
| `MdIncrementalRefreshBookLegacy` | `messages.application` |  | 22+ |
| `MdIncrementalRefreshDailyStatistics` | `messages.application` |  | 14+ |
| `MdIncrementalRefreshDailyStatisticsLegacy` | `messages.application` |  | 14+ |
| `MdIncrementalRefreshLimitsBanding` | `messages.application` |  | 14+ |
| `MdIncrementalRefreshLimitsBandingLegacy` | `messages.application` |  | 14+ |
| `MdIncrementalRefreshOrderBook` | `messages.application` |  | 14+ |
| `MdIncrementalRefreshOrderBookLegacy` | `messages.application` |  | 14+ |
| `MdIncrementalRefreshSessionStatistics` | `messages.application` |  | 14+ |
| `MdIncrementalRefreshSessionStatisticsLegacy` | `messages.application` |  | 14+ |
| `MdIncrementalRefreshTradeSummary` | `messages.application` |  | 22+ |
| `MdIncrementalRefreshTradeSummaryLegacy` | `messages.application` |  | 22+ |
| `MdIncrementalRefreshVolume` | `messages.application` |  | 14+ |
| `MdInstrumentDefinitionFuture` | `messages.application` |  | 228+ |
| `MdInstrumentDefinitionFutureLegacy` | `messages.application` |  | 228+ |
| `MdInstrumentDefinitionOption` | `messages.application` |  | 231+ |
| `MdInstrumentDefinitionOptionLegacy` | `messages.application` |  | 231+ |
| `MdInstrumentDefinitionSpread` | `messages.application` |  | 210+ |
| `MdInstrumentDefinitionSpreadLegacy` | `messages.application` |  | 210+ |
| `Negotiate` | `messages.application` |  | 78 |
| `NegotiationReject` | `messages.application` |  | 70 |
| `NegotiationResponse` | `messages.application` |  | 22 |
| `QuoteRequest` | `messages.application` |  | 38+ |
| `RequestAck` | `messages.application` |  | 12+ |
| `RequestReject` | `messages.application` |  | 105 |
| `SecurityListRequest` | `messages.application` |  | 11+ |
| `SecurityStatus` | `messages.application` |  | 30 |
| `SecurityStatusRequest` | `messages.application` |  | 11+ |
| `SnapshotFullRefresh` | `messages.application` |  | 62+ |
| `SnapshotFullRefreshLegacy` | `messages.application` |  | 62+ |
| `SnapshotFullRefreshOrderBook` | `messages.application` |  | 31+ |
| `SnapshotFullRefreshOrderBookLegacy` | `messages.application` |  | 31+ |
| `Terminate` | `messages.application` |  | 70 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Mdpsessionmgmt Message: its layout is not one the Classes target can lay out either
- Mktdata Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cme-globex-mdp3-sbe-v1-9:build
```

