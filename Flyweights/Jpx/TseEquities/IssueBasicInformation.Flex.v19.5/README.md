# Japan Exchange Group IssueBasicInformation Flex v19.5

Generated Java Flyweights parser for Jpx IssueBasicInformation Flex v19.5.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Tokyo Stock Exchange Equities](..).

## Usage

Gradle project `:flyweights-jpx-tseequities-issuebasicinformation-flex-v19-5` builds package `omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BasePriceInformationMessage` | `messages.application` |  | 66 |
| `ControlMessage` | `messages.application` |  | 10 |
| `IssueInformationMessage` | `messages.application` |  | 123 |
| `MulticastGroupNumberInformationMessage` | `messages.application` |  | 14 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-jpx-tseequities-issuebasicinformation-flex-v19-5:build
```

