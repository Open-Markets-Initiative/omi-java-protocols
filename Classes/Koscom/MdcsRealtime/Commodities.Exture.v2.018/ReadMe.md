# Koscom Co., Ltd. MDCS Realtime Commodities Exture v2.018

Generated Java parser for Koscom MDCS Realtime Commodities Exture v2.018.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:koscom-mdcsrealtime-commodities-exture-v2-018` builds package `omi.koscom.mdcsrealtime.commodities.exture.v2_018`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.BondIndexKrxMessage;

BondIndexKrxMessage message = new BondIndexKrxMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.dispatch.PacketDecoder;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.types.Message;

PacketDecoder.Decoded decoded = PacketDecoder.decode(payload, 0, payload.length);
for (Message message : decoded.messages()) {
    System.out.println(message);
}
```

`decoded.complete()` says whether every counted message lay inside the packet, and `decoded.undecoded()` counts the messages of a type this package does not decode.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BondIndexKrxMessage` | `messages.application` |  | 518 |
| `BondKtbIndexMessage` | `messages.application` |  | 114 |
| `BondKtbIndexTermStructureMessage` | `messages.application` |  | 61 |
| `BondPrimeIndexMessage` | `messages.application` |  | 177 |
| `EmissionsAuctionResultsMessage` | `messages.application` |  | 90 |
| `EmissionsBatchDataMessage` | `messages.application` |  | 409 |
| `EmissionsDeterminationOfBasePriceMessage` | `messages.application` |  | 84 |
| `EmissionsIssueClosingMessage` | `messages.application` |  | 107 |
| `EmissionsMarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `EmissionsMarketOperationTsMessage` | `messages.application` |  | 63 |
| `EmissionsMarketOperationTsPlusQuoteMessage` | `messages.application` |  | 340 |
| `EmissionsNegotiatedTradeMessage` | `messages.application` |  | 76 |
| `EmissionsOrderFilledMessage` | `messages.application` |  | 143 |
| `EmissionsOrderFilledPlusQuoteMessage` | `messages.application` |  | 397 |
| `EmissionsQuoteMessage` | `messages.application` |  | 320 |
| `EmissionsSnapshotMessage` | `messages.application` |  | 413 |
| `ExternalGoldSpotClosingPriceMessage` | `messages.application` |  | 120 |
| `GlobalIndexMessage` | `messages.application` |  | 59 |
| `KrxEstimatedIndexMessage` | `messages.application` |  | 72 |
| `KrxIndexMessage` | `messages.application` |  | 72 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `SpotGoldBatchDataMessage` | `messages.application` |  | 408 |
| `SpotGoldIssueClosingMessage` | `messages.application` |  | 107 |
| `SpotGoldMarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `SpotGoldMarketOperationTsMessage` | `messages.application` |  | 63 |
| `SpotGoldMarketOperationTsPlusQuoteMessage` | `messages.application` |  | 810 |
| `SpotGoldNegotiatedTradeMessage` | `messages.application` |  | 93 |
| `SpotGoldOrderFilledMessage` | `messages.application` |  | 158 |
| `SpotGoldOrderFilledPlusQuoteMessage` | `messages.application` |  | 882 |
| `SpotGoldQuoteMessage` | `messages.application` |  | 790 |
| `SpotGoldRandomEndMessage` | `messages.application` |  | 30 |
| `SpotGoldSnapshotMessage` | `messages.application` |  | 849 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :koscom-mdcsrealtime-commodities-exture-v2-018:build
```

Run the round trip alone:

```
gradle :koscom-mdcsrealtime-commodities-exture-v2-018:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :koscom-mdcsrealtime-commodities-exture-v2-018:captureTest -Pcapture=/path/to/capture.pcap
```

