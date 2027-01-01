# The Members Exchange Risk Control Sbe v1.6

Generated Java parser for Memx Risk Control Sbe v1.6.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Memx Options](..).

## Usage

Gradle project `:memx-memxoptions-riskcontrol-sbe-v1-6` builds package `omi.memx.memxoptions.riskcontrol.sbe.v1_6`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskAcknowledgeRejMessage;

ActiveRiskAcknowledgeRejMessage message = new ActiveRiskAcknowledgeRejMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `ClientPacketStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.dispatch.ClientPacketStream;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;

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
| `ActiveRiskAcknowledgeRejMessage` | `messages.application` | `'!'` | 36 |
| `ActiveRiskAcknowledgedMessage` | `messages.application` | `' '` | 38 |
| `ActiveRiskAcknowledgementReqMessage` | `messages.application` | `'\u0003'` | 34 |
| `ActiveRiskQuantityUpdateNotificationMessage` | `messages.application` | `'"'` | 67 |
| `ActiveRiskThresholdChangeRejMessage` | `messages.application` | `'\u001F'` | 36 |
| `ActiveRiskThresholdChangeReqMessage` | `messages.application` | `'\u0002'` | 34 |
| `ActiveRiskThresholdStateMessage` | `messages.application` | `'\u001E'` | 38 |
| `BreachClearRejMessage` | `messages.application` | `'3'` | 30 |
| `BreachClearedMessage` | `messages.application` | `'4'` | 28 |
| `CpBreachCountThresholdChangeReqMessage` | `messages.application` | `'\b'` | 40 |
| `CpBreachCountThresholdStateMessage` | `messages.application` | `'\''` | 40 |
| `CpClearBreachReqMessage` | `messages.application` | `'\n'` | 28 |
| `CpDuplicateOrderThresholdChangeReqMessage` | `messages.application` | `'\u0016'` | 41 |
| `CpDuplicateOrderThresholdStateMessage` | `messages.application` | `'@'` | 41 |
| `CpExecutedNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0005'` | 44 |
| `CpExecutedNotionalThresholdStateMessage` | `messages.application` | `'$'` | 44 |
| `CpGrossNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0012'` | 40 |
| `CpGrossNotionalThresholdStateMessage` | `messages.application` | `'<'` | 40 |
| `CpMarketOrderGrossNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0013'` | 40 |
| `CpMarketOrderGrossNotionalThresholdStateMessage` | `messages.application` | `'='` | 40 |
| `CpMarketOrderNetNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0015'` | 40 |
| `CpMarketOrderNetNotionalThresholdStateMessage` | `messages.application` | `'?'` | 40 |
| `CpNetNotionalThresholdChangeReqMessage` | `messages.application` | `'\u0014'` | 40 |
| `CpNetNotionalThresholdStateMessage` | `messages.application` | `'>'` | 40 |
| `CpOrderRateThresholdChangeReqMessage` | `messages.application` | `'\u0017'` | 40 |
| `CpOrderRateThresholdStateMessage` | `messages.application` | `'A'` | 40 |
| `CpPercentOutstandingContractsThresholdChangeReqMessage` | `messages.application` | `'\u0007'` | 38 |
| `CpPercentOutstandingContractsThresholdStateMessage` | `messages.application` | `'&'` | 38 |
| `CpTotalExecutionsThresholdChangeReqMessage` | `messages.application` | `'\u0006'` | 40 |
| `CpTotalExecutionsThresholdStateMessage` | `messages.application` | `'%'` | 40 |
| `CpVolumeThresholdChangeReqMessage` | `messages.application` | `'\u0004'` | 44 |
| `CpVolumeThresholdStateMessage` | `messages.application` | `'#'` | 44 |
| `LoginAcceptedMessage` | `messages.session` | `'\u0001'` | 1 |
| `LoginRejectedMessage` | `messages.session` | `'\u0002'` | 1 |
| `LoginRequestMessage` | `messages.session` | `'d'` | 1 |
| `ManualCpBreachTriggerDoneMessage` | `messages.application` | `')'` | 44 |
| `ManualCpBreachTriggerPendingMessage` | `messages.application` | `'('` | 40 |
| `ManualCpBreachTriggerRejMessage` | `messages.application` | `'2'` | 34 |
| `ManualCpBreachTriggerReqMessage` | `messages.application` | `'\t'` | 33 |
| `PassiveRiskThresholdNotificationMessage` | `messages.application` | `'+'` | 30 |
| `ReplayAllRequestMessage` | `messages.session` | `'f'` | 8 |
| `ReplayBeginMessage` | `messages.session` | `'\u0005'` | 12 |
| `ReplayCompleteMessage` | `messages.session` | `'\u0007'` | 4 |
| `ReplayRejectedMessage` | `messages.session` | `'\u0006'` | 1 |
| `ReplayRequestMessage` | `messages.session` | `'e'` | 20 |
| `RiskSettingsQueryDoneMessage` | `messages.application` | `'0'` | 24 |
| `RiskSettingsQueryMessage` | `messages.application` | `'\u0001'` | 20 |
| `RiskSettingsQueryRejMessage` | `messages.application` | `'1'` | 22 |
| `RiskThresholdUpdateRejMessage` | `messages.application` | `'*'` | 23 |
| `SingleOrderAllowIsoOrdersChangeReqMessage` | `messages.application` | `'\u000B'` | 33 |
| `SingleOrderAllowIsoOrdersStateMessage` | `messages.application` | `','` | 33 |
| `SingleOrderAllowOrdersInCrossedMarketChangeReqMessage` | `messages.application` | `'\f'` | 33 |
| `SingleOrderAllowOrdersInCrossedMarketStateMessage` | `messages.application` | `'-'` | 33 |
| `SingleOrderMaxContractsChangeReqMessage` | `messages.application` | `'\u000E'` | 36 |
| `SingleOrderMaxContractsThresholdStateMessage` | `messages.application` | `'/'` | 36 |
| `SingleOrderMaxNotionalChangeReqMessage` | `messages.application` | `'\r'` | 40 |
| `SingleOrderMaxNotionalThresholdStateMessage` | `messages.application` | `'.'` | 40 |
| `StartOfSessionMessage` | `messages.session` | `'\u0003'` | 8 |
| `StreamBeginMessage` | `messages.session` | `'\b'` | 16 |
| `StreamCompleteMessage` | `messages.session` | `'\n'` | 8 |
| `StreamRejectedMessage` | `messages.session` | `'\t'` | 1 |
| `StreamRequestMessage` | `messages.session` | `'g'` | 16 |
| `HeartbeatMessage` | `messages.session` | `'\u0000'` | 0 |
| `EndOfSessionMessage` | `messages.session` | `'\u0004'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :memx-memxoptions-riskcontrol-sbe-v1-6:build
```

Run the round trip alone:

```
gradle :memx-memxoptions-riskcontrol-sbe-v1-6:roundTrip
```

