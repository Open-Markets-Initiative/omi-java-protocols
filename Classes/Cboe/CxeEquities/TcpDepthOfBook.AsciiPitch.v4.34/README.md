# Chicago Board Options Exchange Tcp Depth Of Book AsciiPitch v4.34

Generated Java parser for Cboe Tcp Depth Of Book AsciiPitch v4.34.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Cboe CXE](..).

## Usage

Gradle project `:cboe-cxeequities-tcpdepthofbook-asciipitch-v4-34` builds package `omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AddOrderMessage;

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
| `AddOrderMessage` | `messages.application` | `'K'` | 36 |
| `AddOrderMessageLongForm` | `messages.application` | `'M'` | 51 |
| `AuctionSummaryMessage` | `messages.application` | `'f'` | 38 |
| `AuctionUpdateMessage` | `messages.application` | `'b'` | 59 |
| `OrderCancelMessage` | `messages.application` | `'F'` | 18 |
| `OrderCancelMessageLongForm` | `messages.application` | `'G'` | 22 |
| `OrderExecutedMessage` | `messages.application` | `'N'` | 34 |
| `OrderExecutedMessageLongForm` | `messages.application` | `'g'` | 38 |
| `StatisticsMessage` | `messages.application` | `'Y'` | 29 |
| `SymbolClearMessage` | `messages.application` | `'h'` | 8 |
| `TradeMessage` | `messages.application` | `'V'` | 52 |
| `TradeMessageExtendedForm` | `messages.application` | `'v'` | 89 |
| `TradeMessageLongForm` | `messages.application` | `'W'` | 67 |
| `TradeMessageUnknownSymbol` | `messages.application` | `'w'` | 93 |
| `TradingStatusMessage` | `messages.application` | `'a'` | 12 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :cboe-cxeequities-tcpdepthofbook-asciipitch-v4-34:build
```

Run the round trip alone:

```
gradle :cboe-cxeequities-tcpdepthofbook-asciipitch-v4-34:roundTrip
```

