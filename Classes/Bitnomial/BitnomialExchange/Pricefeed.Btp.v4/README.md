# Bitnomial Pricefeed Btp v4

Generated Java parser for Bitnomial Pricefeed Btp v4.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Bitnomial Exchange](..).

## Usage

Gradle project `:bitnomial-bitnomialexchange-pricefeed-btp-v4` builds package `omi.bitnomial.bitnomialexchange.pricefeed.btp.v4`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.BlockTrade;

BlockTrade message = new BlockTrade();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `BtpMessageStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.dispatch.BtpMessageStream;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;

BtpMessageStream stream = new BtpMessageStream();
for (BtpMessageStream.Record record : stream.append(bytes, 0, bytes.length)) {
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
| `BlockTrade` | `messages.application` | `'X'` | 28 |
| `Book` | `messages.application` | `'B'` | 24 |
| `DisconnectMessage` | `messages.application` |  | 9 |
| `Level` | `messages.application` | `'L'` | 29 |
| `ListProductsRequest` | `messages.application` | `'Q'` | 8 |
| `LoginLogoutReject` | `messages.application` | `'R'` | 1 |
| `LoginRequest` | `messages.application` | `'L'` | 41 |
| `LogoutRequest` | `messages.application` | `'K'` | 1 |
| `MarketStateMessage` | `messages.application` |  | 17 |
| `ProductListing` | `messages.application` | `'P'` | 16 |
| `ProductListingEnd` | `messages.application` | `'E'` | 12 |
| `Subscribe` | `messages.application` | `'S'` | 4 |
| `Trade` | `messages.application` | `'T'` | 29 |
| `Unsubscribe` | `messages.application` | `'U'` | 4 |
| `HeartbeatMessage` | `messages.application` |  | 0 |
| `SubscribeAll` | `messages.application` | `'A'` | 0 |
| `LoginLogoutAck` | `messages.application` | `'A'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :bitnomial-bitnomialexchange-pricefeed-btp-v4:build
```

Run the round trip alone:

```
gradle :bitnomial-bitnomialexchange-pricefeed-btp-v4:roundTrip
```

