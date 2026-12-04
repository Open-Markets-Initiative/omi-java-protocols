package omi.imperative.intelligentcross.snapshot.aspen.v1_08.dispatch;

import java.util.Optional;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session.LoginRejectMessage;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session.SuccessfulLoginMessage;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.types.Message;

/**
 * Selects the message a Server Payload branch holds by its Server Message Type.
 *
 * <p>Messages it may select that this library does not decode: BinaryDataMessage.</p>
 */
public final class ServerPayloadDispatch {

    private ServerPayloadDispatch() {
    }

    /**
     * Decodes the message a Server Message Type selects.
     *
     * @param serverMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char serverMessageType, byte[] data, int offset, int end) {
        Message message;
        if (serverMessageType == 'A') {
            message = new SuccessfulLoginMessage();
        } else if (serverMessageType == 'J') {
            message = new LoginRejectMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
