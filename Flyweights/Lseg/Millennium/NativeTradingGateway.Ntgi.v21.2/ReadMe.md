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
| `BusinessRejectMessage` | `messages.application` | `'j'` | 59 |
| `ExecutionReportMessage` | `messages.application` | `'8'` | 151 |
| `LogonMessage` | `messages.application` | `'A'` | 76 |
| `LogonReplyMessage` | `messages.application` | `'B'` | 34 |
| `LogoutMessage` | `messages.application` | `'5'` | 20 |
| `NewOrderMessage` | `messages.application` | `'D'` | 121 |
| `NewQuoteMessage` | `messages.application` | `'S'` | 77 |
| `OrderCancelRejectMessage` | `messages.application` | `'9'` | 59 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'G'` | 112 |
| `OrderCancelRequestMessage` | `messages.application` | `'F'` | 69 |
| `OrderMassCancelReportMessage` | `messages.application` | `'r'` | 52 |
| `OrderMassCancelRequestMessage` | `messages.application` | `'q'` | 42 |
| `QuoteAckMessage` | `messages.application` | `'e'` | 65 |
| `QuoteRequestMessage` | `messages.application` | `'a'` | 157 |
| `QuoteRequestRejectMessage` | `messages.application` | `'b'` | 110 |
| `QuoteResponseMessage` | `messages.application` | `'f'` | 88 |
| `QuoteStatusReportMessage` | `messages.application` | `'c'` | 143 |
| `RejectMessage` | `messages.application` | `'3'` | 55 |
| `RfqExecutionReportMessage` | `messages.application` | `'g'` | 153 |
| `RfqQuoteMessage` | `messages.application` | `'d'` | 126 |
| `SystemStatusMessage` | `messages.application` | `'n'` | 2 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-millennium-nativetradinggateway-ntgi-v21-2:build
```

