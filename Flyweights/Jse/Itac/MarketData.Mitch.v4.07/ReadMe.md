# JSE Limited Market Data Mitch v4.07

Generated Java Flyweights parser for Jse Market Data Mitch v4.07.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Integrated Trading and Clearing](..).

## Usage

Gradle project `:flyweights-jse-itac-marketdata-mitch-v4-07` builds package `omi.flyweights.jse.itac.marketdata.mitch.v4_07`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.dispatch.PacketDecoder;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import org.agrona.concurrent.UnsafeBuffer;

PacketDecoder decoder = new PacketDecoder();
UnsafeBuffer buffer = new UnsafeBuffer(payload); // or rewrap one with buffer.wrap(payload)
if (decoder.start(buffer, 0, payload.length)) {
    for (Message message = decoder.next(); message != null; message = decoder.next()) {
        System.out.println(message);
    }
}
```

Messages are read through an Agrona `DirectBuffer` (`org.agrona:agrona:2.7.2`), as SBE's decoders are, so one decoder reads a byte array, a `ByteBuffer` on or off the heap, a mapped file or an Aeron fragment where it lies. Agrona reads memory through a JDK internal, so a program using it must run with `--add-opens java.base/jdk.internal.misc=ALL-UNNAMED`, or creating the first buffer throws `IllegalAccessError`. Aeron needs the same flag. A flyweight checks its bounds once, when it is wrapped, so Agrona's check of every read repeats it: `-Dagrona.disable.bounds.checks=true` turns that off, for every Agrona buffer in the JVM, and on IEX TOPS cut the time to decode a message by about a sixth.

`decoder.undecoded()` counts the messages stepped over because this package decodes no message of their type, and `decoder.complete()` says whether the packet was walked to its end.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddAttributedOrderMessage` | `messages.application` |  | 41 |
| `AddOrderMessage` | `messages.application` |  | 42 |
| `AuctionInfoMessage` | `messages.application` |  | 28 |
| `AuctionTradeMessage` | `messages.application` |  | 67 |
| `ExtendedStatisticsMessage` | `messages.application` |  | 137 |
| `IndicativeQuoteInfoMessage` | `messages.application` |  | 34 |
| `LoginRequestMessage` | `messages.application` |  | 16 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `NewsMessage` | `messages.application` |  | 1063 |
| `OrderBookClearMessage` | `messages.application` |  | 10 |
| `OrderDeletedMessage` | `messages.application` |  | 12 |
| `OrderExecutedMessage` | `messages.application` |  | 52 |
| `OrderExecutedWithPriceSizeMessage` | `messages.application` |  | 65 |
| `OrderModifiedMessage` | `messages.application` |  | 25 |
| `ReplayRequestMessage` | `messages.application` |  | 7 |
| `ReplayResponseMessage` | `messages.application` |  | 8 |
| `SnapshotCompleteMessage` | `messages.application` |  | 18 |
| `SnapshotRequestMessage` | `messages.application` |  | 30 |
| `SnapshotResponseMessage` | `messages.application` |  | 14 |
| `StatisticsMessage` | `messages.application` |  | 21 |
| `SymbolStatusMessage` | `messages.application` |  | 30 |
| `SystemEventMessage` | `messages.application` |  | 5 |
| `TimeMessage` | `messages.application` |  | 4 |
| `TopOfBookMessage` | `messages.application` |  | 35 |
| `TradeMessage` | `messages.application` |  | 72 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Off Book Trade Message: 'Trade Date' is a TextClock field, which Flyweights does not read yet
- Recovery Trade Message: 'Trade Date' is a TextClock field, which Flyweights does not read yet
- Symbol Directory Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jse-itac-marketdata-mitch-v4-07:build
```

