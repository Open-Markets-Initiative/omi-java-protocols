# Taiwan Futures Exchange Drop Copy Service Tmp v2.18.7

Generated Java Flyweights parser for Taifex Drop Copy Service Tmp v2.18.7.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Taifex Derivatives](..).

## Usage

Gradle project `:flyweights-taifex-taifexderivatives-dropcopy-tmp-v2-18-7` builds package `omi.flyweights.taifex.taifexderivatives.dropcopy.tmp.v2_18_7`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ActivateApplicationSystemConfirmedMessage` | `messages.application` | `'<'` | 1 |
| `ActivateApplicationSystemMessage` | `messages.application` | `'2'` | 4 |
| `ConfirmConnectionMessage` | `messages.application` | `'h'` | 1 |
| `ConnectionConfirmedMessage` | `messages.application` | `'i'` | 1 |
| `DropCopyInitiateOperationConfirmedMessage` | `messages.application` | `'t'` | 8 |
| `DropCopyInitiateOperationMessage` | `messages.application` | `'s'` | 7 |
| `ErrorReportMessage` | `messages.application` | `'g'` | 26 |
| `FinalSequentialNumberNotificationForGroupMessage` | `messages.application` | `'\u00E6'` | 21 |
| `FlexDropCopyInitiateOperationConfirmedMessage` | `messages.application` | `'\u00D8'` | 32 |
| `FlexDropCopyInitiateOperationMessage` | `messages.application` | `'\u00D7'` | 14 |
| `FlexErrorReportMessage` | `messages.application` | `'\u00CB'` | 47 |
| `LogonNoticeMessage` | `messages.application` | `'\u001E'` | 9 |
| `LogoutConfirmedMessage` | `messages.application` | `'P'` | 1 |
| `RequestLogonMessage` | `messages.application` | `'('` | 15 |
| `WakeUpCallConfirmedMessage` | `messages.application` | `'\u0014'` | 1 |
| `WakeUpCallMessage` | `messages.application` | `'\n'` | 5 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Flex Order Status Report Message: its layout is not one the Classes target can lay out either
- Order Status Report Long Format Message: 'Sym Long Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet
- Order Status Report Message: 'Sym Symbol X' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-taifex-taifexderivatives-dropcopy-tmp-v2-18-7:build
```

