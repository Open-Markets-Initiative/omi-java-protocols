# Australian Securities Exchange New Trading Platform Itch v1.05

Generated Java Flyweights parser for Asx New Trading Platform Itch v1.05.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Asx Derivatives](..).

## Usage

Gradle project `:flyweights-asx-asxderivatives-ntp-itch-v1-05` builds package `omi.flyweights.asx.asxderivatives.ntp.itch.v1_05`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.dispatch.PacketDecoder;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;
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
| `AddOrderMessage` | `messages.application` | `'A'` | 39 |
| `AnomalousOrderThresholdPublishMessage` | `messages.application` | `'W'` | 58 |
| `AuctionOrderExecutedMessage` | `messages.application` | `'C'` | 52 |
| `CombinationOrderExecutedMessage` | `messages.application` | `'e'` | 65 |
| `CombinationTradeExecutedMessage` | `messages.application` | `'p'` | 79 |
| `EndOfBusinessTradeDateMessage` | `messages.application` | `'S'` | 7 |
| `EquilibriumPriceMessage` | `messages.application` | `'Z'` | 42 |
| `FutureSymbolDirectoryMessage` | `messages.application` | `'f'` | 179 |
| `ImpliedOrderAddedMessage` | `messages.application` | `'j'` | 39 |
| `ImpliedOrderDeletedMessage` | `messages.application` | `'k'` | 19 |
| `ImpliedOrderReplacedMessage` | `messages.application` | `'l'` | 39 |
| `MarketSettlementMessage` | `messages.application` | `'Y'` | 54 |
| `OpenHighLowLastTradeAdjustmentMessage` | `messages.application` | `'t'` | 54 |
| `OptionsSymbolDirectoryMessage` | `messages.application` | `'h'` | 219 |
| `OrderBookStateMessage` | `messages.application` | `'O'` | 11 |
| `OrderDeletedMessage` | `messages.application` | `'D'` | 19 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 55 |
| `OrderVolumeCancelledMessage` | `messages.application` | `'X'` | 23 |
| `RequestForQuoteMessage` | `messages.application` | `'q'` | 15 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `TextMessage` | `messages.application` | `'x'` | 112 |
| `TradeCancellationMessage` | `messages.application` | `'B'` | 18 |
| `TradeExecutedMessage` | `messages.application` | `'P'` | 45 |
| `VolumeAndOpenInterestMessage` | `messages.application` | `'V'` | 28 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bundles Symbol Directory: 'Bundle Leg' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Combination Symbol Directory Message: 'Combination Leg' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-asx-asxderivatives-ntp-itch-v1-05:build
```

