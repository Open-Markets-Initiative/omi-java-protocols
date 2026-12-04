# Euronext Market Data Gateway Sbe v5.33

Generated Java parser for Euronext Market Data Gateway Sbe v5.33.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:euronext-optiq-marketdatagateway-sbe-v5-33` builds package `omi.euronext.optiq.marketdatagateway.sbe.v5_33`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.euronext.optiq.marketdatagateway.sbe.v5_33.messages.application.ApaFullTradeInformationMessage;

ApaFullTradeInformationMessage message = new ApaFullTradeInformationMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.euronext.optiq.marketdatagateway.sbe.v5_33.dispatch.PacketDecoder;
import omi.euronext.optiq.marketdatagateway.sbe.v5_33.types.Message;

PacketDecoder.Decoded decoded = PacketDecoder.decode(payload, 0, payload.length);
for (Message message : decoded.messages()) {
    System.out.println(message);
}
```

`decoded.complete()` says whether every counted message lay inside the packet, and `decoded.undecoded()` counts the messages of a type this package does not decode.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApaFullTradeInformationMessage` | `messages.application` |  | 405 |
| `ApaQuotesMessage` | `messages.application` |  | 105 |
| `ApaStandingDataMessage` | `messages.application` |  | 217 |
| `BfInstrumentReferenceMessage` | `messages.application` |  | 658 |
| `BfInstrumentSuspensionMessage` | `messages.application` |  | 22 |
| `BfTradeMessage` | `messages.application` |  | 148 |
| `BfnavMessage` | `messages.application` |  | 109 |
| `ContractStandingDataMessage` | `messages.application` |  | 193 |
| `EndOfDayMessage` | `messages.application` |  | 10 |
| `EndOfSnapshotMessage` | `messages.application` |  | 16 |
| `HealthStatusMessage` | `messages.application` |  | 16 |
| `IndexSummaryMessage` | `messages.application` |  | 126 |
| `LisPackageStructureMessage` | `messages.application` |  | 77 |
| `LongOrderUpdateMessage` | `messages.application` |  | 20 |
| `MarketStatusChangeMessage` | `messages.application` |  | 12 |
| `MarketUpdateMessage` | `messages.application` |  | 20 |
| `OrderUpdateMessage` | `messages.application` |  | 20 |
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
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :euronext-optiq-marketdatagateway-sbe-v5-33:build
```

Run the round trip alone:

```
gradle :euronext-optiq-marketdatagateway-sbe-v5-33:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :euronext-optiq-marketdatagateway-sbe-v5-33:captureTest -Pcapture=/path/to/capture.pcap
```

