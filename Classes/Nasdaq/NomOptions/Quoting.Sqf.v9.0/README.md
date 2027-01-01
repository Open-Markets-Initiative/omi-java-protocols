# National Association of Securities Dealers Automated Quotations (Nasdaq) Specialized Quote Interface Sqf v9.0

Generated Java parser for Nasdaq Specialized Quote Interface Sqf v9.0.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nasdaq Options Market](..).

## Usage

Gradle project `:nasdaq-nomoptions-quoting-sqf-v9-0` builds package `omi.nasdaq.nomoptions.quoting.sqf.v9_0`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nasdaq.nomoptions.quoting.sqf.v9_0.messages.application.ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage;

ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage message = new ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nasdaq.nomoptions.quoting.sqf.v9_0.dispatch.ClientPacketStream;
import omi.nasdaq.nomoptions.quoting.sqf.v9_0.types.Message;

ClientPacketStream stream = new ClientPacketStream();
for (ClientPacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

Each side of the connection has its own stream: `ClientPacketStream`, `ServerPacketStream`. A record stating a length that is not valid fails the stream, which then reads nothing more.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ActiveQpSelfReplenishmentParameterDefinitionNotificationMessage` | `messages.application` |  | 61 |
| `ActiveQpSelfReplenishmentRequestReentryMessage` | `messages.application` |  | 29 |
| `ActiveQpSelfReplenishmentRequestReentryReplyMessage` | `messages.application` |  | 38 |
| `ActiveQpSelfReplenishmentSetLimitMessage` | `messages.application` |  | 29 |
| `ActiveQpSelfReplenishmentSetLimitReplyMessage` | `messages.application` |  | 30 |
| `AddComplexInstrumentReplyMessage` | `messages.application` |  | 13 |
| `AddComplexInstrumentRequestMessage` | `messages.application` |  | 26 |
| `AuctionNotificationMessage` | `messages.application` |  | 69 |
| `ComplexInstrumentDirectoryMessage` | `messages.application` |  | 27 |
| `ComplexInstrumentTradingActionMessage` | `messages.application` |  | 13 |
| `ComplexMsarAcceptMessage` | `messages.application` |  | 35 |
| `ComplexMsarLegNotificationMessage` | `messages.application` |  | 61 |
| `ComplexMsarNotificationMessage` | `messages.application` |  | 55 |
| `ComplexMsarRejectMessage` | `messages.application` |  | 13 |
| `ComplexMsarRequestMessage` | `messages.application` |  | 36 |
| `ComplexQuoteBlockDetailedMessage` | `messages.application` |  | 22 |
| `ComplexQuoteBlockMessage` | `messages.application` |  | 22 |
| `ComplexQuoteExecutionNotificationMessage` | `messages.application` |  | 50 |
| `ComplexQuoteLegExecutionNotificationMessage` | `messages.application` |  | 55 |
| `DebugPacket` | `messages.session` | `'+'` | 0 |
| `DetailedQuoteBlockReplyMessage` | `messages.application` |  | 25 |
| `InstrumentPurgeNotificationMessage` | `messages.application` |  | 49 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 51 |
| `MarketReentryNotificationMessage` | `messages.application` |  | 42 |
| `MarketReentryReplyMessage` | `messages.application` |  | 21 |
| `MarketReentryRequestMessage` | `messages.application` |  | 26 |
| `MmParameterDefinitionNotificationMessage` | `messages.application` |  | 74 |
| `MmParameterDefinitionReplyMessage` | `messages.application` |  | 13 |
| `MmParameterDefinitionRequestMessage` | `messages.application` |  | 74 |
| `MsarAcceptMessage` | `messages.application` |  | 30 |
| `MsarRejectMessage` | `messages.application` |  | 13 |
| `NotificationSubscriptionReplyMessage` | `messages.application` |  | 13 |
| `NotificationSubscriptionRequestMessage` | `messages.application` |  | 36 |
| `OpeningRotationQuoteSpreadMultiplierNotificationMessage` | `messages.application` |  | 22 |
| `QuoteBlockReplyMessage` | `messages.application` |  | 25 |
| `RapidFireConfigNotificationMessage` | `messages.application` |  | 33 |
| `RapidFireConfigReplyMessage` | `messages.application` |  | 5 |
| `RapidFireConfigRequestMessage` | `messages.application` |  | 25 |
| `SimpleInstrumentDirectoryMessage` | `messages.application` |  | 59 |
| `SimpleInstrumentTradingActionMessage` | `messages.application` |  | 13 |
| `SimpleMsarNotificationMessage` | `messages.application` |  | 47 |
| `SimpleMsarRequestMessage` | `messages.application` |  | 30 |
| `SimpleQuoteBlockLongFormDetailedMessage` | `messages.application` |  | 22 |
| `SimpleQuoteBlockLongFormMessage` | `messages.application` |  | 22 |
| `SimpleQuoteBlockShortFormDetailedMessage` | `messages.application` |  | 22 |
| `SimpleQuoteBlockShortFormMessage` | `messages.application` |  | 22 |
| `SimpleQuoteExecutionNotificationMessage` | `messages.application` |  | 46 |
| `SystemEventMessage` | `messages.application` |  | 11 |
| `UnderlyingPermissionNotificationMessage` | `messages.application` |  | 26 |
| `UnderlyingPurgeNotificationMessage` | `messages.application` |  | 42 |
| `UnderlyingPurgeReplyMessage` | `messages.application` |  | 29 |
| `UnderlyingPurgeRequestMessage` | `messages.application` |  | 34 |
| `ClientHeartbeatPacket` | `messages.session` | `'R'` | 0 |
| `LogoutRequestPacket` | `messages.session` | `'O'` | 0 |
| `ServerHeartbeatPacket` | `messages.session` | `'H'` | 0 |
| `EndOfSessionPacket` | `messages.session` | `'Z'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nasdaq-nomoptions-quoting-sqf-v9-0:build
```

Run the round trip alone:

```
gradle :nasdaq-nomoptions-quoting-sqf-v9-0:roundTrip
```

