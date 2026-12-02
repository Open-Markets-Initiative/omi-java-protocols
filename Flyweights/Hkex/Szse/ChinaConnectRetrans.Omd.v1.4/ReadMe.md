# Hong Kong Exchanges and Clearing Orion Market Data China Connect Retransmission Omd v1.4

Generated Java Flyweights parser for Hkex Orion Market Data China Connect Retransmission Omd v1.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Shenzhen Stock Exchange](..).

## Usage

Gradle project `:flyweights-hkex-szse-chinaconnectretrans-omd-v1-4` builds package `omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DisasterRecoverySignalMessage` | `messages.application` |  | 4 |
| `LogonMessage` | `messages.application` |  | 12 |
| `LogonResponseMessage` | `messages.application` |  | 4 |
| `MarketDefinitionMessage` | `messages.application` |  | 36 |
| `RetransmissionRequestMessage` | `messages.application` |  | 12 |
| `RetransmissionResponseMessage` | `messages.application` |  | 12 |
| `SecurityStatusMessage` | `messages.application` |  | 16 |
| `SequenceResetMessage` | `messages.application` |  | 4 |
| `StatisticsMessage` | `messages.application` |  | 48 |
| `TopOfBookMessage` | `messages.application` |  | 36 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Security Definition Message: 'Security Name Gb' is a Utf16String field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-hkex-szse-chinaconnectretrans-omd-v1-4:build
```

