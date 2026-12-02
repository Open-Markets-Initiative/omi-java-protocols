# Australian Securities Exchange 24 Itch Itch v1.13

Generated Java Flyweights parser for Asx 24 Itch Itch v1.13.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Asx Derivatives](..).

## Usage

Gradle project `:flyweights-asx-asxderivatives-t24-itch-v1-13` builds package `omi.flyweights.asx.asxderivatives.t24.itch.v1_13`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.dispatch.PacketDecoder;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;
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
| `AdHocTextMessage` | `messages.application` | `'x'` | 112 |
| `AnomalousOrderThresholdPublishMessage` | `messages.application` | `'W'` | 34 |
| `CustomMarketExecutedMessage` | `messages.application` | `'u'` | 37 |
| `CustomMarketOrderDeletedMessage` | `messages.application` | `'r'` | 14 |
| `CustomMarketOrderReplacedMessage` | `messages.application` | `'n'` | 22 |
| `CustomMarketTradeMessage` | `messages.application` | `'p'` | 54 |
| `EquilibriumPriceAuctionInfoMessage` | `messages.application` | `'Z'` | 30 |
| `FutureSymbolDirectoryMessage` | `messages.application` | `'f'` | 53 |
| `ImpliedOrderAddedMessage` | `messages.application` | `'j'` | 31 |
| `ImpliedOrderDeletedMessage` | `messages.application` | `'k'` | 19 |
| `ImpliedOrderReplacedMessage` | `messages.application` | `'l'` | 31 |
| `MarketSettlementMessage` | `messages.application` | `'Y'` | 19 |
| `OpenHighLowLastTradeAdjustmentMessage` | `messages.application` | `'t'` | 39 |
| `OptionSymbolDirectoryMessage` | `messages.application` | `'h'` | 74 |
| `OrderAddedMessage` | `messages.application` | `'A'` | 31 |
| `OrderBookStateMessage` | `messages.application` | `'O'` | 11 |
| `OrderDeletedMessage` | `messages.application` | `'D'` | 19 |
| `OrderExecutedMessage` | `messages.application` | `'E'` | 36 |
| `OrderExecutedWithPriceMessage` | `messages.application` | `'C'` | 47 |
| `OrderReplacedMessage` | `messages.application` | `'U'` | 31 |
| `OrderVolumeCancelledMessage` | `messages.application` | `'X'` | 23 |
| `RequestForQuoteMessage` | `messages.application` | `'q'` | 18 |
| `SpreadExecutedMessage` | `messages.application` | `'e'` | 46 |
| `SpreadSymbolDirectoryMessage` | `messages.application` | `'g'` | 34 |
| `SystemEventMessage` | `messages.application` | `'S'` | 7 |
| `TimeMessage` | `messages.application` | `'T'` | 4 |
| `TradeCancellationMessage` | `messages.application` | `'B'` | 10 |
| `TradeSpreadExecutionChainMessage` | `messages.application` | `'P'` | 62 |
| `VolumeAndOpenInterestMessage` | `messages.application` | `'V'` | 20 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Custom Market Order Added Message: 'Contract Legs' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-asx-asxderivatives-t24-itch-v1-13:build
```

