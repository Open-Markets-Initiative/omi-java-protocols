# Flyweights

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

## Usage

Each protocol is one package, such as `omi.flyweights.iex.iexequities.deep.iextp.v1_06`, holding these sub-packages:

- `messages` — one flyweight per message, its getters reading each field where it lies
- `enums` — one enum per field with named values, looked up from the wire value without allocating
- `types` — the `Message` interface, the `Flyweight` base, and the codec and text view they share
- `dispatch` — selects the flyweight for a message type, and walks a packet

A protocol framed as a packet of counted messages also has a `PacketDecoder`, which walks a packet's messages as flyweights, each valid until the decoder reaches the next message of its type:

```java
import omi.flyweights.iex.iexequities.deep.iextp.v1_06.dispatch.PacketDecoder;
import omi.flyweights.iex.iexequities.deep.iextp.v1_06.types.Message;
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

## Projects

Each organization directory lists its protocols. Each protocol directory is a Gradle subproject of the repository's one build, with a ReadMe giving its package, its messages, and how to build it, and these source sets:

| Source Set | Description |
| --- | --- |
| `src/main/java` | Parser library: a flyweight per message reading each field where it lies, the enums, and the decoders selecting a flyweight by message type and walking a packet. It depends on Agrona, which Gradle fetches from Maven Central. |

## Organizations

> [Iex][Iex.Directory] · [Nasdaq][Nasdaq.Directory]

## Exchanges

> [IexEquities][IexEquities.Exchange] · [IseOptions][IseOptions.Exchange]

[Iex.Directory]: Iex "Investors Exchange"
[Nasdaq.Directory]: Nasdaq "National Association of Securities Dealers Automated Quotations (Nasdaq)"

[IexEquities.Exchange]: Iex/IexEquities "IEX Equities"
[IseOptions.Exchange]: Nasdaq/IseOptions "Nasdaq ISE"
