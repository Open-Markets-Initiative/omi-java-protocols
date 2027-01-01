# Miami International Holdings Depth Of Market Retransmission SesM v1.3.a

Generated Java parser for Miax Depth Of Market Retransmission SesM v1.3.a.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MIAX Futures Onyx](..).

## Usage

Gradle project `:miax-onyxfutures-depthofmarketretransmission-sesm-v1-3-a` builds package `omi.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.messages.application.AddOrderMessage;

AddOrderMessage message = new AddOrderMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'\n'` | 35 |
| `AnticipatedOpeningPriceMessage` | `messages.application` | `'\u0005'` | 25 |
| `ComplexInstrumentDefinitionDeprecatedMessage` | `messages.application` | `'\u0002'` | 84 |
| `ComplexInstrumentDefinitionMessage` | `messages.application` | `'\u0011'` | 156 |
| `DeleteOrderMessage` | `messages.application` | `'\f'` | 22 |
| `InstrumentClearMessage` | `messages.application` | `'\t'` | 12 |
| `InstrumentTradingStatusNotificationMessage` | `messages.application` | `'\u0004'` | 14 |
| `ModifyOrderMessage` | `messages.application` | `'\u000B'` | 34 |
| `OpenInterestUpdateMessage` | `messages.application` | `'\u0007'` | 18 |
| `OrderExecutionMessage` | `messages.application` | `'\r'` | 62 |
| `SettlementPriceUpdateMessage` | `messages.application` | `'\u0006'` | 24 |
| `SimpleInstrumentDefinitionMessage` | `messages.application` | `'\u0001'` | 138 |
| `SystemStateMessage` | `messages.application` | `'\u0003'` | 18 |
| `TotalVolumeUpdateMessage` | `messages.application` | `'\b'` | 18 |
| `TradeCancelMessage` | `messages.application` | `'\u000E'` | 36 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :miax-onyxfutures-depthofmarketretransmission-sesm-v1-3-a:build
```

Run the round trip alone:

```
gradle :miax-onyxfutures-depthofmarketretransmission-sesm-v1-3-a:roundTrip
```

