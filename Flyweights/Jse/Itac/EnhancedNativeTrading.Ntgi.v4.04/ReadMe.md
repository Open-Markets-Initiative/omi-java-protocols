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
| `LogonMessage` | `messages.application` | `'A'` | 60 |
| `LogonResponseMessage` | `messages.application` | `'B'` | 8 |
| `LogoutMessage` | `messages.application` | `'5'` | 20 |
| `MissedMessageRequestAckMessage` | `messages.application` | `'N'` | 1 |
| `MissedMessageRequestMessage` | `messages.application` | `'M'` | 5 |
| `OrderCancelRequestMessage` | `messages.application` | `'F'` | 85 |
| `OrderMassCancelRequestMessage` | `messages.application` | `'q'` | 33 |
| `RejectMessage` | `messages.application` | `'3'` | 55 |
| `SecurityDefinitionResponseMessage` | `messages.application` | `'R'` | 20 |
| `SystemStatusMessage` | `messages.application` | `'n'` | 2 |
| `TransmissionCompleteMessage` | `messages.application` | `'P'` | 1 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Business Reject Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Message: 'Expire Time' is a TextClock field, which Flyweights does not read yet
- News Message: 'Orig Time' is a TextClock field, which Flyweights does not read yet
- Order Cancel Reject Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Cancel Replace Request Message: 'Expire Time' is a TextClock field, which Flyweights does not read yet
- Order Mass Cancel Report Message: 'Transact Time' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Request Message: 'Maturity Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jse-itac-enhancednativetrading-ntgi-v4-04:build
```

