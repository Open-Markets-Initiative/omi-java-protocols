# Financial Industry Regulatory Authority Bulletin Board Dissemination Service Dfi v2018.1A

Generated Java Flyweights parser for Finra Bulletin Board Dissemination Service Dfi v2018.1A.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Finra OTC](..).

## Usage

Gradle project `:flyweights-finra-finraotc-bbds-dfi-v2018-1a` builds package `omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfDayMessage` | `messages.application` | `'J'` | 20 |
| `EndOfRetransmissionRequestsMessage` | `messages.application` | `'K'` | 20 |
| `EndOfTradeReportingMessage` | `messages.application` | `'X'` | 20 |
| `EndOfTransmissionsMessage` | `messages.application` | `'Z'` | 20 |
| `LineIntegrityMessage` | `messages.application` | `'T'` | 20 |
| `MarketSessionCloseMessage` | `messages.application` | `'C'` | 20 |
| `MarketSessionOpenMessage` | `messages.application` | `'O'` | 20 |
| `SequenceNumberResetMessage` | `messages.application` | `'L'` | 20 |
| `StartOfDayMessage` | `messages.application` | `'I'` | 20 |
| `TradingActionMessage` | `messages.application` | `'H'` | 45 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- General Administrative Message: 'Text' ends at a byte it is searched for, which Flyweights does not search for yet
- Market Participant Quote Update Message: 'Inside Appendage' is optional, and not a field of fixed width, which is all Flyweights reads of an optional member yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-finra-finraotc-bbds-dfi-v2018-1a:build
```

