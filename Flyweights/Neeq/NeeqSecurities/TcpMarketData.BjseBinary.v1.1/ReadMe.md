# National Equities Exchange and Quotations Neeq Tcp Market Data BjseBinary v1.1

Generated Java Flyweights parser for Neeq Neeq Tcp Market Data BjseBinary v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [National Equities Exchange and Quotations](..).

## Usage

Gradle project `:flyweights-neeq-neeqsecurities-tcpmarketdata-bjsebinary-v1-1` builds package `omi.flyweights.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AgreementTradingOrderTickMessage` | `messages.application` |  | 54 |
| `BondSpotMatchingLargeOrderTickMessage` | `messages.application` |  | 53 |
| `BondSpotMatchingLargeTradeTickMessage` | `messages.application` |  | 76 |
| `BondSpotNegotiatedTradeTickMessage` | `messages.application` |  | 76 |
| `BusinessRejectMessage` | `messages.application` |  | 74 |
| `ChannelHeartbeatMessage` | `messages.application` |  | 20 |
| `LogonMessage` | `messages.application` |  | 92 |
| `LogoutMessage` | `messages.application` |  | 204 |
| `RetransmissionMessage` | `messages.application` |  | 52 |
| `SecuritiesLendingOrderTickMessage` | `messages.application` |  | 53 |
| `SecuritiesLendingTradeTickMessage` | `messages.application` |  | 74 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Announcement Message: 'Raw Data' is not a field of fixed width and position, which is all Flyweights reads yet
- Auction Trading Snapshot Message: 'Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Bond Spot Trading Snapshot Message: 'Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Index Snapshot Message: 'Index Md Entries' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Security Real Time Status Message: 'Switch' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Snapshot Channel Statistics Message: 'Md Stream I Ds' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-neeq-neeqsecurities-tcpmarketdata-bjsebinary-v1-1:build
```

