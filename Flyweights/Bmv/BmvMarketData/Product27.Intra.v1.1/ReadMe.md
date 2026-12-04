# Bolsa Mexicana de Valores Bmv Market Data Product 27 Intra v1.1

Generated Java Flyweights parser for Bmv Bmv Market Data Product 27 Intra v1.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Bolsa Mexicana de Valores Market Data](..).

## Usage

Gradle project `:flyweights-bmv-bmvmarketdata-product27-intra-v1-1` builds package `omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

Walk one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers. The decoder rewraps one flyweight per message type, so a message is valid until the decoder reaches the next of its type:

```java
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.dispatch.PacketDecoder;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.Message;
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
| `CancellationsOfOrdersMessage` | `messages.application` |  | 21 |
| `CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage` | `messages.application` |  | 66 |
| `CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage` | `messages.application` |  | 73 |
| `CatalogSentForInstrumentsBelongingToCapitalTracsMessage` | `messages.application` |  | 82 |
| `CatalogSentForInstrumentsBelongingToMutualFundsMessage` | `messages.application` |  | 78 |
| `CatalogueOfDebtAndMetalsInstrumentsMessage` | `messages.application` |  | 103 |
| `ChangesInStatusMessage` | `messages.application` |  | 7 |
| `ConsolidatedExecutionOfOrdersMessage` | `messages.application` |  | 52 |
| `ConsolidatedInavMessage` | `messages.application` |  | 13 |
| `ConsolidatedTradeCancellationMessage` | `messages.application` |  | 13 |
| `EquitiesMarketTradesMessage` | `messages.application` |  | 61 |
| `ExistenceOfBidsAtMidPriceMessage` | `messages.application` |  | 6 |
| `MutualFundsTradesMessage` | `messages.application` |  | 53 |
| `OpeningOfContinuousAuctionsMessage` | `messages.application` |  | 21 |
| `PricevolumeIndicatorMessage` | `messages.application` |  | 38 |
| `ProbablePriceOfAllocationMessage` | `messages.application` |  | 21 |
| `ReferencePriceMessage` | `messages.application` |  | 14 |
| `RegistrationOfOrderMessage` | `messages.application` |  | 43 |
| `RelationBetweenBmvbivaInstrumentsMessage` | `messages.application` |  | 9 |
| `SystemEventsMessage` | `messages.application` |  | 31 |
| `WeightedAveragePriceMessage` | `messages.application` |  | 21 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-bmv-bmvmarketdata-product27-intra-v1-1:build
```

