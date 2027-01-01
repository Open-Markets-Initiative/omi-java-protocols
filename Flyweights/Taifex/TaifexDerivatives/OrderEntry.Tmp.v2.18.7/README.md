# Taiwan Futures Exchange Order Entry Tmp v2.18.7

Generated Java Flyweights parser for Taifex Order Entry Tmp v2.18.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Taifex Derivatives](..).

## Usage

Gradle project `:flyweights-taifex-taifexderivatives-orderentry-tmp-v2-18-7` builds package `omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message whose length varies carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below: one holding repeating groups reads their entries through lists of entry flyweights in `groups`, each group found where the one before it ends when the message is wrapped, an optional field says whether it is on the wire through `has<Field>()`, a field after one finds where it starts rather than carrying a constant, and a payload of the rest of the frame, or as wide as an earlier field states, is read through a view.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ActivateApplicationSystemConfirmedMessage` | `messages.application` | `'<'` | 1 |
| `ActivateApplicationSystemMessage` | `messages.application` | `'2'` | 4 |
| `BulletinReportMessage` | `messages.application` | `'r'` | 16+ |
| `BulletinRequestMessage` | `messages.application` | `'q'` | 9+ |
| `ConfirmConnectionMessage` | `messages.application` | `'h'` | 1 |
| `ConnectionConfirmedMessage` | `messages.application` | `'i'` | 1 |
| `ErrorReportMessage` | `messages.application` | `'g'` | 26 |
| `FinalSequentialNumberNotificationForGroupMessage` | `messages.application` | `'\u00E6'` | 21 |
| `FlexBulletinReportMessage` | `messages.application` | `'\u00D6'` | 25+ |
| `FlexBulletinRequestMessage` | `messages.application` | `'\u00D5'` | 15+ |
| `FlexErrorReportMessage` | `messages.application` | `'\u00CB'` | 47 |
| `FlexProductDefinitionMessage` | `messages.application` | `'\u00DC'` | 13 |
| `FlexProductDefinitionRequestMessage` | `messages.application` | `'\u00DB'` | 56 |
| `LogonNoticeMessage` | `messages.application` | `'\u001E'` | 9 |
| `LogoutConfirmedMessage` | `messages.application` | `'P'` | 1 |
| `RequestForSupplementaryFlexGroupReportMessage` | `messages.application` | `'\u00F0'` | 11 |
| `RequestLogonMessage` | `messages.application` | `'('` | 15 |
| `ResendReportConfirmedMessage` | `messages.application` | `'*'` | 1 |
| `ResendReportMessage` | `messages.application` | `')'` | 6+ |
| `SendFlexGroupReportResendMessage` | `messages.application` | `'\u00F1'` | 14+ |
| `SystemNotificationMessage` | `messages.application` | `'v'` | 1+ |
| `SystemSettingMessage` | `messages.application` | `'u'` | 0+ |
| `TemporarySuspensionOfSupplementaryFlexGroupReportMessage` | `messages.application` | `'\u00F2'` | 7 |
| `TradeSessionStatusReportMessage` | `messages.application` | `'p'` | 5 |
| `TradeSessionStatusRequestMessage` | `messages.application` | `'o'` | 5 |
| `WakeUpCallConfirmedMessage` | `messages.application` | `'\u0014'` | 1 |
| `WakeUpCallMessage` | `messages.application` | `'\n'` | 5 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Condensed Version Order Status Report Message: 'Both Leg Pxs' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Execution Report Including Head Office And Branch Offices Message: 'Sym Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Flex Order Input Single Message: its layout is not one the Classes target can lay out either
- Flex Order Status Report Message: its layout is not one the Classes target can lay out either
- Flex Price Inquiry Input Message: its layout is not one the Classes target can lay out either
- Flex Price Inquiry Reply Message: its layout is not one the Classes target can lay out either
- Flex Quote Input Message: its layout is not one the Classes target can lay out either
- Order Input Long Format Message: 'Sym Long Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Input Message: 'Sym Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Status Report Long Format Message: 'Sym Long Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Status Report Message: 'Sym Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Price Inquiry Input Long Format Message: 'Sym Long Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Price Inquiry Input Message: 'Sym Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Price Inquiry Reply Long Format Message: 'Sym Long Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Price Inquiry Reply Message: 'Sym Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Input Long Format Message: 'Sym Long Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Input Message: 'Sym Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-taifex-taifexderivatives-orderentry-tmp-v2-18-7:build
```

