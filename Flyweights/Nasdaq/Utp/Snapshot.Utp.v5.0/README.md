# National Association of Securities Dealers Automated Quotations (Nasdaq) Snapshot Utp v5.0

Generated Java Flyweights parser for Nasdaq Snapshot Utp v5.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Unlisted Trading Privileges Plan](..).

## Usage

Gradle project `:flyweights-nasdaq-utp-snapshot-utp-v5-0` builds package `omi.flyweights.nasdaq.utp.snapshot.utp.v5_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionCollarMessage` | `messages.application` | `'E'` | 66 |
| `CrossSroTradingActionMessage` | `messages.application` | `'H'` | 56 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EndOfDayMessage` | `messages.application` | `'J'` | 26 |
| `EndOfTransmissionsMessage` | `messages.application` | `'Z'` | 26 |
| `EnhancedIssueSymbolDirectoryMessage` | `messages.application` | `'F'` | 114 |
| `IssueSymbolDirectoryMessage` | `messages.application` | `'B'` | 87 |
| `LimitUpLimitDownPriceBandMessage` | `messages.application` | `'P'` | 62 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `MarketCenterTradingActionMessage` | `messages.application` | `'K'` | 47 |
| `MarketSessionCloseMessage` | `messages.application` | `'C'` | 26 |
| `MarketSessionOpenMessage` | `messages.application` | `'O'` | 26 |
| `MarketWideCircuitBreakerDeclineLevelMessage` | `messages.application` | `'C'` | 50 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'V'` | 38 |
| `SnapshotSequenceMessage` | `messages.application` | `'S'` | 34 |
| `StartOfDayMessage` | `messages.application` | `'I'` | 26 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Odd Lot Quote Message Long Form: 'Bolo Appendage Mpid Form' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet
- Sequenced Data Packet: its layout is not one the Classes target can lay out either
- Utp Combined Quote Message Long Form: 'National Bbo Appendage Long Form' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-utp-snapshot-utp-v5-0:build
```

