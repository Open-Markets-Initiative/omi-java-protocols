# Koscom Co., Ltd. MDCS Realtime Bond A Exture v2.020

Generated Java parser for Koscom MDCS Realtime Bond A Exture v2.020.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:koscom-mdcsrealtime-bonda-exture-v2-020` builds package `omi.koscom.mdcsrealtime.bonda.exture.v2_020`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BabyBondsOrderFilledPlusQuoteMessage;

BabyBondsOrderFilledPlusQuoteMessage message = new BabyBondsOrderFilledPlusQuoteMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.dispatch.PacketDecoder;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.Message;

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
| `BabyBondsOrderFilledPlusQuoteMessage` | `messages.application` |  | 1058 |
| `BabyBondsQuoteMessage` | `messages.application` |  | 877 |
| `BabyBondsReportingMarketYieldMessage` | `messages.application` |  | 68 |
| `BondIndexKrxMessage` | `messages.application` |  | 518 |
| `BondKtbIndexMessage` | `messages.application` |  | 114 |
| `BondKtbIndexTermStructureMessage` | `messages.application` |  | 61 |
| `BondPrimeIndexMessage` | `messages.application` |  | 177 |
| `BondsBatchDataMessage` | `messages.application` |  | 303 |
| `BondsCreditRatingInformationMessage` | `messages.application` |  | 65 |
| `BondsIsinInformationTextMessage` | `messages.application` |  | 649 |
| `BondsIsinIssueInformationMessage` | `messages.application` |  | 898 |
| `BondsNegotiatedTradeDataMessage` | `messages.application` |  | 36 |
| `BondsOrderFilledMessage` | `messages.application` |  | 218 |
| `BondsTotalRemainingVolumeOnQuotesMessage` | `messages.application` |  | 101 |
| `CorporateBondsReferenceMessage` | `messages.application` |  | 240 |
| `GeneralBondsKtbOrderFilledPlusQuoteMessage` | `messages.application` |  | 638 |
| `GlobalIndexMessage` | `messages.application` |  | 59 |
| `InvestorActivitiesPerBondTypesMessage` | `messages.application` |  | 85 |
| `IssueClosingMessage` | `messages.application` |  | 52 |
| `IssueEventMessage` | `messages.application` |  | 43 |
| `KrxEstimatedIndexMessage` | `messages.application` |  | 72 |
| `KrxIndexMessage` | `messages.application` |  | 72 |
| `KtbAverageYieldMessage` | `messages.application` |  | 32 |
| `KtbConfirmedInfoForWitMessage` | `messages.application` |  | 67 |
| `KtbShortTermYieldMessage` | `messages.application` |  | 32 |
| `MarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `MarketOperationTsMessage` | `messages.application` |  | 63 |
| `MemberFirmSanctionsMessage` | `messages.application` |  | 41 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `RegularBondsDisclosureBasicExchangeRateMessage` | `messages.application` |  | 27 |
| `RegularBondsInstallmentRepaymentDateMessage` | `messages.application` |  | 29 |
| `RegularBondsKtbQuoteMessage` | `messages.application` |  | 457 |
| `RepoBatchDataMessage` | `messages.application` |  | 95 |
| `RepoClassificationDataMessage` | `messages.application` |  | 39 |
| `RepoNegotiatedTradeDataMessage` | `messages.application` |  | 50 |
| `RepoOrderFilledPlusQuoteMessage` | `messages.application` |  | 1581 |
| `RepoQuoteMessage` | `messages.application` |  | 1382 |
| `RepoTradeAvailabilityPerTermMessage` | `messages.application` |  | 54 |
| `RetailBondsTypeCodeMessage` | `messages.application` |  | 52 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :koscom-mdcsrealtime-bonda-exture-v2-020:build
```

Run the round trip alone:

```
gradle :koscom-mdcsrealtime-bonda-exture-v2-020:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :koscom-mdcsrealtime-bonda-exture-v2-020:captureTest -Pcapture=/path/to/capture.pcap
```

