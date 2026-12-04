package omi.nasdaq.common.xmp.tcp.v1_0.dispatch;

import java.util.Optional;
import omi.nasdaq.common.xmp.tcp.v1_0.messages.session.TipDataPacket;
import omi.nasdaq.common.xmp.tcp.v1_0.types.Message;

/**
 * Selects the message a Payload branch holds by its Body Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Body Type selects.
     *
     * @param bodyType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long bodyType, byte[] data, int offset, int end) {
        Message message;
        if (bodyType == 5L) {
            message = new TipDataPacket();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
