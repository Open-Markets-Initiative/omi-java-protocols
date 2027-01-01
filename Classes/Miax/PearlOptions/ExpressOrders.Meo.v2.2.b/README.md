# Miami International Holdings Express Orders Meo v2.2.b

Generated Java parser for Miax Express Orders Meo v2.2.b.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [MIAX Pearl Options](..).

## Usage

Gradle project `:miax-pearloptions-expressorders-meo-v2-2-b` builds package `omi.miax.pearloptions.expressorders.meo.v2_2_b`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.Arm2FirmLevelProtectionNotification;

Arm2FirmLevelProtectionNotification message = new Arm2FirmLevelProtectionNotification();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `PacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.miax.pearloptions.expressorders.meo.v2_2_b.dispatch.PacketStream;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.types.Message;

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
| `Arm2FirmLevelProtectionNotification` | `messages.application` |  | 33 |
| `Arm2UnderlyingLevelProtectionNotification` | `messages.application` |  | 48 |
| `Arm2UnderlyingLevelProtectionSettingsNotification` | `messages.application` |  | 48 |
| `Arm2UnderlyingLevelProtectionSettingsUpdateRequest` | `messages.application` |  | 28 |
| `Arm2UnderlyingLevelProtectionSettingsUpdateResponse` | `messages.application` |  | 20 |
| `ArmProtectionSettingsNotification` | `messages.application` |  | 59 |
| `ArmSettingsUpdateRequest` | `messages.application` |  | 54 |
| `ArmSettingsUpdateResponse` | `messages.application` |  | 20 |
| `BulkLiquidityMessage` | `messages.application` |  | 17 |
| `BulkLiquidityMessageResponse` | `messages.application` |  | 15 |
| `CancelNotification` | `messages.application` |  | 40 |
| `DoneForTheDayNotification` | `messages.application` |  | 63 |
| `ExecutionNotification` | `messages.application` |  | 64 |
| `GoodbyePacket` | `messages.session` | `'G'` | 1 |
| `LiquidityMassCancelRequest` | `messages.application` |  | 35 |
| `LiquidityMassCancelResponse` | `messages.application` |  | 9 |
| `LiquidityProtectionResetRequest` | `messages.application` |  | 31 |
| `LiquidityProtectionResetResponse` | `messages.application` |  | 9 |
| `LiquidityProtectionTriggerNotification` | `messages.application` |  | 24 |
| `LoginRequest` | `messages.session` | `'L'` | 35 |
| `LoginResponse` | `messages.session` | `'R'` | 10 |
| `LogoutRequest` | `messages.session` | `'X'` | 1 |
| `OpeningWidthReliefNotification` | `messages.application` |  | 23 |
| `OrderNotification` | `messages.application` |  | 63 |
| `RetransmissionRequest` | `messages.session` | `'A'` | 16 |
| `SelfTradeProtectionDesignationRequest` | `messages.application` |  | 9 |
| `SelfTradeProtectionDesignationResponse` | `messages.application` |  | 9 |
| `SeriesAssignmentRequest` | `messages.application` |  | 13 |
| `SeriesAssignmentResponse` | `messages.application` |  | 9 |
| `SeriesUpdate` | `messages.application` |  | 76 |
| `SingleSideLiquidityProtectionResetRequest` | `messages.application` |  | 17 |
| `SingleSideLiquidityProtectionResetResponse` | `messages.application` |  | 13 |
| `SingleSideLiquidityProtectionTriggerNotification` | `messages.application` |  | 26 |
| `SlapProtectionTriggerNotification` | `messages.application` |  | 35 |
| `SystemStateNotification` | `messages.application` |  | 18 |
| `TestPacket` | `messages.session` | `'T'` | 0 |
| `UnderlyingTradingStatusNotification` | `messages.application` |  | 29 |
| `SynchronizationComplete` | `messages.session` | `'C'` | 0 |
| `EndOfSession` | `messages.session` | `'E'` | 0 |
| `ServerHeartbeat` | `messages.session` | `'0'` | 0 |
| `ClientHeartbeat` | `messages.session` | `'1'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :miax-pearloptions-expressorders-meo-v2-2-b:build
```

Run the round trip alone:

```
gradle :miax-pearloptions-expressorders-meo-v2-2-b:roundTrip
```

