# Koscom Co., Ltd. MDCS Realtime Securities A Exture v2.020

Generated Java parser for Koscom MDCS Realtime Securities A Exture v2.020.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MDCS Realtime Market Data](..).

## Usage

Gradle project `:koscom-mdcsrealtime-securitiesa-exture-v2-020` builds package `omi.koscom.mdcsrealtime.securitiesa.exture.v2_020`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.AnnouncementAllMarketMessage;

AnnouncementAllMarketMessage message = new AnnouncementAllMarketMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Decode one packet. The payload is the UDP datagram body, without the Ethernet, IP, and UDP headers:

```java
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.dispatch.PacketDecoder;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Message;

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
| `AnnouncementAllMarketMessage` | `messages.application` |  | 1361 |
| `AnnouncementKonexMessage` | `messages.application` |  | 1361 |
| `AnnouncementKosdaqMessage` | `messages.application` |  | 1361 |
| `AnnouncementKospiMessage` | `messages.application` |  | 1361 |
| `BondIndexKrxMessage` | `messages.application` |  | 518 |
| `BondKtbIndexMessage` | `messages.application` |  | 114 |
| `BondKtbIndexTermStructureMessage` | `messages.application` |  | 61 |
| `BondPrimeIndexMessage` | `messages.application` |  | 177 |
| `BondsBatchDataMessage` | `messages.application` |  | 303 |
| `CorporateBondsReferenceMessage` | `messages.application` |  | 240 |
| `GlobalIndexMessage` | `messages.application` |  | 59 |
| `IssueEventMessage` | `messages.application` |  | 43 |
| `KrxEstimatedIndexMessage` | `messages.application` |  | 72 |
| `KrxIndexMessage` | `messages.application` |  | 72 |
| `PollingDataMessage` | `messages.application` |  | 5 |
| `PreMarketAnnouncementAllMarketMessage` | `messages.application` |  | 1361 |
| `PreMarketAnnouncementKonexMessage` | `messages.application` |  | 1361 |
| `PreMarketAnnouncementKosdaqMessage` | `messages.application` |  | 1361 |
| `PreMarketAnnouncementKospiMessage` | `messages.application` |  | 1361 |
| `RegularBondsInstallmentRepaymentDateMessage` | `messages.application` |  | 29 |
| `RepoBatchDataMessage` | `messages.application` |  | 95 |
| `RepoClassificationDataMessage` | `messages.application` |  | 39 |
| `RepoTradeAvailabilityPerTermMessage` | `messages.application` |  | 54 |
| `RetailBondsTypeCodeMessage` | `messages.application` |  | 52 |
| `SecuritiesABloxTradeQuotesMessage` | `messages.application` |  | 42 |
| `SecuritiesBuyInVolumeMessage` | `messages.application` |  | 47 |
| `SecuritiesClosingDateMessage` | `messages.application` |  | 25 |
| `SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage` | `messages.application` |  | 77 |
| `SecuritiesCurrentMovementMessage` | `messages.application` |  | 53 |
| `SecuritiesDeterminationOfBasePriceMessage` | `messages.application` |  | 62 |
| `SecuritiesDividendYieldPerIndustryMessage` | `messages.application` |  | 31 |
| `SecuritiesElwBatchDataMessage` | `messages.application` |  | 925 |
| `SecuritiesEquitiesBatchDataMessage` | `messages.application` |  | 627 |
| `SecuritiesEquitiesChangesOfBatchDataMessage` | `messages.application` |  | 124 |
| `SecuritiesEquityIndexIndicatorMessage` | `messages.application` |  | 180 |
| `SecuritiesEtnBatchDataMessage` | `messages.application` |  | 255 |
| `SecuritiesEtnEarlyRedemptionMessage` | `messages.application` |  | 83 |
| `SecuritiesEtpConstituentsMessage` | `messages.application` |  | 204 |
| `SecuritiesGroupOrderAcceptanceHaltMessage` | `messages.application` |  | 28 |
| `SecuritiesInvestorActivitiesPerCommoditiesMessage` | `messages.application` |  | 79 |
| `SecuritiesInvestorActivitiesPerIndustryMessage` | `messages.application` |  | 100 |
| `SecuritiesInvestorActivitiesPerIssueEodMessage` | `messages.application` |  | 91 |
| `SecuritiesIssueClosingMessage` | `messages.application` |  | 107 |
| `SecuritiesKnockOutElwMessage` | `messages.application` |  | 534 |
| `SecuritiesKnockOutUnderlyingMessage` | `messages.application` |  | 90 |
| `SecuritiesMarketOperationScheduleMessage` | `messages.application` |  | 78 |
| `SecuritiesMarketOperationTsMessage` | `messages.application` |  | 63 |
| `SecuritiesMemberFirmSanctionsMessage` | `messages.application` |  | 41 |
| `SecuritiesMemberInformationMessage` | `messages.application` |  | 202 |
| `SecuritiesMmLpInformationMessage` | `messages.application` |  | 195 |
| `SecuritiesNegotiatedTradeMessage` | `messages.application` |  | 55 |
| `SecuritiesOrderFilledMessage` | `messages.application` |  | 181 |
| `SecuritiesProgramTradingActivityPerInvestorMessage` | `messages.application` |  | 159 |
| `SecuritiesProgramTradingInformationOfTotalAggregatedMessage` | `messages.application` |  | 377 |
| `SecuritiesProgramTradingInformationPerIssueAggregatedMessage` | `messages.application` |  | 395 |
| `SecuritiesQuantityAllocationMessage` | `messages.application` |  | 40 |
| `SecuritiesQuoteMmLpExcludedMessage` | `messages.application` |  | 585 |
| `SecuritiesQuoteMmLpIncludedMessage` | `messages.application` |  | 825 |
| `SecuritiesRandomEndMessage` | `messages.application` |  | 30 |
| `SecuritiesShortSellingMessage` | `messages.application` |  | 115 |
| `SecuritiesSnapshotMmLpExcludedMessage` | `messages.application` |  | 680 |
| `SecuritiesSnapshotMmLpIncludedMessage` | `messages.application` |  | 930 |
| `SecuritiesTopFiveTradersActivitiesMessage` | `messages.application` |  | 409 |
| `SecuritiesTreasuryStocksBatchMessage` | `messages.application` |  | 130 |
| `SecuritiesTreasuryStocksTradedMessage` | `messages.application` |  | 52 |
| `SecuritiesTriggeringViMessage` | `messages.application` |  | 111 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

No public capture of this protocol is configured, so the build workflow does not run its capture test. Please post captures to [omi-data-packets](https://github.com/Open-Markets-Initiative/omi-data-packets) if you can.

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :koscom-mdcsrealtime-securitiesa-exture-v2-020:build
```

Run the round trip alone:

```
gradle :koscom-mdcsrealtime-securitiesa-exture-v2-020:roundTrip
```

Run the capture test on a capture or a directory of captures, its path relative to the directory gradle runs in:

```
gradle :koscom-mdcsrealtime-securitiesa-exture-v2-020:captureTest -Pcapture=/path/to/capture.pcap
```

