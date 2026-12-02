# Intercontinental Exchange Binary Order Gateway Sbe v7.0

Generated Java Flyweights parser for Ice Binary Order Gateway Sbe v7.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Intercontinental Exchange Futures](..).

## Usage

Gradle project `:flyweights-ice-icefutures-bgw-sbe-v7-0` builds package `omi.flyweights.ice.icefutures.bgw.sbe.v7_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CancelReplaceRequestMessage` | `messages.application` |  | 333 |
| `CancelRequestMessage` | `messages.application` |  | 41 |
| `ErrorMessage` | `messages.session` |  | 129 |
| `LogonReportMessage` | `messages.session` |  | 127 |
| `LogonRequestMessage` | `messages.session` |  | 236 |
| `LogoutReportMessage` | `messages.session` |  | 124 |
| `LogoutRequestMessage` | `messages.session` |  | 20 |
| `NewOrderCrossReportMessage` | `messages.application` |  | 145 |
| `NewOrderRequestMessage` | `messages.application` |  | 327 |
| `OrderMassCancelReportMessage` | `messages.application` |  | 151 |
| `OrderMassCancelRequestMessage` | `messages.application` |  | 89 |
| `QuoteReportMessage` | `messages.application` |  | 60 |
| `QuoteRequestMessage` | `messages.application` |  | 182 |
| `ResendReportMessage` | `messages.session` |  | 113 |
| `ResendRequestMessage` | `messages.session` |  | 8 |
| `SecurityDefinitionRejectMessage` | `messages.application` |  | 115 |
| `SecurityDefinitionRequestCreateFlexMessage` | `messages.application` |  | 28 |
| `SecurityDefinitionRequestMessage` | `messages.application` |  | 9 |
| `SequenceResetMessage` | `messages.session` |  | 5 |
| `TraderLogonReportMessage` | `messages.session` |  | 128 |
| `TraderLogonRequestMessage` | `messages.session` |  | 106 |
| `TraderLogoutReportMessage` | `messages.session` |  | 124 |
| `TraderLogoutRequestMessage` | `messages.session` |  | 20 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Execution Report Cancel Message: 'Exec I D order Exec Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Modify Message: 'Exec I D order Exec Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report New Message: 'Exec I D order Exec Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Reject Message: 'Exec I D order Exec Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Snapshot Message: 'Exec I D order Exec Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Execution Report Trade Message: 'Orig Order Id' is not a field of fixed width and position, which is all Flyweights reads yet
- Ip Report Message: 'I P Report Message No Users Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Ip Request Message: 'I P Request Message No Users Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Report Message: 'Mass Quote Report Message No Quote Sets Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Mass Quote Request Message: 'Mass Quote Request Message No Quote Sets Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- New Order Cross Request Message: 'New Order Cross Request Message No Sides Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- News Message: 'Text var String 16 Null' is not a field of fixed width and position, which is all Flyweights reads yet
- Quote Cancel Request Message: 'Quote Cancel Request Message No Quote Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Report Message: 'Security Definition Report Message No Block Details Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Report Product Message: 'Product Name' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Report Strategy Message: 'Security Definition Report Strategy Message No Block Details Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Request Create Strategy Message: 'Security Definition Request Create Strategy Message No Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Simple Open Framing Header Message: 'Framing Header' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-ice-icefutures-bgw-sbe-v7-0:build
```

