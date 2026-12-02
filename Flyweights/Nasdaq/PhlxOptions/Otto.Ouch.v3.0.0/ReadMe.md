# National Association of Securities Dealers Automated Quotations (Nasdaq) Ouch to Trade Options Ouch v3.0.0

Generated Java Flyweights parser for Nasdaq Ouch to Trade Options Ouch v3.0.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq PHLX](..).

## Usage

Gradle project `:flyweights-nasdaq-phlxoptions-otto-ouch-v3-0-0` builds package `omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddComplexInstrumentMessage` | `messages.application` | `'S'` | 36+ |
| `AddComplexInstrumentResponseMessage` | `messages.application` | `'d'` | 32 |
| `AuctionNotificationMessage` | `messages.application` | `'n'` | 73+ |
| `CancelOrderMessage` | `messages.application` | `'C'` | 20 |
| `ComplexInstrumentDirectoryMessage` | `messages.application` | `'s'` | 29+ |
| `CrossOrderAcceptedMessage` | `messages.application` | `'x'` | 169 |
| `InstrumentTradingActionMessage` | `messages.application` | `'i'` | 15 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `MassCancelMessage` | `messages.application` | `'U'` | 41 |
| `MassCancelResponseMessage` | `messages.application` | `'u'` | 36 |
| `MemberKillSwitchNotificationMessage` | `messages.application` | `'k'` | 33 |
| `MemberKillSwitchRequestMessage` | `messages.application` | `'K'` | 25 |
| `ModifyTradeMessage` | `messages.application` | `'M'` | 55+ |
| `ModifyTradeResponseMessage` | `messages.application` | `'m'` | 56 |
| `NewCrossOrderMessage` | `messages.application` | `'X'` | 156+ |
| `NewOrderLongFormMessage` | `messages.application` | `'A'` | 108+ |
| `NewOrderShortFormMessage` | `messages.application` | `'B'` | 49 |
| `OrderAcceptedLongFormMessage` | `messages.application` | `'a'` | 120+ |
| `OrderAcceptedShortFormMessage` | `messages.application` | `'b'` | 65 |
| `OrderCanceledMessage` | `messages.application` | `'c'` | 41 |
| `OrderExecutedMessage` | `messages.application` | `'e'` | 72 |
| `OrderReplacedMessage` | `messages.application` | `'r'` | 100 |
| `PendingResponseMessage` | `messages.application` | `'p'` | 34 |
| `RejectMessage` | `messages.application` | `'j'` | 27 |
| `ReplaceOrderMessage` | `messages.application` | `'R'` | 61 |
| `SimpleInstrumentDirectoryMessage` | `messages.application` | `'o'` | 69 |
| `SubscriptionRequestMessage` | `messages.application` | `'F'` | 36 |
| `SubscriptionResponseMessage` | `messages.application` | `'f'` | 28 |
| `SystemEventMessage` | `messages.application` | `'z'` | 11 |
| `TradeDetailsMessage` | `messages.application` | `'t'` | 107 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-phlxoptions-otto-ouch-v3-0-0:build
```

