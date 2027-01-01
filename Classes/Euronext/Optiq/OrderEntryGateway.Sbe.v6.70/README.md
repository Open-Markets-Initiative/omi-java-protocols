# Euronext Order Entry Gateway Sbe v6.70

Generated Java parser for Euronext Order Entry Gateway Sbe v6.70.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:euronext-optiq-orderentrygateway-sbe-v6-70` builds package `omi.euronext.optiq.orderentrygateway.sbe.v6_70`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.messages.application.AckMessage;

AckMessage message = new AckMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.dispatch.PacketStream;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.types.Message;

PacketStream stream = new PacketStream();
for (PacketStream.Record record : stream.append(bytes, 0, bytes.length)) {
    for (Message message : record.decoded().messages()) {
        System.out.println(message);
    }
}
```

A record stating a length that is not valid fails the stream, which then reads nothing more.

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AckMessage` | `messages.application` |  | 137 |
| `AskForQuoteMessage` | `messages.application` |  | 18 |
| `ClearBookMessage` | `messages.application` |  | 17 |
| `CollarBreachConfirmationMessage` | `messages.application` |  | 57 |
| `CrossOrderMessage` | `messages.application` |  | 76 |
| `DeclarationCancelAndRefusalMessage` | `messages.application` |  | 58 |
| `FillMessage` | `messages.application` |  | 126 |
| `FundPriceInputAckMessage` | `messages.application` |  | 34 |
| `FundPriceInputMessage` | `messages.application` |  | 42 |
| `InstrumentSynchronizationListMessage` | `messages.application` |  | 16 |
| `KillMessage` | `messages.application` |  | 104 |
| `LiquidityProviderCommandMessage` | `messages.application` |  | 42 |
| `LogonAckMessage` | `messages.application` |  | 12 |
| `LogonMessage` | `messages.application` |  | 19 |
| `LogonRejectMessage` | `messages.application` |  | 17 |
| `LogoutMessage` | `messages.application` |  | 1 |
| `MassCancelAckMessage` | `messages.application` |  | 118 |
| `MmProtectionAckMessage` | `messages.application` |  | 88 |
| `MmProtectionRequestMessage` | `messages.application` |  | 40 |
| `MmSignInAckMessage` | `messages.application` |  | 150 |
| `MmSignInMessage` | `messages.application` |  | 102 |
| `NewWholesaleOrderMessage` | `messages.application` |  | 66 |
| `OpenOrderRequestMessage` | `messages.application` |  | 58 |
| `OwnershipRequestAckMessage` | `messages.application` |  | 43 |
| `OwnershipRequestMessage` | `messages.application` |  | 64 |
| `PriceInputMessage` | `messages.application` |  | 50 |
| `QuoteAckMessage` | `messages.application` |  | 85 |
| `QuoteRequestMessage` | `messages.application` |  | 120 |
| `QuotesMessage` | `messages.application` |  | 46 |
| `RejectMessage` | `messages.application` |  | 100 |
| `RequestForExecutionMessage` | `messages.application` |  | 17 |
| `RequestForImpliedExecutionMessage` | `messages.application` |  | 50 |
| `RfqAuditMessage` | `messages.application` |  | 59 |
| `RfqMatchingStatusMessage` | `messages.application` |  | 76 |
| `RfqNotificationMessage` | `messages.application` |  | 96 |
| `RfqlpMatchingStatusMessage` | `messages.application` |  | 66 |
| `SecurityDefinitionAckMessage` | `messages.application` |  | 80 |
| `SecurityDefinitionRequestMessage` | `messages.application` |  | 35 |
| `SynchronizationTimeMessage` | `messages.application` |  | 22 |
| `TechnicalRejectMessage` | `messages.application` |  | 17 |
| `TradeBustNotificationMessage` | `messages.application` |  | 113 |
| `WaveForLiquidityMessage` | `messages.application` |  | 55 |
| `WaveForLiquidityNotificationMessage` | `messages.application` |  | 111 |
| `WholesaleOrderAckMessage` | `messages.application` |  | 117 |
| `HeartbeatMessage` | `messages.session` |  | 0 |
| `TestRequestMessage` | `messages.session` |  | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :euronext-optiq-orderentrygateway-sbe-v6-70:build
```

Run the round trip alone:

```
gradle :euronext-optiq-orderentrygateway-sbe-v6-70:roundTrip
```

