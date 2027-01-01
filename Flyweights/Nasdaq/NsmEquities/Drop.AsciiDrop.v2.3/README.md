# National Association of Securities Dealers Automated Quotations (Nasdaq) Drop AsciiDrop v2.3

Generated Java Flyweights parser for Nasdaq Drop AsciiDrop v2.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-drop-asciidrop-v2-3` builds package `omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `ExistingOrderCanceledMessage` | `messages.application` | `'X'` | 121 |
| `ExistingOrderCancelledAiqMessage` | `messages.application` | `'Y'` | 121 |
| `ExistingOrderExecutedMessage` | `messages.application` | `'E'` | 121 |
| `ExistingOrderModifiedMessage` | `messages.application` | `'M'` | 121 |
| `ExistingOrderReplacedMessage` | `messages.application` | `'U'` | 121 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `NewOrderAcceptedMessage` | `messages.application` | `'A'` | 121 |
| `PreviousExecutionBrokenMessage` | `messages.application` | `'B'` | 121 |
| `TradeCorrectionMessage` | `messages.application` | `'C'` | 121 |
| `UnsequencedDataPacket` | `messages.session` | `'U'` | 0+ |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-drop-asciidrop-v2-3:build
```

