# Chicago Board Options Exchange Multicast One Equities CboeOne v1.4.13

Generated Java Flyweights parser for Cboe Multicast One Equities CboeOne v1.4.13.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Cboe Titanium Consolidated](..).

## Usage

Gradle project `:flyweights-cboe-titaniumconsolidated-multicastoneequities-cboeone-v1-4-13` builds package `omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.dispatch.PacketDecoder;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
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
| `BestQuoteUpdateMessage` | `messages.application` |  | 33 |
| `CboeMarketStatusMessage` | `messages.application` |  | 11 |
| `ClearQuoteMessage` | `messages.application` |  | 17 |
| `ExpandedBestQuoteUpdateMessage` | `messages.application` |  | 39 |
| `ExpandedClearQuoteMessage` | `messages.application` |  | 23 |
| `ExpandedFractionalEndOfDaySummaryMessage` | `messages.application` |  | 63 |
| `ExpandedFractionalSymbolSummaryMessage` | `messages.application` |  | 71 |
| `ExpandedFractionalTradeBreakMessage` | `messages.application` |  | 48 |
| `ExpandedFractionalTradeMessage` | `messages.application` |  | 64 |
| `ExpandedOpeningClosingPriceMessage` | `messages.application` |  | 32 |
| `ExpandedTradingStatusMessage` | `messages.application` |  | 25 |
| `FractionalEndOfDaySummaryMessage` | `messages.application` |  | 57 |
| `FractionalSymbolSummaryMessage` | `messages.application` |  | 65 |
| `FractionalTradeBreakMessage` | `messages.application` |  | 42 |
| `FractionalTradeMessage` | `messages.application` |  | 58 |
| `OpeningClosingPriceMessage` | `messages.application` |  | 26 |
| `RpiMessage` | `messages.application` |  | 18 |
| `TradingStatusMessage` | `messages.application` |  | 19 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Adap Message: its layout is not one the Classes target can lay out either
- Expanded Adap Message: its layout is not one the Classes target can lay out either

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-cboe-titaniumconsolidated-multicastoneequities-cboeone-v1-4-13:build
```

