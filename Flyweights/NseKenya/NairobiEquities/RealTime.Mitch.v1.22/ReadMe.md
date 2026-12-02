# Nairobi Securities Exchange Nairobi Equities Real Time Mitch v1.22

Generated Java Flyweights parser for NseKenya Nairobi Equities Real Time Mitch v1.22.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nairobi Securities Exchange Equities](..).

## Usage

Gradle project `:flyweights-nsekenya-nairobiequities-realtime-mitch-v1-22` builds package `omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.dispatch.PacketDecoder;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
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
| `AddOrderMessage` | `messages.application` |  | 41 |
| `AuctionInfoMessage` | `messages.application` |  | 30 |
| `AuctionTradeMessage` | `messages.application` |  | 57 |
| `ConsolidatedStatisticsMessage` | `messages.application` |  | 57 |
| `DeletePricePointMessage` | `messages.application` |  | 20 |
| `ExtendedStatisticsMessage` | `messages.application` |  | 93 |
| `IndexMessage` | `messages.application` |  | 25 |
| `NewsMessage` | `messages.application` |  | 1063 |
| `OrderBookClearMessage` | `messages.application` |  | 18 |
| `OrderDeletedMessage` | `messages.application` |  | 12 |
| `OrderExecutedMessage` | `messages.application` |  | 60 |
| `OrderExecutedWithPriceSizeMessage` | `messages.application` |  | 69 |
| `OrderModifiedMessage` | `messages.application` |  | 27 |
| `StatisticsMessage` | `messages.application` |  | 23 |
| `SymbolStatusMessage` | `messages.application` |  | 32 |
| `SystemEventMessage` | `messages.application` |  | 5 |
| `TimeMessage` | `messages.application` |  | 4 |
| `TopOfBookMessage` | `messages.application` |  | 33 |
| `TradeBreakMessage` | `messages.application` |  | 13 |
| `TradeCorrectionMessage` | `messages.application` |  | 45 |
| `TradeMessage` | `messages.application` |  | 69 |
| `UpdatePricePointMessage` | `messages.application` |  | 34 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Aon Info Message: 'Date' is a TextClock field, which Flyweights does not read yet
- Off Book Trade Message: 'Trade Date' is a TextClock field, which Flyweights does not read yet
- Recovery Trade Message: 'Trade Date' is a TextClock field, which Flyweights does not read yet
- Symbol Directory Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nsekenya-nairobiequities-realtime-mitch-v1-22:build
```

