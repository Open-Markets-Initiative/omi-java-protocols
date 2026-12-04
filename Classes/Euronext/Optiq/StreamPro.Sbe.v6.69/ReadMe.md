# Euronext Stream Pro Sbe v6.69

Generated Java parser for Euronext Stream Pro Sbe v6.69.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:euronext-optiq-streampro-sbe-v6-69` builds package `omi.euronext.optiq.streampro.sbe.v6_69`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.euronext.optiq.streampro.sbe.v6_69.messages.application.ChannelsConfigurationMessage;

ChannelsConfigurationMessage message = new ChannelsConfigurationMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ChannelsConfigurationMessage` | `messages.application` |  | 793 |
| `ContractStandingDataMessage` | `messages.application` |  | 193 |
| `EndOfDayMessage` | `messages.application` |  | 10 |
| `EndOfSnapshotMessage` | `messages.application` |  | 16 |
| `FullTradeInformationMessage` | `messages.application` |  | 454 |
| `HealthStatusMessage` | `messages.application` |  | 16 |
| `IndexSummaryMessage` | `messages.application` |  | 126 |
| `LisPackageStructureMessage` | `messages.application` |  | 77 |
| `MarketStatusChangeMessage` | `messages.application` |  | 12 |
| `MarketUpdateMessage` | `messages.application` |  | 20 |
| `OutrightStandingDataMessage` | `messages.application` |  | 127 |
| `PriceUpdateMessage` | `messages.application` |  | 20 |
| `RealTimeIndexMessage` | `messages.application` |  | 50 |
| `StandingDataMessage` | `messages.application` |  | 453 |
| `StartOfDayMessage` | `messages.application` |  | 10 |
| `StartOfSnapshotMessage` | `messages.application` |  | 16 |
| `StatisticsMessage` | `messages.application` |  | 15 |
| `StrategyStandingDataMessage` | `messages.application` |  | 54 |
| `TechnicalNotificationMessage` | `messages.application` |  | 30 |
| `TimetableMessage` | `messages.application` |  | 18 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :euronext-optiq-streampro-sbe-v6-69:build
```

Run the round trip alone:

```
gradle :euronext-optiq-streampro-sbe-v6-69:roundTrip
```

