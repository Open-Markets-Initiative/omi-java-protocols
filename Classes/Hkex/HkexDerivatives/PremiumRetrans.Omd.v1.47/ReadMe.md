# Hong Kong Exchanges and Clearing Orion Market Data Derivatives Premium Retransmission Omd v1.47

Generated Java parser for Hkex Orion Market Data Derivatives Premium Retransmission Omd v1.47.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Hkex Derivatives Market](..).

## Usage

Gradle project `:hkex-hkexderivatives-premiumretrans-omd-v1-47` builds package `omi.hkex.hkexderivatives.premiumretrans.omd.v1_47`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.hkex.hkexderivatives.premiumretrans.omd.v1_47.messages.application.AggregateOrderBookUpdateMessage;

AggregateOrderBookUpdateMessage message = new AggregateOrderBookUpdateMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AggregateOrderBookUpdateMessage` | `messages.application` |  | 8 |
| `CalculatedOpeningPriceMessage` | `messages.application` |  | 20 |
| `ClassDefinitionMessage` | `messages.application` |  | 114 |
| `CombinationDefinitionMessage` | `messages.application` |  | 16 |
| `CommodityDefinitionMessage` | `messages.application` |  | 90 |
| `CommodityStatusMessage` | `messages.application` |  | 4 |
| `DisasterRecoverySignalMessage` | `messages.application` |  | 4 |
| `ImpliedVolatilityMessage` | `messages.application` |  | 8 |
| `Logon` | `messages.application` |  | 12 |
| `LogonResponse` | `messages.application` |  | 4 |
| `MarketAlertMessage` | `messages.application` |  | 328 |
| `MarketStatusMessage` | `messages.application` |  | 48 |
| `OpenInterestMessage` | `messages.application` |  | 36 |
| `QuoteRequest` | `messages.application` |  | 12 |
| `RefreshComplete` | `messages.application` |  | 4 |
| `RetransmissionRequest` | `messages.application` |  | 12 |
| `RetransmissionResponse` | `messages.application` |  | 12 |
| `SequenceReset` | `messages.application` |  | 4 |
| `SeriesDefinitionBaseMessage` | `messages.application` |  | 56 |
| `SeriesDefinitionExtendedMessage` | `messages.application` |  | 100 |
| `SeriesStatisticsMessage` | `messages.application` |  | 44 |
| `SeriesStatusMessage` | `messages.application` |  | 8 |
| `TradeAmendmentMessage` | `messages.application` |  | 36 |
| `TradeMessage` | `messages.application` |  | 52 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :hkex-hkexderivatives-premiumretrans-omd-v1-47:build
```

Run the round trip alone:

```
gradle :hkex-hkexderivatives-premiumretrans-omd-v1-47:roundTrip
```

