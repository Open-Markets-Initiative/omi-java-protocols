# Hong Kong Exchanges and Clearing Orion Market Data Cash Index Retransmission Omd v1.44

Generated Java Flyweights parser for Hkex Orion Market Data Cash Index Retransmission Omd v1.44.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Hkex Securities Market](..).

## Usage

Gradle project `:flyweights-hkex-hkexsecurities-indexretrans-omd-v1-44` builds package `omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_44`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `DisasterRecoverySignalMessage` | `messages.application` |  | 4 |
| `IndexDataMessage` | `messages.application` |  | 108 |
| `IndexDefinitionMessage` | `messages.application` |  | 16 |
| `LogonMessage` | `messages.application` |  | 12 |
| `LogonResponseMessage` | `messages.application` |  | 4 |
| `RefreshCompleteMessage` | `messages.application` |  | 4 |
| `RetransmissionRequestMessage` | `messages.application` |  | 12 |
| `RetransmissionResponseMessage` | `messages.application` |  | 12 |
| `SequenceResetMessage` | `messages.application` |  | 4 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-hkex-hkexsecurities-indexretrans-omd-v1-44:build
```

