# Taiwan Futures Exchange Order Entry Tmp v2.18.7

Generated Java parser for Taifex Order Entry Tmp v2.18.7.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Taifex Derivatives](..).

## Usage

Gradle project `:taifex-taifexderivatives-orderentry-tmp-v2-18-7` builds package `omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application.ActivateApplicationSystemConfirmedMessage;

ActivateApplicationSystemConfirmedMessage message = new ActivateApplicationSystemConfirmedMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

Read one side of a TCP connection. Append its bytes in order, as they arrive; `TmpMessageStream` holds a record split across appends until the rest arrives, and gives each whole one decoded:

```java
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.dispatch.TmpMessageStream;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;

TmpMessageStream stream = new TmpMessageStream();
for (TmpMessageStream.Record record : stream.append(bytes, 0, bytes.length)) {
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
| `ActivateApplicationSystemConfirmedMessage` | `messages.application` | `'<'` | 1 |
| `ActivateApplicationSystemMessage` | `messages.application` | `'2'` | 4 |
| `BulletinReportMessage` | `messages.application` | `'r'` | 16 |
| `BulletinRequestMessage` | `messages.application` | `'q'` | 9 |
| `CondensedVersionOrderStatusReportMessage` | `messages.application` | `'z'` | 58 |
| `ConfirmConnectionMessage` | `messages.application` | `'h'` | 1 |
| `ConnectionConfirmedMessage` | `messages.application` | `'i'` | 1 |
| `ErrorReportMessage` | `messages.application` | `'g'` | 26 |
| `ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage` | `messages.application` | `'j'` | 117 |
| `FinalSequentialNumberNotificationForGroupMessage` | `messages.application` | `'\u00E6'` | 21 |
| `FlexBulletinReportMessage` | `messages.application` | `'\u00D6'` | 25 |
| `FlexBulletinRequestMessage` | `messages.application` | `'\u00D5'` | 15 |
| `FlexErrorReportMessage` | `messages.application` | `'\u00CB'` | 47 |
| `FlexProductDefinitionMessage` | `messages.application` | `'\u00DC'` | 13 |
| `FlexProductDefinitionRequestMessage` | `messages.application` | `'\u00DB'` | 56 |
| `LogonNoticeMessage` | `messages.application` | `'\u001E'` | 9 |
| `LogoutConfirmedMessage` | `messages.application` | `'P'` | 1 |
| `OrderInputLongFormatMessage` | `messages.application` | `'\u0083'` | 82 |
| `OrderInputMessage` | `messages.application` | `'e'` | 62 |
| `OrderStatusReportLongFormatMessage` | `messages.application` | `'\u0084'` | 135 |
| `OrderStatusReportMessage` | `messages.application` | `'f'` | 115 |
| `PriceInquiryInputLongFormatMessage` | `messages.application` | `'\u0089'` | 56 |
| `PriceInquiryInputMessage` | `messages.application` | `'k'` | 36 |
| `PriceInquiryReplyLongFormatMessage` | `messages.application` | `'\u008A'` | 53 |
| `PriceInquiryReplyMessage` | `messages.application` | `'l'` | 33 |
| `QuoteInputLongFormatMessage` | `messages.application` | `'\u008B'` | 86 |
| `QuoteInputMessage` | `messages.application` | `'m'` | 66 |
| `RequestForSupplementaryFlexGroupReportMessage` | `messages.application` | `'\u00F0'` | 11 |
| `RequestLogonMessage` | `messages.application` | `'('` | 15 |
| `ResendReportConfirmedMessage` | `messages.application` | `'*'` | 1 |
| `ResendReportMessage` | `messages.application` | `')'` | 6 |
| `SendFlexGroupReportResendMessage` | `messages.application` | `'\u00F1'` | 14 |
| `SystemNotificationMessage` | `messages.application` | `'v'` | 1 |
| `SystemSettingMessage` | `messages.application` | `'u'` | 0 |
| `TemporarySuspensionOfSupplementaryFlexGroupReportMessage` | `messages.application` | `'\u00F2'` | 7 |
| `TradeSessionStatusReportMessage` | `messages.application` | `'p'` | 5 |
| `TradeSessionStatusRequestMessage` | `messages.application` | `'o'` | 5 |
| `WakeUpCallConfirmedMessage` | `messages.application` | `'\u0014'` | 1 |
| `WakeUpCallMessage` | `messages.application` | `'\n'` | 5 |
| `LogoutMessage` | `messages.application` | `'F'` | 0 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |
| `captureTest` | pcap or pcap-ng | Program that walks every UDP datagram of a capture through the `PacketDecoder`, and the records of every TCP connection through the stream of the side sending them, and requires every message to encode back to its own bytes. Not part of `check`, since it needs a capture: `-Pcapture` names it, and `-Pstrict` makes a datagram or record the decoder cannot walk, or a message of a type it does not decode, an error. A TCP connection missing bytes, or ending in bytes that make no whole record, is always an error. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :taifex-taifexderivatives-orderentry-tmp-v2-18-7:build
```

Run the round trip alone:

```
gradle :taifex-taifexderivatives-orderentry-tmp-v2-18-7:roundTrip
```

