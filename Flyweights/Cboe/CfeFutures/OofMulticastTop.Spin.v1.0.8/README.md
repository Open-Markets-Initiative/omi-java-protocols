# Chicago Board Options Exchange OOF Multicast Top Spin v1.0.8

Generated Java Flyweights parser for Cboe OOF Multicast Top Spin v1.0.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Futures Exchange](..).

## Usage

Gradle project `:flyweights-cboe-cfefutures-oofmulticasttop-spin-v1-0-8` builds package `omi.flyweights.cboe.cfefutures.oofmulticasttop.spin.v1_0_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ComplexInstrumentDefinitionExpandedMessage` | `messages.application` |  | 23+ |
| `EndOfDaySummaryMessage` | `messages.application` |  | 63 |
| `InstrumentDefinitionRequestMessage` | `messages.application` |  | 4 |
| `InstrumentDefinitionResponseMessage` | `messages.application` |  | 9 |
| `LoginMessage` | `messages.application` |  | 20 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `OofSymbolMappingMessage` | `messages.application` |  | 58 |
| `SettlementMessage` | `messages.application` |  | 23 |
| `SingleSideUpdateLongMessage` | `messages.application` |  | 23 |
| `SingleSideUpdateShortMessage` | `messages.application` |  | 15 |
| `SpinFinishedMessage` | `messages.application` |  | 4 |
| `SpinImageAvailableMessage` | `messages.application` |  | 4 |
| `SpinRequestMessage` | `messages.application` |  | 4 |
| `SpinResponseMessage` | `messages.application` |  | 9 |
| `TimeMessage` | `messages.application` |  | 8 |
| `TimeReferenceMessage` | `messages.application` |  | 16 |
| `TradingStatusMessage` | `messages.application` |  | 16 |
| `TwoSideUpdateLongMessage` | `messages.application` |  | 34 |
| `TwoSideUpdateShortMessage` | `messages.application` |  | 18 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-cfefutures-oofmulticasttop-spin-v1-0-8:build
```

