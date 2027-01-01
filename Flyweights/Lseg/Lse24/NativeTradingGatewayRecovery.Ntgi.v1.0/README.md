# London Stock Exchange LSE 24 Native Trading Gateway Recovery Ntgi v1.0

Generated Java Flyweights parser for Lseg LSE 24 Native Trading Gateway Recovery Ntgi v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [London Stock Exchange 24](..).

## Usage

Gradle project `:flyweights-lseg-lse24-nativetradinggatewayrecovery-ntgi-v1-0` builds package `omi.flyweights.lseg.lse24.nativetradinggatewayrecovery.ntgi.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ExecutionReportMessage` | `messages.application` | `'8'` | 151 |
| `LogonMessage` | `messages.session` | `'A'` | 76 |
| `LogonReplyMessage` | `messages.session` | `'B'` | 34 |
| `LogoutMessage` | `messages.session` | `'5'` | 20 |
| `MissedMessageReportMessage` | `messages.session` | `'P'` | 1 |
| `MissedMessageRequestAckMessage` | `messages.session` | `'N'` | 1 |
| `MissedMessageRequestMessage` | `messages.session` | `'M'` | 5 |
| `OrderMassCancelReportMessage` | `messages.application` | `'r'` | 52 |
| `QuoteAckMessage` | `messages.application` | `'e'` | 65 |
| `QuoteRequestMessage` | `messages.application` | `'a'` | 180 |
| `QuoteRequestRejectMessage` | `messages.application` | `'b'` | 110 |
| `QuoteResponseMessage` | `messages.application` | `'f'` | 88 |
| `QuoteStatusReportMessage` | `messages.application` | `'c'` | 143 |
| `RejectMessage` | `messages.session` | `'3'` | 55 |
| `RfqExecutionReportMessage` | `messages.application` | `'g'` | 153 |
| `RfqQuoteMessage` | `messages.application` | `'d'` | 142 |
| `SystemStatusMessage` | `messages.session` | `'n'` | 2 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-lse24-nativetradinggatewayrecovery-ntgi-v1-0:build
```

