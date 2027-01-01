# Australian Securities Exchange Trade Market Data Feed Itch v1.0

Generated Java Flyweights parser for Asx Trade Market Data Feed Itch v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Asx Securities](..).

## Usage

Gradle project `:flyweights-asx-asxsecurities-mdf-itch-v1-0` builds package `omi.flyweights.asx.asxsecurities.mdf.itch.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.dispatch.PacketDecoder;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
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

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BusinessDateMessage` | `messages.application` | `'B'` | 8 |
| `CombinationOrderBookLegDirectoryMessage` | `messages.application` | `'M'` | 17 |
| `CorporateActionEntryMessage` | `messages.application` | `'C'` | 31 |
| `EndOfSnapshotMessage` | `messages.application` | `'G'` | 20 |
| `EquilibriumPriceMessage` | `messages.application` | `'Z'` | 72 |
| `ExchangeDirectoryMessage` | `messages.application` | `'e'` | 40 |
| `IndexMessage` | `messages.application` | `'J'` | 37 |
| `InstrumentStatusMessage` | `messages.application` | `'t'` | 65 |
| `MarketAnnouncementMessage` | `messages.application` | `'N'` | 440+ |
| `MarketByPriceMessage` | `messages.application` | `'b'` | 10+ |
| `MarketDirectoryMessage` | `messages.application` | `'m'` | 42 |
| `OpenInterestMessage` | `messages.application` | `'h'` | 24 |
| `OrderBookDirectoryExtensionMessage` | `messages.application` | `'f'` | 92 |
| `OrderBookDirectoryMessage` | `messages.application` | `'R'` | 366 |
| `OrderBookStateMessage` | `messages.application` | `'O'` | 48 |
| `PriceLimitsMessage` | `messages.application` | `'k'` | 34 |
| `ReferencePriceMessage` | `messages.application` | `'Q'` | 29 |
| `SecondsMessage` | `messages.application` | `'T'` | 4 |
| `SystemEventMessage` | `messages.application` | `'S'` | 5 |
| `TickSizeTableEntryMessage` | `messages.application` | `'L'` | 32 |
| `TradeStatisticsMessage` | `messages.application` | `'I'` | 89 |
| `TradeTickerMessage` | `messages.application` | `'i'` | 91 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-asx-asxsecurities-mdf-itch-v1-0:build
```

