package omi.athex.athexderivatives.relaxed.ids.v5_2.dispatch;

import java.util.Optional;
import omi.athex.athexderivatives.relaxed.ids.v5_2.messages.application.ApaPostTradeMessage;
import omi.athex.athexderivatives.relaxed.ids.v5_2.messages.application.ApaPreTradeMessage;
import omi.athex.athexderivatives.relaxed.ids.v5_2.types.Message;

/**
 * Selects the message a Message Text branch holds by its Message Category.
 */
public final class MessageTextDispatch {

    private MessageTextDispatch() {
    }

    /**
     * Decodes the message a Message Category selects.
     *
     * @param messageCategory the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char messageCategory, byte[] data, int offset, int end) {
        Message message;
        if (messageCategory == 'U') {
            message = new ApaPostTradeMessage();
        } else if (messageCategory == 'V') {
            message = new ApaPreTradeMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
