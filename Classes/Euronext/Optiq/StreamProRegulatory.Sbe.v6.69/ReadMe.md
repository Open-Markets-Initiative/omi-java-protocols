# Euronext Stream Pro Regulatory Sbe v6.69

Generated Java parser for Euronext Stream Pro Regulatory Sbe v6.69.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [Euronext Optiq](..).

## Usage

Gradle project `:euronext-optiq-streamproregulatory-sbe-v6-69` builds package `omi.euronext.optiq.streamproregulatory.sbe.v6_69`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.messages.application.ChannelsConfigurationMessage;

ChannelsConfigurationMessage message = new ChannelsConfigurationMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ChannelsConfigurationMessage` | `messages.application` |  | 793 |
| `Rts1PostTradeTransparencyMessage` | `messages.application` |  | 287 |
| `Rts1PreTradeTransparencyMessage` | `messages.application` |  | 172 |
| `Rts2PostTradeTransparencyMessage` | `messages.application` |  | 359 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :euronext-optiq-streamproregulatory-sbe-v6-69:build
```

Run the round trip alone:

```
gradle :euronext-optiq-streamproregulatory-sbe-v6-69:roundTrip
```

