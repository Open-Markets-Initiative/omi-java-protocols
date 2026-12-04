# London Stock Exchange Native Trading Gateway Ntgi v6.1.2

Generated Java Flyweights parser for Lseg Native Trading Gateway Ntgi v6.1.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Turquoise](..).

## Usage

Gradle project `:flyweights-lseg-turquoise-nativetradinggateway-ntgi-v6-1-2` builds package `omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessRejectMessage` | `messages.application` | `'j'` | 59 |
| `CrossBtfCancelRequestMessage` | `messages.application` | `'H'` | 125 |
| `ExecutionReportMessage` | `messages.application` | `'8'` | 179 |
| `LogonMessage` | `messages.application` | `'A'` | 76 |
| `LogonReplyMessage` | `messages.application` | `'B'` | 34 |
| `LogoutMessage` | `messages.application` | `'5'` | 20 |
| `NewCrossBtfMessage` | `messages.application` | `'C'` | 151 |
| `NewOrderMessage` | `messages.application` | `'D'` | 121 |
| `OrderCancelRejectMessage` | `messages.application` | `'9'` | 59 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'G'` | 110 |
| `OrderCancelRequestMessage` | `messages.application` | `'F'` | 72 |
| `OrderMassCancelReportMessage` | `messages.application` | `'r'` | 52 |
| `OrderMassCancelRequestMessage` | `messages.application` | `'q'` | 44 |
| `RejectMessage` | `messages.application` | `'3'` | 55 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-turquoise-nativetradinggateway-ntgi-v6-1-2:build
```

