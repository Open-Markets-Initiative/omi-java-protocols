# National Equities Exchange and Quotations Neeq Tcp Market Data BjseBinary v1.1

Generated Java parser for Neeq Neeq Tcp Market Data BjseBinary v1.1.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [National Equities Exchange and Quotations](..).

## Usage

Gradle project `:neeq-neeqsecurities-tcpmarketdata-bjsebinary-v1-1` builds package `omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.AgreementTradingOrderTickMessage;

AgreementTradingOrderTickMessage message = new AgreementTradingOrderTickMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AgreementTradingOrderTickMessage` | `messages.application` |  | 54 |
| `AnnouncementMessage` | `messages.application` |  | 167 |
| `AuctionTradingSnapshotMessage` | `messages.application` |  | 69 |
| `BondSpotMatchingLargeOrderTickMessage` | `messages.application` |  | 53 |
| `BondSpotMatchingLargeTradeTickMessage` | `messages.application` |  | 76 |
| `BondSpotNegotiatedTradeTickMessage` | `messages.application` |  | 76 |
| `BondSpotTradingSnapshotMessage` | `messages.application` |  | 97 |
| `BusinessRejectMessage` | `messages.application` |  | 74 |
| `ChannelHeartbeatMessage` | `messages.application` |  | 20 |
| `IndexSnapshotMessage` | `messages.application` |  | 69 |
| `LogonMessage` | `messages.application` |  | 92 |
| `LogoutMessage` | `messages.application` |  | 204 |
| `RetransmissionMessage` | `messages.application` |  | 52 |
| `SecuritiesLendingOrderTickMessage` | `messages.application` |  | 53 |
| `SecuritiesLendingTradeTickMessage` | `messages.application` |  | 74 |
| `SecurityRealTimeStatusMessage` | `messages.application` |  | 66 |
| `SnapshotChannelStatisticsMessage` | `messages.application` |  | 14 |
| `HeartbeatMessage` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :neeq-neeqsecurities-tcpmarketdata-bjsebinary-v1-1:build
```

Run the round trip alone:

```
gradle :neeq-neeqsecurities-tcpmarketdata-bjsebinary-v1-1:roundTrip
```

