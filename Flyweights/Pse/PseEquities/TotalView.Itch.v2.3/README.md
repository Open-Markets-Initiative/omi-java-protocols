# Philippine Stock Exchange Pse Equities Itch Total View Itch v2.3

Generated Java Flyweights parser for Pse Pse Equities Itch Total View Itch v2.3.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Philippine Stock Exchange Equities](..).

## Usage

Gradle project `:flyweights-pse-pseequities-totalview-itch-v2-3` builds package `omi.flyweights.pse.pseequities.totalview.itch.v2_3`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.dispatch.PacketDecoder;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Message;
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
| `AddOrderMessage` | `messages.application` | `'A'` | 29 |
| `BrokenTradeMessage` | `messages.application` | `'B'` | 13 |
| `ForeignSharesAvailableMessage` | `messages.application` | `'f'` | 23 |
| `IndicativePriceQuantityMessage` | `messages.application` | `'I'` | 29 |
| `OrderDeleteMessage` | `messages.application` | `'D'` | 12 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 28 |
| `OrderExecutedWithBrokerIdMessage` | `messages.application` | `'e'` | 36 |
| `OrderExecutedWithPriceAndBrokerIdMessage` | `messages.application` | `'c'` | 41 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 33 |
| `OrderReplaceMessage` | `messages.application` | `'U'` | 32 |
| `OrderbookDirectoryMessage` | `messages.application` | `'R'` | 89 |
| `OrderbookRestrictionsMessage` | `messages.application` | `'k'` | 29 |
| `OrderbookTradingActionMessage` | `messages.application` | `'H'` | 10 |
| `PriceTickSizeMessage` | `messages.application` | `'L'` | 16 |
| `QuantityTickSizeMessage` | `messages.application` | `'M'` | 24 |
| `SystemEventMessage` | `messages.application` | `'S'` | 17 |
| `TimeStampSecondsMessage` | `messages.application` | `'T'` | 4 |
| `TradeMessage` | `messages.application` | `'P'` | 30 |
| `TradeWithBrokerIdMessage` | `messages.application` | `'p'` | 38 |
| `TradingScheduleMessage` | `messages.application` | `'s'` | 21 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-pse-pseequities-totalview-itch-v2-3:build
```

