# Athens Exchange Group Iocp Control Channel Iocp v5.1

Generated Java parser for Athex Iocp Control Channel Iocp v5.1.

Messages are plain classes that you can decode, inspect, modify, and encode back to their bytes.

A protocol of [OASIS](..).

## Usage

Gradle project `:athex-oasis-controlchannel-iocp-v5-1` builds package `omi.athex.oasis.controlchannel.iocp.v5_1`. Each protocol version has its own package, so a program can use two versions together.

Decode one message. The offset is where the message starts, after any packet or message header:

```java
import omi.athex.oasis.controlchannel.iocp.v5_1.messages.session.ClientChannelStatusMessage;

ClientChannelStatusMessage message = new ClientChannelStatusMessage();
if (message.parseFrom(data, offset)) {
    System.out.println(message);
    byte[] bytes = message.toBytes();
}
```

## Messages

Each message class carries its wire length as `BYTE_LENGTH`, and its type as `MESSAGE_TYPE` where the protocol selects messages by a type code.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClientChannelStatusMessage` | `messages.session` |  | 5 |
| `ClientCloseConnectionMessage` | `messages.session` |  | 5 |
| `ClientLoginMessage` | `messages.session` |  | 50 |
| `ClientRetransmissionMessage` | `messages.session` |  | 19 |
| `ClientTransmissionMessage` | `messages.session` |  | 10 |
| `ServerAuthenticationChallengeMessage` | `messages.session` |  | 8 |
| `ServerChannelStatusMessage` | `messages.session` |  | 7 |
| `ServerCloseConnectionMessage` | `messages.session` |  | 7 |
| `ServerGeneralErrorMessage` | `messages.session` |  | 7 |
| `ServerGeneralNotificationMessage` | `messages.session` |  | 11 |
| `ServerLoginMessage` | `messages.session` |  | 6 |
| `ServerRetransmissionMessage` | `messages.session` |  | 19 |
| `ServerTransmissionMessage` | `messages.session` |  | 11 |

## Verification

| Task | Reads | Description |
| --- | --- | --- |
| `roundTrip` |  | Program that decodes deterministic bytes into each message at a non-zero offset and requires it to encode back to the same bytes, decode again to an equal message, clear, and refuse a buffer too short to hold it. Runs as part of `check`. |

## Build

Requires JDK 17 and Gradle. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :athex-oasis-controlchannel-iocp-v5-1:build
```

Run the round trip alone:

```
gradle :athex-oasis-controlchannel-iocp-v5-1:roundTrip
```

