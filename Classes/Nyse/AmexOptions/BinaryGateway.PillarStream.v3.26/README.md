# New York Stock Exchange Binary Gateway PillarStream v3.26

Generated Java parser for Nyse Binary Gateway PillarStream v3.26.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nyse Amex Options](..).

## Usage

Gradle project `:nyse-amexoptions-binarygateway-pillarstream-v3-26` builds package `omi.nyse.amexoptions.binarygateway.pillarstream.v3_26`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.messages.application.ApplicationLayerRejectMessage;

ApplicationLayerRejectMessage message = new ApplicationLayerRejectMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPillarMessageStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.dispatch.ClientPillarMessageStream;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.Message;

ClientPillarMessageStream stream = new ClientPillarMessageStream();
for (ClientPillarMessageStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

Each side of the connection has its own stream: `ClientPillarMessageStream`, `ServerPillarMessageStream`. A record stating a length that is not valid fails the stream, which then reads nothing more.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ApplicationLayerRejectMessage` | `messages.application` |  | 41 |
| `BulkCancelRequestType223Message` | `messages.application` |  | 61 |
| `BulkCancelRequestType224Message` | `messages.application` |  | 62 |
| `BulkQuoteAcknowledgmentMessage` | `messages.application` |  | 41 |
| `BulkQuoteAcknowledgmentType294Message` | `messages.application` |  | 41 |
| `ClientSeqMsg` | `messages.session` |  | 36 |
| `Close` | `messages.session` |  | 12 |
| `CloseResponse` | `messages.session` |  | 13 |
| `ComplexSeriesRequestAcknowledgementMessage` | `messages.application` |  | 24 |
| `ExecutionReportMessage` | `messages.application` |  | 132 |
| `Heartbeat` | `messages.session` |  | 4 |
| `LoginMessage` | `messages.session` |  | 76 |
| `LoginResponse` | `messages.session` |  | 21 |
| `MinimumPriceVariantClassReferenceDataMessage` | `messages.application` |  | 46 |
| `MinimumPriceVariantLevelReferenceDataMessage` | `messages.application` |  | 8 |
| `MpidConfigurationMessage` | `messages.application` |  | 79 |
| `NewBulkQuoteType243Message` | `messages.application` |  | 39 |
| `NewBulkQuoteType259Message` | `messages.application` |  | 39 |
| `NewComplexSeriesRequestMessage` | `messages.application` |  | 12 |
| `NewOrderCrossMessage` | `messages.application` |  | 277 |
| `NewOrderMessage` | `messages.application` |  | 96 |
| `Open` | `messages.session` |  | 30 |
| `OpenResponse` | `messages.session` |  | 14 |
| `OptionsMarketMakerSymbolAppointmentReferenceDataMessage` | `messages.application` |  | 102 |
| `OrderAndCancelReplaceAcknowledgementMessage` | `messages.application` |  | 133 |
| `OrderCancelRequestMessage` | `messages.application` |  | 24 |
| `OrderModifyRequestMessage` | `messages.application` |  | 30 |
| `OrderPriorityUpdateAcknowledgmentMessage` | `messages.application` |  | 60 |
| `OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage` | `messages.application` |  | 108 |
| `RiskActionRequestMessage` | `messages.application` |  | 246 |
| `RiskControlAcknowledgementMessage` | `messages.application` |  | 310 |
| `RiskControlAlertMessage` | `messages.application` |  | 301 |
| `RiskLimitUpdateRequestMessage` | `messages.application` |  | 268 |
| `SeriesReferenceDataMessage` | `messages.application` |  | 63 |
| `ServerSeqMsg` | `messages.session` |  | 36 |
| `SessionConfigurationAcknowledgementMessage` | `messages.application` |  | 94 |
| `SessionConfigurationRequestMessage` | `messages.application` |  | 70 |
| `StreamAvail` | `messages.session` |  | 21 |
| `TradeBustCorrectMessage` | `messages.application` |  | 81 |
| `UnderlyingSymbolReferenceDataMessage` | `messages.application` |  | 54 |
| `SequencedFillerMessage` | `messages.application` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nyse-amexoptions-binarygateway-pillarstream-v3-26:build
```

Run the round trip alone:

```
gradle :nyse-amexoptions-binarygateway-pillarstream-v3-26:roundTrip
```

