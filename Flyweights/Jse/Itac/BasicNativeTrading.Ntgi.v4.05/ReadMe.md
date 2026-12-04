# JSE Limited Basic Native Trading Gateway Ntgi v4.05

Generated Java Flyweights parser for Jse Basic Native Trading Gateway Ntgi v4.05.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Integrated Trading and Clearing](..).

## Usage

Gradle project `:flyweights-jse-itac-basicnativetrading-ntgi-v4-05` builds package `omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessRejectMessage` | `messages.application` | `'j'` | 49 |
| `LogonMessage` | `messages.application` | `'A'` | 60 |
| `LogonResponseMessage` | `messages.application` | `'B'` | 8 |
| `LogoutMessage` | `messages.application` | `'5'` | 20 |
| `MissedMessageRequestAckMessage` | `messages.application` | `'N'` | 1 |
| `MissedMessageRequestMessage` | `messages.application` | `'M'` | 5 |
| `NewOrderCrossMessage` | `messages.application` | `'C'` | 135 |
| `OrderCancelRejectMessage` | `messages.application` | `'9'` | 50 |
| `OrderCancelRequestMessage` | `messages.application` | `'F'` | 75 |
| `OrderMassCancelReportMessage` | `messages.application` | `'r'` | 39 |
| `OrderMassCancelRequestMessage` | `messages.application` | `'q'` | 33 |
| `RejectMessage` | `messages.application` | `'3'` | 55 |
| `SystemStatusMessage` | `messages.application` | `'n'` | 2 |
| `TransmissionCompleteMessage` | `messages.application` | `'P'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Execution Report Message: its layout is not one the Classes target can lay out either
- New Order Message: its layout is not one the Classes target can lay out either
- News Message: 'Orig Time' is a TextClock field, which Flyweights does not read yet
- Order Cancel Replace Request Message: 'Expire Time' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jse-itac-basicnativetrading-ntgi-v4-05:build
```

