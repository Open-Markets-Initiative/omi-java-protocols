# National Stock Exchange of India Ltd Order Entry Nnf v9.51

Generated Java parser for NseIndia Order Entry Nnf v9.51.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [NSE Futures & Options](..).

## Usage

Gradle project `:nseindia-nsefo-orderentry-nnf-v9-51` builds package `omi.nseindia.nsefo.orderentry.nnf.v9_51`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nseindia.nsefo.orderentry.nnf.v9_51.messages.application.BoxSignOffMessage;

BoxSignOffMessage message = new BoxSignOffMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nseindia.nsefo.orderentry.nnf.v9_51.dispatch.ClientPacketStream;
import omi.nseindia.nsefo.orderentry.nnf.v9_51.types.Message;

ClientPacketStream stream = new ClientPacketStream();
for (ClientPacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

Each side of the connection has its own stream: `ClientPacketStream`, `ServerPacketStream`. A record stating a length that is not valid fails the stream, which then reads nothing more.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BoxSignOffMessage` | `messages.application` |  | 2 |
| `BoxSignOnRequestInMessage` | `messages.application` |  | 20 |
| `BoxSignOnRequestOutMessage` | `messages.application` |  | 12 |
| `BranchOrderValueLimitUpdateMessage` | `messages.application` |  | 96 |
| `BranchOrderValueLimitUpdateResponseMessage` | `messages.application` |  | 96 |
| `BroadcastJournalVctMessage` | `messages.application` |  | 279 |
| `CollateralUserStatusChangeRequestMessage` | `messages.application` |  | 12 |
| `CollateralUserStatusChangeResponseMessage` | `messages.application` |  | 6 |
| `ContingencyBroadcastMessage` | `messages.application` |  | 204 |
| `ControlMessageToTraderMessage` | `messages.application` |  | 249 |
| `DealerLimitUpdateMessage` | `messages.application` |  | 25 |
| `DownloadRequestMessage` | `messages.application` |  | 8 |
| `EnhancedMarketStatisticsReportMessage` | `messages.application` |  | 332 |
| `ErrorResponseMessage` | `messages.application` |  | 142 |
| `ExchangePortfolioRequestMessage` | `messages.application` |  | 4 |
| `ExchangePortfolioResponseMessage` | `messages.application` |  | 289 |
| `GatewayRouterRequestMessage` | `messages.application` |  | 8 |
| `GiveupConfirmationMessage` | `messages.application` |  | 81 |
| `GlobalContractsMessage` | `messages.application` |  | 122 |
| `GlobalIndicesMessage` | `messages.application` |  | 98 |
| `IndustryIndexReportMessage` | `messages.application` |  | 354 |
| `InstrumentMasterChangeMessage` | `messages.application` |  | 38 |
| `KillSwitchRequestMessage` | `messages.application` |  | 276 |
| `MarketIndexReportMessage` | `messages.application` |  | 26 |
| `MarketStatisticsReportMessage` | `messages.application` |  | 6 |
| `NormalOrderLimitUpdateMessage` | `messages.application` |  | 26 |
| `OrderCancellationRequestMessage` | `messages.application` |  | 276 |
| `OrderConfirmationMessage` | `messages.application` |  | 276 |
| `OrderEntryRequestMessage` | `messages.application` |  | 276 |
| `OrderModificationConfirmationMessage` | `messages.application` |  | 276 |
| `OrderModificationRequestMessage` | `messages.application` |  | 276 |
| `OrderResponseMessage` | `messages.application` |  | 276 |
| `ParticipantMasterChangeMessage` | `messages.application` |  | 43 |
| `PriceModificationMessage` | `messages.application` |  | 66 |
| `ResetUserPasswordMessage` | `messages.application` |  | 18 |
| `ResetUserPasswordResponseMessage` | `messages.application` |  | 18 |
| `SectorIndexReportMessage` | `messages.application` |  | 208 |
| `SecureBoxRegistrationRequestInMessage` | `messages.application` |  | 2 |
| `SecurityMasterChangeMessage` | `messages.application` |  | 258 |
| `SecurityStatusChangeMessage` | `messages.application` |  | 422 |
| `SignOffRequestOutMessage` | `messages.application` |  | 149 |
| `SignOnRequestInMessage` | `messages.application` |  | 238 |
| `SignOnRequestOutMessage` | `messages.application` |  | 238 |
| `SpreadBhavcopyMessage` | `messages.application` |  | 6 |
| `SpreadOrderEntryMessage` | `messages.application` |  | 440 |
| `SpreadOrderLimitUpdateMessage` | `messages.application` |  | 25 |
| `SpreadOrderResponseMessage` | `messages.application` |  | 440 |
| `SystemInformationInMessage` | `messages.application` |  | 4 |
| `SystemInformationOutMessage` | `messages.application` |  | 66 |
| `TradeConfirmationMessage` | `messages.application` |  | 256 |
| `TradeInquiryMessage` | `messages.application` |  | 194 |
| `UpdateLocalDatabaseHeaderMessage` | `messages.application` |  | 2 |
| `UpdateLocalDatabaseInMessage` | `messages.application` |  | 42 |
| `UpdateLocalDatabaseTrailerMessage` | `messages.application` |  | 2 |
| `UserAddressUnlockApproveMessage` | `messages.application` |  | 40 |
| `UserAddressUnlockConfirmMessage` | `messages.application` |  | 40 |
| `UserAddressUnlockRequestMessage` | `messages.application` |  | 74 |
| `UserOrderLimitUpdateMessage` | `messages.application` |  | 166 |
| `UserOrderValueLimitUpdateMessage` | `messages.application` |  | 168 |
| `UserTradeModifyCancelStatusChangeRequestMessage` | `messages.application` |  | 12 |
| `UserTradeModifyCancelStatusChangeResponseMessage` | `messages.application` |  | 6 |
| `SignOffRequestInMessage` | `messages.session` |  | 0 |
| `HeartbeatMessage` | `messages.session` |  | 0 |
| `HeaderRecordMessage` | `messages.session` |  | 0 |
| `TrailerRecordMessage` | `messages.session` |  | 0 |
| `SecureBoxRegistrationResponseOutMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nseindia-nsefo-orderentry-nnf-v9-51:build
```

Run the round trip alone:

```
gradle :nseindia-nsefo-orderentry-nnf-v9-51:roundTrip
```

