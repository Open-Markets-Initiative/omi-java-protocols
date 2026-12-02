# National Association of Securities Dealers Automated Quotations (Nasdaq) Nordic Pre-Trade Risk Management Prm v1.00.1

Generated Java Flyweights parser for Nasdaq Nordic Pre-Trade Risk Management Prm v1.00.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Nordic Equities](..).

## Usage

Gradle project `:flyweights-nasdaq-nordicequities-riskcontrol-prm-v1-00-1` builds package `omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AccountCurrencySettingResponseMessage` | `messages.application` | `'F'` | 15 |
| `AccountQueryResponseMessage` | `messages.application` | `'Q'` | 4 |
| `AccountRateBreachMessage` | `messages.application` | `'B'` | 15 |
| `AccountSettingsResponseMessage` | `messages.application` | `'C'` | 19 |
| `AccumulatedValuesMessage` | `messages.application` | `'V'` | 73 |
| `ApiPortRateBreachMessage` | `messages.application` | `'P'` | 8 |
| `LimitSettingsResponseMessage` | `messages.application` | `'L'` | 109 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `MarketSegmentRestrictionResponseMessage` | `messages.application` | `'S'` | 21 |
| `ModifyAccountCurrencySettingMessage` | `messages.application` | `'F'` | 15 |
| `ModifyAccountSettingsMessage` | `messages.application` | `'C'` | 19 |
| `ModifyLimitSettingsMessage` | `messages.application` | `'L'` | 109 |
| `ModifyMarketSegmentRestrictionMessage` | `messages.application` | `'S'` | 13 |
| `ModifyOrderBookRestrictionMessage` | `messages.application` | `'R'` | 15 |
| `OrderBookRestrictionResponseMessage` | `messages.application` | `'R'` | 23 |
| `RejectMessage` | `messages.application` | `'J'` | 5 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Debug Packet: 'Debug Text' is not a field of fixed width and position, which is all Flyweights reads yet
- Login Accepted Packet: 'Accepted Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Login Request Packet: 'Requested Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Sequenced Data Packet: 'Sequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet
- Unsequenced Data Packet: 'Unsequenced Message' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nordicequities-riskcontrol-prm-v1-00-1:build
```

