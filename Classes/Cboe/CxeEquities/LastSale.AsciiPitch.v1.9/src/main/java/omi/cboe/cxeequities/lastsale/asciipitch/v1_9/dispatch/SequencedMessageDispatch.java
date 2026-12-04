package omi.cboe.cxeequities.lastsale.asciipitch.v1_9.dispatch;

import java.util.Optional;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.messages.application.LastSaleEuropeMessage;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.messages.application.LastSaleEuropeMessageNew;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.types.Message;

/**
 * Selects the message a Sequenced Message branch holds by its Sequenced Message Type.
 */
public final class SequencedMessageDispatch {

    private SequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Sequenced Message Type selects.
     *
     * @param sequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char sequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if (sequencedMessageType == 'u') {
            message = new LastSaleEuropeMessage();
        } else if (sequencedMessageType == '7') {
            message = new LastSaleEuropeMessageNew();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
