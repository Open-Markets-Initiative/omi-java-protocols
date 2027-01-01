# Tradelogiq Markets Inc. Omega Snapshot Recovery Itch v1.09

Generated Java Flyweights parser for Tradelogiq Omega Snapshot Recovery Itch v1.09.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Omega ATS](..).

## Usage

Gradle project `:flyweights-tradelogiq-omegaats-snapshotrecovery-itch-v1-09` builds package `omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'A'` | 27 |
| `ExtendedStockDirectoryMessage` | `messages.application` | `'r'` | 71 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 39 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 15 |
| `SystemEventMessage` | `messages.application` | `'S'` | 11 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 0+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tradelogiq-omegaats-snapshotrecovery-itch-v1-09:build
```

