# Chicago Board Options Exchange Tcp One Equities CboeOne v1.4.13

Generated Java parser for Cboe Tcp One Equities CboeOne v1.4.13.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Cboe Titanium Consolidated](..).

## Usage

Gradle project `:cboe-titaniumconsolidated-tcponeequities-cboeone-v1-4-13` builds package `omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application.BestQuoteUpdateMessage;

BestQuoteUpdateMessage message = new BestQuoteUpdateMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.dispatch.PacketStream;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.types.Message;

PacketStream stream = new PacketStream();
for (PacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

A record stating a length that is not valid fails the stream, which then reads nothing more.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BestQuoteUpdateMessage` | `messages.application` |  | 33 |
| `CboeMarketStatusMessage` | `messages.application` |  | 11 |
| `CboeOneLoginMessage` | `messages.application` |  | 24 |
| `ClearQuoteMessage` | `messages.application` |  | 17 |
| `ExpandedBestQuoteUpdateMessage` | `messages.application` |  | 39 |
| `ExpandedClearQuoteMessage` | `messages.application` |  | 23 |
| `ExpandedFractionalEndOfDaySummaryMessage` | `messages.application` |  | 63 |
| `ExpandedFractionalSymbolSummaryMessage` | `messages.application` |  | 71 |
| `ExpandedFractionalTradeBreakMessage` | `messages.application` |  | 48 |
| `ExpandedFractionalTradeMessage` | `messages.application` |  | 64 |
| `ExpandedOpeningClosingPriceMessage` | `messages.application` |  | 32 |
| `ExpandedTradingStatusMessage` | `messages.application` |  | 25 |
| `FractionalEndOfDaySummaryMessage` | `messages.application` |  | 57 |
| `FractionalSymbolSummaryMessage` | `messages.application` |  | 65 |
| `FractionalTradeBreakMessage` | `messages.application` |  | 42 |
| `FractionalTradeMessage` | `messages.application` |  | 58 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `OpeningClosingPriceMessage` | `messages.application` |  | 26 |
| `ReplayCompleteMessage` | `messages.application` |  | 4 |
| `RpiMessage` | `messages.application` |  | 18 |
| `TradingStatusMessage` | `messages.application` |  | 19 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :cboe-titaniumconsolidated-tcponeequities-cboeone-v1-4-13:build
```

Run the round trip alone:

```
gradle :cboe-titaniumconsolidated-tcponeequities-cboeone-v1-4-13:roundTrip
```

