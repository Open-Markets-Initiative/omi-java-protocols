# Investors Exchange Market Data Sbe v1.04

Generated Java parser for Iex Market Data Sbe v1.04.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [IEX Options](..).

## Usage

Gradle project `:iex-iexoptions-marketdata-sbe-v1-04` builds package `omi.iex.iexoptions.marketdata.sbe.v1_04`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.AddOrderCustomerMessage;

AddOrderCustomerMessage message = new AddOrderCustomerMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.iex.iexoptions.marketdata.sbe.v1_04.dispatch.PacketDecoder;
import omi.iex.iexoptions.marketdata.sbe.v1_04.types.Message;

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
| `AddOrderCustomerMessage` | `messages.application` |  | 34 |
| `AddOrderNonCustomerMessage` | `messages.application` |  | 33 |
| `DeepTradeBreakMessage` | `messages.application` |  | 20 |
| `DeleteOrderMessage` | `messages.application` |  | 20 |
| `HeartbeatMessage` | `messages.application` |  | 12 |
| `InstrumentClearMessage` | `messages.application` |  | 12 |
| `LiquidityEventCancelMessage` | `messages.application` |  | 16 |
| `LiquidityEventExecutionMessage` | `messages.application` |  | 36 |
| `LiquidityEventNotificationMessage` | `messages.application` |  | 39 |
| `ModifyOrderMessage` | `messages.application` |  | 33 |
| `OptionsAuctionSummaryMessage` | `messages.application` |  | 25 |
| `OptionsAuctionWidthUpdateMessage` | `messages.application` |  | 13 |
| `OrderExecutionMessage` | `messages.application` |  | 45 |
| `QuoteUpdateCustomerInterestMessage` | `messages.application` |  | 45 |
| `QuoteUpdateNoCustomerInterestMessage` | `messages.application` |  | 37 |
| `RetransmissionRequestMessage` | `messages.application` |  | 41 |
| `RetransmissionResponseMessage` | `messages.application` |  | 26 |
| `SequenceNumberResetMessage` | `messages.application` |  | 20 |
| `SessionShutdownMessage` | `messages.application` |  | 12 |
| `SnapshotHeaderMessage` | `messages.application` |  | 20 |
| `SymbolMappingMessage` | `messages.application` |  | 68 |
| `TopsTradeBreakMessage` | `messages.application` |  | 21 |
| `TradeCorrectionMessage` | `messages.application` |  | 41 |
| `TradeMessage` | `messages.application` |  | 33 |
| `TradingStatusMessage` | `messages.application` |  | 13 |
| `UnderlyingRefDataMessage` | `messages.application` |  | 31 |
| `ServerHeartbeatMessage` | `messages.session` |  | 0 |
| `ClientHeartbeatMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :iex-iexoptions-marketdata-sbe-v1-04:build
```

Run the round trip alone:

```
gradle :iex-iexoptions-marketdata-sbe-v1-04:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :iex-iexoptions-marketdata-sbe-v1-04:captureTest -Pcapture=/path/to/capture.pcap
```

