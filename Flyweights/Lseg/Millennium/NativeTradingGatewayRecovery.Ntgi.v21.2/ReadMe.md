# London Stock Exchange Native Trading Gateway Recovery Ntgi v21.2

Generated Java Flyweights parser for Lseg Native Trading Gateway Recovery Ntgi v21.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Millennium Exchange](..).

## Usage

Gradle project `:flyweights-lseg-millennium-nativetradinggatewayrecovery-ntgi-v21-2` builds package `omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExecutionReportMessage` | `messages.application` | `'8'` | 151 |
| `LogonMessage` | `messages.application` | `'A'` | 76 |
| `LogonReplyMessage` | `messages.application` | `'B'` | 34 |
| `LogoutMessage` | `messages.application` | `'5'` | 20 |
| `MissedMessageReportMessage` | `messages.application` | `'P'` | 1 |
| `MissedMessageRequestAckMessage` | `messages.application` | `'N'` | 1 |
| `MissedMessageRequestMessage` | `messages.application` | `'M'` | 5 |
| `OrderMassCancelReportMessage` | `messages.application` | `'r'` | 52 |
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
gradle :flyweights-lseg-millennium-nativetradinggatewayrecovery-ntgi-v21-2:build
```

