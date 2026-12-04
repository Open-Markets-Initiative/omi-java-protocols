# The London Metal Exchange LMEsource Level3 Retransmission LmeSource v4.18

Generated Java parser for Lme LMEsource Level3 Retransmission LmeSource v4.18.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [LMEselect](..).

## Usage

Gradle project `:lme-lmeselect-level3retransmission-lmesource-v4-18` builds package `omi.lme.lmeselect.level3retransmission.lmesource.v4_18`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application.CrossRequestMessage;

CrossRequestMessage message = new CrossRequestMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CrossRequestMessage` | `messages.application` |  | 40 |
| `IndicativeOpeningPriceMessage` | `messages.application` |  | 40 |
| `LogonMessage` | `messages.application` |  | 12 |
| `LogonResponseMessage` | `messages.application` |  | 4 |
| `MarketStateContractMessage` | `messages.application` |  | 42 |
| `MarketStateInstrumentMessage` | `messages.application` |  | 40 |
| `OrderAddMessage` | `messages.application` |  | 68 |
| `OrderAmendMessage` | `messages.application` |  | 68 |
| `OrderBookClearMessage` | `messages.application` |  | 18 |
| `OrderCancelMessage` | `messages.application` |  | 52 |
| `OrderExecutedMessage` | `messages.application` |  | 53 |
| `QuoteRequestMessage` | `messages.application` |  | 26 |
| `RetransmissionRequestMessage` | `messages.application` |  | 12 |
| `RetransmissionResponseMessage` | `messages.application` |  | 12 |
| `SequenceResetMessage` | `messages.application` |  | 4 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :lme-lmeselect-level3retransmission-lmesource-v4-18:build
```

Run the round trip alone:

```
gradle :lme-lmeselect-level3retransmission-lmesource-v4-18:roundTrip
```

