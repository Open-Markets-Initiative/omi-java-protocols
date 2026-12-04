# Taiwan Futures Exchange Order Entry Tmp v2.18.8

Generated Java Flyweights parser for Taifex Order Entry Tmp v2.18.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Taifex Derivatives](..).

## Usage

Gradle project `:flyweights-taifex-taifexderivatives-orderentry-tmp-v2-18-8` builds package `omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ActivateApplicationSystemConfirmedMessage` | `messages.application` | `'<'` | 1 |
| `ActivateApplicationSystemMessage` | `messages.application` | `'2'` | 4 |
| `ConfirmConnectionMessage` | `messages.application` | `'h'` | 1 |
| `ConnectionConfirmedMessage` | `messages.application` | `'i'` | 1 |
| `ErrorReportMessage` | `messages.application` | `'g'` | 26 |
| `FinalSequentialNumberNotificationForGroupMessage` | `messages.application` | `'\u00E6'` | 21 |
| `FlexErrorReportMessage` | `messages.application` | `'\u00CB'` | 47 |
| `FlexProductDefinitionMessage` | `messages.application` | `'\u00DC'` | 13 |
| `LogonNoticeMessage` | `messages.application` | `'\u001E'` | 9 |
| `LogoutConfirmedMessage` | `messages.application` | `'P'` | 1 |
| `RequestForSupplementaryFlexGroupReportMessage` | `messages.application` | `'\u00F0'` | 11 |
| `RequestLogonMessage` | `messages.application` | `'('` | 15 |
| `ResendReportConfirmedMessage` | `messages.application` | `'*'` | 1 |
| `TemporarySuspensionOfSupplementaryFlexGroupReportMessage` | `messages.application` | `'\u00F2'` | 7 |
| `TradeSessionStatusReportMessage` | `messages.application` | `'p'` | 5 |
| `TradeSessionStatusRequestMessage` | `messages.application` | `'o'` | 5 |
| `WakeUpCallConfirmedMessage` | `messages.application` | `'\u0014'` | 1 |
| `WakeUpCallMessage` | `messages.application` | `'\n'` | 5 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Bulletin Report Message: 'Data Char Hdr Msg Length 1516' is not a field of fixed width and position, which is all Flyweights reads yet
- Bulletin Request Message: 'Data Char Hdr Msg Length 159' is not a field of fixed width and position, which is all Flyweights reads yet
- Condensed Version Order Status Report Message: 'Both Leg Pxs' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Execution Report Including Head Office And Branch Offices Message: its layout is not one the Classes target can lay out either
- Flex Bulletin Report Message: 'Data Char Hdr Msg Length 1525' is not a field of fixed width and position, which is all Flyweights reads yet
- Flex Bulletin Request Message: 'Data Char Hdr Msg Length 1515' is not a field of fixed width and position, which is all Flyweights reads yet
- Flex Order Input Single Message: its layout is not one the Classes target can lay out either
- Flex Order Status Report Message: its layout is not one the Classes target can lay out either
- Flex Price Inquiry Input Message: its layout is not one the Classes target can lay out either
- Flex Price Inquiry Reply Message: its layout is not one the Classes target can lay out either
- Flex Product Definition Request Message: 'Contract Date' is a TextClock field, which Flyweights does not read yet
- Flex Quote Input Message: its layout is not one the Classes target can lay out either
- Order Input Long Format Message: its layout is not one the Classes target can lay out either
- Order Input Message: its layout is not one the Classes target can lay out either
- Order Status Report Long Format Message: its layout is not one the Classes target can lay out either
- Order Status Report Message: its layout is not one the Classes target can lay out either
- Price Inquiry Input Long Format Message: its layout is not one the Classes target can lay out either
- Price Inquiry Input Message: its layout is not one the Classes target can lay out either
- Price Inquiry Reply Long Format Message: its layout is not one the Classes target can lay out either
- Price Inquiry Reply Message: its layout is not one the Classes target can lay out either
- Quote Input Long Format Message: its layout is not one the Classes target can lay out either
- Quote Input Message: its layout is not one the Classes target can lay out either
- Resend Report Message: 'Data Uint 8 Hdr Msg Length 156' is not a field of fixed width and position, which is all Flyweights reads yet
- Send Flex Group Report Resend Message: 'Data Uint 8 Hdr Msg Length 1514' is not a field of fixed width and position, which is all Flyweights reads yet
- System Notification Message: 'Data Char Hdr Msg Length 151' is not a field of fixed width and position, which is all Flyweights reads yet
- System Setting Message: 'Data Char Hdr Msg Length 15' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-taifex-taifexderivatives-orderentry-tmp-v2-18-8:build
```

