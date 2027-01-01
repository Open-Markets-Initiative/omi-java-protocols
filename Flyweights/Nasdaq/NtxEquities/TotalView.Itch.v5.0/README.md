# National Association of Securities Dealers Automated Quotations (Nasdaq) TX TotalView Itch Itch v5.0

Generated Java Flyweights parser for Nasdaq TX TotalView Itch Itch v5.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Texas](..).

## Usage

Gradle project `:flyweights-nasdaq-ntxequities-totalview-itch-v5-0` builds package `omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.types.Message;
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
| `AddOrderMpidAttributionMessage` | `messages.application` | `'F'` | 39 |
| `AddOrderNoMpidAttributionMessage` | `messages.application` | `'A'` | 35 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 18 |
| `CrossTradeMessage` | `messages.application` | `'Q'` | 39 |
| `LuldAuctionCollarMessage` | `messages.application` | `'J'` | 34 |
| `MarketParticipantPositionMessage` | `messages.application` | `'L'` | 25 |
| `MwcbDeclineLevelMessage` | `messages.application` | `'V'` | 34 |
| `MwcbStatusMessage` | `messages.application` | `'W'` | 11 |
| `NetOrderImbalanceIndicatorMessage` | `messages.application` | `'I'` | 49 |
| `NonCrossTradeMessage` | `messages.application` | `'P'` | 43 |
| `OperationalHaltMessage` | `messages.application` | `'h'` | 20 |
| `OrderCancelMessage` | `messages.application` | `'X'` | 22 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 18 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 30 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 35 |
| `OrderReplaceMessage` | `messages.application` | `'U'` | 34 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'Y'` | 19 |
| `RetailInterestMessage` | `messages.application` | `'N'` | 19 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 38 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 24 |
| `SystemEventMessage` | `messages.application` | `'S'` | 11 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-ntxequities-totalview-itch-v5-0:build
```

