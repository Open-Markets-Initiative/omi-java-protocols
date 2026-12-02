# Coinbase Market Data Api Sbe v1.9

Generated Java Flyweights parser for Coinbase Market Data Api Sbe v1.9.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Coinbase Derivatives](..).

## Usage

Gradle project `:flyweights-coinbase-coinbasederivatives-marketdataapi-sbe-v1-9` builds package `omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_9`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EndOfCycleMessage` | `messages.application` |  | 4 |
| `EndOfSnapshotMessage` | `messages.application` |  | 216 |
| `OrderSnapshotMessage` | `messages.application` |  | 30 |
| `RetransmitRejectMessage` | `messages.application` |  | 49 |
| `RetransmitRequestMessage` | `messages.application` |  | 9 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Funding Rate Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Implied Order Update Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Market Stat Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Open Interest Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Option Instrument Definition Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Delete Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Put Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Outright Instrument Definition Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Spread Instrument Definition Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Spread Trade Amend Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Start Of Option Instrument Snapshot Message: 'Logical Expiry' is not a field of fixed width and position, which is all Flyweights reads yet
- Start Of Outright Instrument Snapshot Message: 'Logical Expiry' is not a field of fixed width and position, which is all Flyweights reads yet
- Start Of Spread Instrument Snapshot Message: 'Logical Expiry' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Amend Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Bust Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Session Volume Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Trade Summary Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet
- Trading Status Update Message: 'Instr Header' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-coinbase-coinbasederivatives-marketdataapi-sbe-v1-9:build
```

