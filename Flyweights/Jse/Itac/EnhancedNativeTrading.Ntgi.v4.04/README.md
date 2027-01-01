# JSE Limited Enhanced Native Trading Gateway Ntgi v4.04

Generated Java Flyweights parser for Jse Enhanced Native Trading Gateway Ntgi v4.04.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Integrated Trading and Clearing](..).

## Usage

Gradle project `:flyweights-jse-itac-enhancednativetrading-ntgi-v4-04` builds package `omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessRejectMessage` | `messages.application` | `'j'` | 49 |
| `ExecutionReportMessage` | `messages.application` | `'8'` | 152 |
| `LogonMessage` | `messages.application` | `'A'` | 60 |
| `LogonResponseMessage` | `messages.application` | `'B'` | 8 |
| `LogoutMessage` | `messages.application` | `'5'` | 20 |
| `MissedMessageRequestAckMessage` | `messages.application` | `'N'` | 1 |
| `MissedMessageRequestMessage` | `messages.application` | `'M'` | 5 |
| `NewOrderMessage` | `messages.application` | `'D'` | 121 |
| `NewsMessage` | `messages.application` | `'Z'` | 1188 |
| `OrderCancelRejectMessage` | `messages.application` | `'9'` | 60 |
| `OrderCancelReplaceRequestMessage` | `messages.application` | `'G'` | 142 |
| `OrderCancelRequestMessage` | `messages.application` | `'F'` | 85 |
| `OrderMassCancelReportMessage` | `messages.application` | `'r'` | 39 |
| `OrderMassCancelRequestMessage` | `messages.application` | `'q'` | 33 |
| `RejectMessage` | `messages.application` | `'3'` | 55 |
| `SecurityDefinitionRequestMessage` | `messages.application` | `'O'` | 77 |
| `SecurityDefinitionResponseMessage` | `messages.application` | `'R'` | 20 |
| `SystemStatusMessage` | `messages.application` | `'n'` | 2 |
| `TransmissionCompleteMessage` | `messages.application` | `'P'` | 1 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jse-itac-enhancednativetrading-ntgi-v4-04:build
```

