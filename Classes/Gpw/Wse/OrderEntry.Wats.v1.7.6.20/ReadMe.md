# Giełda Papierów Wartościowych w Warszawie Warsaw Stock Exchange Native Order Gateway Wats v1.7.6.20

Generated Java parser for Gpw Warsaw Stock Exchange Native Order Gateway Wats v1.7.6.20.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Warsaw Stock Exchange](..).

## Usage

Gradle project `:gpw-wse-orderentry-wats-v1-7-6-20` builds package `omi.gpw.wse.orderentry.wats.v1_7_6_20`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.BidOfferUpdate;

BidOfferUpdate message = new BidOfferUpdate();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BidOfferUpdate` | `messages.application` |  | 29 |
| `ConnectionClose` | `messages.application` |  | 1 |
| `Login` | `messages.application` |  | 20 |
| `LoginResponse` | `messages.application` |  | 11 |
| `MarketMakerCommand` | `messages.application` |  | 5 |
| `MarketMakerCommandResponse` | `messages.application` |  | 7 |
| `MassQuote` | `messages.application` |  | 1184 |
| `MassQuoteResponse` | `messages.application` |  | 703 |
| `OrderAdd` | `messages.application` |  | 151 |
| `OrderAddResponse` | `messages.application` |  | 56 |
| `OrderCancel` | `messages.application` |  | 43 |
| `OrderCancelResponse` | `messages.application` |  | 32 |
| `OrderExecute` | `messages.application` |  | 64 |
| `OrderMassCancel` | `messages.application` |  | 39 |
| `OrderMassCancelResponse` | `messages.application` |  | 48 |
| `OrderModify` | `messages.application` |  | 83 |
| `OrderModifyResponse` | `messages.application` |  | 40 |
| `Reject` | `messages.application` |  | 5 |
| `RequestForExecution` | `messages.application` |  | 5 |
| `Test` | `messages.application` |  | 8 |
| `TestEvent` | `messages.application` |  | 201 |
| `TradeBust` | `messages.application` |  | 4 |
| `TradeCaptureReportDual` | `messages.application` |  | 247 |
| `TradeCaptureReportResponse` | `messages.application` |  | 40 |
| `TradeCaptureReportSingle` | `messages.application` |  | 182 |
| `TradingSessionStatus` | `messages.application` |  | 9 |
| `Logout` | `messages.application` |  | 0 |
| `LogoutResponse` | `messages.application` |  | 0 |
| `Heartbeat` | `messages.application` |  | 0 |
| `GapFill` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :gpw-wse-orderentry-wats-v1-7-6-20:build
```

Run the round trip alone:

```
gradle :gpw-wse-orderentry-wats-v1-7-6-20:roundTrip
```

