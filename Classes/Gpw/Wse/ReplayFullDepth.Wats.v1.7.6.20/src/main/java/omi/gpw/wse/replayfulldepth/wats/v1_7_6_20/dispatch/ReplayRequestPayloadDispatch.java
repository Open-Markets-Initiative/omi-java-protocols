package omi.gpw.wse.replayfulldepth.wats.v1_7_6_20.dispatch;

import java.util.Optional;
import omi.gpw.wse.replayfulldepth.wats.v1_7_6_20.messages.application.ReplayRequest;
import omi.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Selects the message a Replay Request Payload branch holds by its Replay Message Type.
 */
public final class ReplayRequestPayloadDispatch {

    private ReplayRequestPayloadDispatch() {
    }

    /**
     * Decodes the message a Replay Message Type selects.
     *
     * @param replayMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long replayMessageType, byte[] data, int offset, int end) {
        Message message;
        if (replayMessageType == 1L) {
            message = new ReplayRequest();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
