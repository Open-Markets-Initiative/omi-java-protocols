# Databento Normalized Dbn v3

Generated Java parser for Databento Normalized Dbn v3.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Databento Market Data](..).

## Usage

Gradle project `:databento-marketdata-normalized-dbn-v3` builds package `omi.databento.marketdata.normalized.dbn.v3`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.databento.marketdata.normalized.dbn.v3.messages.application.BboMsg;

BboMsg message = new BboMsg();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read a file. `FileDecoder` reads its `Metadata`, then each `RecordFrame` until the bytes end, handing each what the records before it stored:

```java
import omi.databento.marketdata.normalized.dbn.v3.dispatch.FileDecoder;
import omi.databento.marketdata.normalized.dbn.v3.frames.RecordFrame;

FileDecoder decoder = new FileDecoder();
if (decoder.start(data, 0, data.length)) {
    System.out.println(decoder.metadata());
    for (RecordFrame frame = decoder.next(); frame != null; frame = decoder.next()) {
        System.out.println(frame);
    }
}
```

`decoder.complete()` says whether every byte was read into a record. A frame that does not decode stops the file, as `decoder.failed()` tells, since its length is what says where the next begins.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BboMsg` | `messages.application` | `'\u00C3'` | 64 |
| `CbboMsg` | `messages.application` | `'\u00C0'` | 64 |
| `Cmbp1Msg` | `messages.application` | `'\u00B1'` | 64 |
| `ErrorMsg` | `messages.application` | `'\u0015'` | 304 |
| `ImbalanceMsg` | `messages.application` | `'\u0014'` | 96 |
| `InstrumentDefMsg` | `messages.application` | `'\u0013'` | 504 |
| `MboMsg` | `messages.application` | `'\u00A0'` | 40 |
| `Mbp1Msg` | `messages.application` | `'\u0001'` | 64 |
| `Mbp10Msg` | `messages.application` | `'\n'` | 352 |
| `OhlcvMsg` | `messages.application` | `'\u0011'` | 40 |
| `StatMsg` | `messages.application` | `'\u0018'` | 64 |
| `StatusMsg` | `messages.application` | `'\u0012'` | 24 |
| `SymbolMappingMsg` | `messages.application` | `'\u0016'` | 160 |
| `SystemMsg` | `messages.application` | `'\u0017'` | 304 |
| `TradeMsg` | `messages.application` | `'\u0000'` | 32 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :databento-marketdata-normalized-dbn-v3:build
```

Run the round trip alone:

```
gradle :databento-marketdata-normalized-dbn-v3:roundTrip
```

