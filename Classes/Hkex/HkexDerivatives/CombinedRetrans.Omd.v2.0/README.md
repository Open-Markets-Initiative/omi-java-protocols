# Hong Kong Exchanges and Clearing Orion Market Data Derivatives Combined Retransmission Omd v2.0

Generated Java parser for Hkex Orion Market Data Derivatives Combined Retransmission Omd v2.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Hkex Derivatives Market](..).

## Usage

Gradle project `:hkex-hkexderivatives-combinedretrans-omd-v2-0` builds package `omi.hkex.hkexderivatives.combinedretrans.omd.v2_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.AddOrder;

AddOrder message = new AddOrder();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrder` | `messages.application` |  | 32 |
| `AggregateImpliedOrder` | `messages.application` |  | 22 |
| `AggregateOrderBookUpdateMessage` | `messages.application` |  | 8 |
| `CalculatedOpeningPriceMessage` | `messages.application` |  | 24 |
| `ClassDefinition` | `messages.application` |  | 116 |
| `CombinationDefinition` | `messages.application` |  | 16 |
| `CommodityAndClassStatus` | `messages.application` |  | 10 |
| `CommodityDefinition` | `messages.application` |  | 82 |
| `DeleteOrder` | `messages.application` |  | 14 |
| `DisasterRecoverySignalMessage` | `messages.application` |  | 4 |
| `ImpliedVolatilityMessage` | `messages.application` |  | 8 |
| `InstrumentDefinition` | `messages.application` |  | 116 |
| `InstrumentStatus` | `messages.application` |  | 8 |
| `Logon` | `messages.application` |  | 12 |
| `LogonResponse` | `messages.application` |  | 4 |
| `MarketAlertMessage` | `messages.application` |  | 332 |
| `MarketStatus` | `messages.application` |  | 36 |
| `ModifyOrder` | `messages.application` |  | 32 |
| `OpenInterestMessage` | `messages.application` |  | 24 |
| `OrderbookClearMessage` | `messages.application` |  | 4 |
| `QuoteRequest` | `messages.application` |  | 12 |
| `RefreshComplete` | `messages.application` |  | 4 |
| `RetransmissionRequest` | `messages.application` |  | 12 |
| `RetransmissionResponse` | `messages.application` |  | 12 |
| `SequenceReset` | `messages.application` |  | 4 |
| `ThmTrigger` | `messages.application` |  | 14 |
| `Trade` | `messages.application` |  | 54 |
| `TradeAmendmentMessage` | `messages.application` |  | 36 |
| `TradeStatisticsMessage` | `messages.application` |  | 56 |
| `VcmEnd` | `messages.application` |  | 20 |
| `VcmTrigger` | `messages.application` |  | 46 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :hkex-hkexderivatives-combinedretrans-omd-v2-0:build
```

Run the round trip alone:

```
gradle :hkex-hkexderivatives-combinedretrans-omd-v2-0:roundTrip
```

