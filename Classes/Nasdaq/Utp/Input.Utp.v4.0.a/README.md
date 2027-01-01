# National Association of Securities Dealers Automated Quotations (Nasdaq) Utp v4.0.a

Generated Java parser for Nasdaq Utp v4.0.a.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Nasdaq Unlisted Trading Privileges Plan](..).

## Usage

Gradle project `:nasdaq-utp-input-utp-v4-0-a` builds package `omi.nasdaq.utp.input.utp.v4_0_a`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.nasdaq.utp.input.utp.v4_0_a.messages.application.AsOfTradeReportMessage;

AsOfTradeReportMessage message = new AsOfTradeReportMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.nasdaq.utp.input.utp.v4_0_a.dispatch.ClientPacketStream;
import omi.nasdaq.utp.input.utp.v4_0_a.types.Message;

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
| `AsOfTradeReportMessage` | `messages.application` | `'H'` | 70 |
| `AuctionCollarMessage` | `messages.application` | `'E'` | 66 |
| `DebugPacket` | `messages.session` | `'+'` | 0 |
| `EndOfDayMessage` | `messages.application` | `'F'` | 10 |
| `EndOfParticipantReportingMessage` | `messages.application` | `'G'` | 26 |
| `ExchangeCombinedQuoteMessageLongFormMessage` | `messages.application` | `'K'` | 67 |
| `ExchangeCombinedQuoteMessageShortFormMessage` | `messages.application` | `'P'` | 45 |
| `ExchangeOddLotQuoteMessageLongFormMessage` | `messages.application` | `'J'` | 41 |
| `ExchangeOddLotQuoteMessageShortFormMessage` | `messages.application` | `'O'` | 35 |
| `FinraAdfCombinedQuoteMessageWithBbo` | `messages.application` | `'R'` | 112 |
| `FinraAdfOddLotQuotationMessage` | `messages.application` | `'H'` | 49 |
| `FinraProtectedQuoteMessageWithBboInfoMessage` | `messages.application` | `'G'` | 107 |
| `FinraProtectedQuoteMessageWithoutBboInfoMessage` | `messages.application` | `'F'` | 75 |
| `FractionalAsOfTradeReportMessage` | `messages.application` | `'Q'` | 74 |
| `FractionalRegularTradeReportMessage` | `messages.application` | `'K'` | 73 |
| `FractionalTradeCancelErrorMessage` | `messages.application` | `'O'` | 74 |
| `FractionalTradeCorrectionMessage` | `messages.application` | `'P'` | 100 |
| `GeneralAdministrativeMessage` | `messages.application` | `'A'` | 28 |
| `LoginAcceptedPacket` | `messages.session` | `'A'` | 30 |
| `LoginRejectedPacket` | `messages.session` | `'J'` | 1 |
| `LoginRequestPacket` | `messages.session` | `'L'` | 46 |
| `MarketCenterMassTradingActionMessage` | `messages.application` | `'U'` | 57 |
| `MarketCenterTradingActionMessage` | `messages.application` | `'J'` | 46 |
| `MarketClosedMessage` | `messages.application` | `'Y'` | 26 |
| `MarketOpenMessage` | `messages.application` | `'X'` | 26 |
| `OpeningReferenceMidpointPriceMessage` | `messages.application` | `'M'` | 45 |
| `ProtectedExchangeQuoteMessageLongFormMessage` | `messages.application` | `'L'` | 63 |
| `ProtectedExchangeQuoteMessageShortFormMessage` | `messages.application` | `'Q'` | 41 |
| `RegShoShortSalePriceTestRestrictedIndicatorMessage` | `messages.application` | `'V'` | 38 |
| `RegularTradeReportMessage` | `messages.application` | `'E'` | 69 |
| `RejectMessage` | `messages.application` | `'R'` | 29 |
| `ReturnGeneralAdministrativeMessage` | `messages.application` | `'A'` | 12 |
| `ReturnMarketCenterTradingActionAcknowledgementMessage` | `messages.application` | `'J'` | 30 |
| `ReturnMarketClosedMessage` | `messages.application` | `'Y'` | 10 |
| `ReturnMarketOpenMessage` | `messages.application` | `'X'` | 10 |
| `SequenceAcknowledgementMessage` | `messages.application` | `'K'` | 26 |
| `SequenceInquiryMessage` | `messages.application` | `'C'` | 26 |
| `SequenceInquiryResponseMessage` | `messages.application` | `'C'` | 27 |
| `StartOfDayMessage` | `messages.application` | `'E'` | 10 |
| `SymbolStateInquiryMessage` | `messages.application` | `'S'` | 37 |
| `SymbolStateInquiryResponseMessage` | `messages.application` | `'S'` | 30 |
| `T1AdjustedClosingPriceMessage` | `messages.application` | `'N'` | 45 |
| `TradeCancelErrorMessage` | `messages.application` | `'I'` | 70 |
| `TradeCorrectionMessage` | `messages.application` | `'J'` | 92 |
| `TradingActionMessage` | `messages.application` | `'O'` | 56 |
| `ClientHeartbeatPacket` | `messages.session` | `'R'` | 0 |
| `LogoutRequestPacket` | `messages.session` | `'O'` | 0 |
| `ServerHeartbeatPacket` | `messages.session` | `'H'` | 0 |
| `EndOfSessionPacket` | `messages.session` | `'Z'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :nasdaq-utp-input-utp-v4-0-a:build
```

Run the round trip alone:

```
gradle :nasdaq-utp-input-utp-v4-0-a:roundTrip
```

