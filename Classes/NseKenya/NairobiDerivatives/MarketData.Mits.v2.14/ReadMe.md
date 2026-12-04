# Nairobi Securities Exchange Nairobi Derivatives Market Data Mits v2.14

Generated Java parser for NseKenya Nairobi Derivatives Market Data Mits v2.14.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nairobi Securities Exchange Derivatives](..).

## Usage

Gradle project `:nsekenya-nairobiderivatives-marketdata-mits-v2-14` builds package `omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.BusinessMessageRejectMessage;

BusinessMessageRejectMessage message = new BusinessMessageRejectMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.dispatch.ClientPacketStream;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;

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
| `BusinessMessageRejectMessage` | `messages.application` | `'\u0084'` | 257 |
| `CompletedTradeMessage` | `messages.application` | `':'` | 156 |
| `ExchangeAnnouncementsMessage` | `messages.application` | `'}'` | 263 |
| `FutureContractSubscriptionMessage` | `messages.application` | `'c'` | 1922 |
| `IndicesMessage` | `messages.application` | `'<'` | 44 |
| `LogInMessage` | `messages.application` | `'\u0000'` | 624 |
| `NotificationOfFailureMessage` | `messages.application` | `'\u007F'` | 12 |
| `OptionContractSubscriptionMessage` | `messages.application` | `'C'` | 48 |
| `OptionStatisticsRequestMessage` | `messages.application` | `'\u0087'` | 48 |
| `ReRequestMessage` | `messages.application` | `'\u0003'` | 12 |
| `RequestDailyTrendMessage` | `messages.application` | `'='` | 48 |
| `RequestDataRetrievalMessage` | `messages.application` | `'$'` | 24 |
| `SessionKeyChallengeMessage` | `messages.application` | `'\u0010'` | 243 |
| `SubscribingToIndicesServiceMessage` | `messages.application` | `'b'` | 1 |
| `SuccessfulLogInResponseMessage` | `messages.application` | `'\u0001'` | 96 |
| `UnsubscribeContractMessage` | `messages.application` | `'*'` | 1922 |
| `LogOutMessage` | `messages.application` | `'\u0004'` | 0 |
| `HeartBeatsMessage` | `messages.application` | `'T'` | 0 |
| `HeartBeatMessage` | `messages.application` | `'\n'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nsekenya-nairobiderivatives-marketdata-mits-v2-14:build
```

Run the round trip alone:

```
gradle :nsekenya-nairobiderivatives-marketdata-mits-v2-14:roundTrip
```

