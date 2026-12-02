# Saudi Exchange X-stream Ouch Order Entry Ouch v0.7

Generated Java Flyweights parser for Tadawul X-stream Ouch Order Entry Ouch v0.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Saudi Exchange](..).

## Usage

Gradle project `:flyweights-tadawul-saudiexchange-orderentry-ouch-v0-7` builds package `omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AcceptedMessage` | `messages.application` | `'A'` | 85 |
| `CancelOrderMessage` | `messages.application` | `'X'` | 4 |
| `CancelledMessage` | `messages.application` | `'C'` | 21 |
| `EnterOrderMessage` | `messages.application` | `'O'` | 68 |
| `ExecutedOrderMessage` | `messages.application` | `'E'` | 33 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `RejectedOrderMessage` | `messages.application` | `'J'` | 13 |
| `ReplaceOrderMessage` | `messages.application` | `'U'` | 20 |
| `ReplacedMessage` | `messages.application` | `'U'` | 42 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |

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
gradle :flyweights-tadawul-saudiexchange-orderentry-ouch-v0-7:build
```

