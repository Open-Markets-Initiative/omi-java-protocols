# Coinbase Market Data Api Sbe v1.10

Generated Java parser for Coinbase Market Data Api Sbe v1.10.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Coinbase Derivatives](..).

## Usage

Gradle project `:coinbase-coinbasederivatives-marketdataapi-sbe-v1-10` builds package `omi.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.EndOfCycleMessage;

EndOfCycleMessage message = new EndOfCycleMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.dispatch.PacketDecoder;
import omi.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;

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
| `EndOfCycleMessage` | `messages.application` |  | 4 |
| `EndOfSnapshotMessage` | `messages.application` |  | 216 |
| `FundingRateMessage` | `messages.application` |  | 71 |
| `ImpliedOrderUpdateMessage` | `messages.application` |  | 46 |
| `MarketStatMessage` | `messages.application` |  | 31 |
| `OpenInterestMessage` | `messages.application` |  | 26 |
| `OptionInstrumentDefinitionMessage` | `messages.application` |  | 167 |
| `OrderDeleteMessage` | `messages.application` |  | 30 |
| `OrderPutMessage` | `messages.application` |  | 42 |
| `OrderSnapshotMessage` | `messages.application` |  | 30 |
| `OutrightInstrumentDefinitionMessage` | `messages.application` |  | 182 |
| `RetransmitRejectMessage` | `messages.application` |  | 49 |
| `RetransmitRequestMessage` | `messages.application` |  | 9 |
| `SpreadInstrumentDefinitionMessage` | `messages.application` |  | 175 |
| `SpreadTradeAmendMessage` | `messages.application` |  | 94 |
| `StartOfOptionInstrumentSnapshotMessage` | `messages.application` |  | 142 |
| `StartOfOutrightInstrumentSnapshotMessage` | `messages.application` |  | 139 |
| `StartOfSpreadInstrumentSnapshotMessage` | `messages.application` |  | 132 |
| `TradeAmendMessage` | `messages.application` |  | 62 |
| `TradeBustMessage` | `messages.application` |  | 46 |
| `TradeMessage` | `messages.application` |  | 58 |
| `TradeSessionVolumeMessage` | `messages.application` |  | 34 |
| `TradeSummaryMessage` | `messages.application` |  | 58 |
| `TradingStatusUpdateMessage` | `messages.application` |  | 40 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :coinbase-coinbasederivatives-marketdataapi-sbe-v1-10:build
```

Run the round trip alone:

```
gradle :coinbase-coinbasederivatives-marketdataapi-sbe-v1-10:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :coinbase-coinbasederivatives-marketdataapi-sbe-v1-10:captureTest -Pcapture=/path/to/capture.pcap
```

