# National Association of Securities Dealers Automated Quotations (Nasdaq) BX Orders Ouch v4.2

Generated Java Flyweights parser for Nasdaq BX Orders Ouch v4.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Texas](..).

## Usage

Gradle project `:flyweights-nasdaq-ntxequities-orders-ouch-v4-2` builds package `omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AcceptedMessage` | `messages.application` | `'A'` | 65 |
| `AiqCancelledMessage` | `messages.application` | `'D'` | 37 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 31 |
| `CancelOrderMessage` | `messages.application` | `'X'` | 18 |
| `CancelPendingMessage` | `messages.application` | `'P'` | 22 |
| `CancelRejectMessage` | `messages.application` | `'I'` | 22 |
| `CanceledMessage` | `messages.application` | `'C'` | 27 |
| `DebugPacket` | `messages.session` | `'+'` | 0+ |
| `EnterOrderMessage` | `messages.application` | `'O'` | 47 |
| `ExecutedMessage` | `messages.application` | `'E'` | 39 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `ModifyOrderMessage` | `messages.application` | `'M'` | 19 |
| `OrderModifiedMessage` | `messages.application` | `'M'` | 27 |
| `OrderPriorityUpdateMessage` | `messages.application` | `'T'` | 35 |
| `RejectedMessage` | `messages.application` | `'J'` | 23 |
| `ReplaceOrderMessage` | `messages.application` | `'U'` | 46 |
| `ReplacedMessage` | `messages.application` | `'U'` | 79 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |
| `TradeNowMessage` | `messages.application` | `'N'` | 14 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-ntxequities-orders-ouch-v4-2:build
```

