# National Association of Securities Dealers Automated Quotations (Nasdaq) TotalView Aggregated Itch v2.0.2026

Generated Java Flyweights parser for Nasdaq TotalView Aggregated Itch v2.0.2026.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nasdaq Stock Market](..).

## Usage

Gradle project `:flyweights-nasdaq-nsmequities-aggregated-itch-v2-0-2026` builds package `omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.dispatch.PacketDecoder;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.types.Message;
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
| `DirectListingWithCapitalRaisePriceDiscoveryMessage` | `messages.application` | `'O'` | 45 |
| `IpoQuotingPeriodUpdateMessage` | `messages.application` | `'K'` | 25 |
| `LuldAuctionCollarMessage` | `messages.application` | `'J'` | 32 |
| `MarketParticipantPositionMessage` | `messages.application` | `'P'` | 23 |
| `MwcbDeclineLevelMessage` | `messages.application` | `'V'` | 32 |
| `MwcbStatusMessage` | `messages.application` | `'W'` | 9 |
| `NetOrderImbalanceIndicatorMessage` | `messages.application` | `'I'` | 47 |
| `OperationalHaltMessage` | `messages.application` | `'h'` | 18 |
| `PriceLevelUpdateMessage` | `messages.application` | `'U'` | 33 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'Y'` | 17 |
| `RetailPriceImprovementIndicatorMessage` | `messages.application` | `'N'` | 17 |
| `StockDirectoryMessage` | `messages.application` | `'R'` | 36 |
| `StockTradingActionMessage` | `messages.application` | `'H'` | 21 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nasdaq-nsmequities-aggregated-itch-v2-0-2026:build
```

