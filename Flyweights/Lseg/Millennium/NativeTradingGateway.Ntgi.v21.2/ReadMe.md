# London Stock Exchange Native Trading Gateway Ntgi v21.2

Generated Java Flyweights parser for Lseg Native Trading Gateway Ntgi v21.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Millennium Exchange](..).

## Usage

Gradle project `:flyweights-lseg-millennium-nativetradinggateway-ntgi-v21-2` builds package `omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LogonMessage` | `messages.application` | `'A'` | 76 |
| `LogonReplyMessage` | `messages.application` | `'B'` | 34 |
| `LogoutMessage` | `messages.application` | `'5'` | 20 |
| `NewOrderMessage` | `messages.application` | `'D'` | 121 |
| `NewQuoteMessage` | `messages.application` | `'S'` | 77 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'G'` | 112 |
| `OrderCancelRequestMessage` | `messages.application` | `'F'` | 69 |
| `OrderMassCancelRequestMessage` | `messages.application` | `'q'` | 42 |
| `QuoteAckMessage` | `messages.application` | `'e'` | 65 |
| `QuoteRequestMessage` | `messages.application` | `'a'` | 157 |
| `QuoteRequestRejectMessage` | `messages.application` | `'b'` | 110 |
| `QuoteResponseMessage` | `messages.application` | `'f'` | 88 |
| `QuoteStatusReportMessage` | `messages.application` | `'c'` | 143 |
| `RejectMessage` | `messages.application` | `'3'` | 55 |
| `RfqQuoteMessage` | `messages.application` | `'d'` | 126 |
| `SystemStatusMessage` | `messages.application` | `'n'` | 2 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Business Reject Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Reject Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Mass Cancel Report Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet
- Rfq Execution Report Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-millennium-nativetradinggateway-ntgi-v21-2:build
```

