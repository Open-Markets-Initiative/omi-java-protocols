package omi.cboe.edgaequities.lastsale.asciipitch.v1_2_4.dispatch;

import java.util.Optional;
import omi.cboe.edgaequities.lastsale.asciipitch.v1_2_4.messages.application.LastSaleExtendedMessage;
import omi.cboe.edgaequities.lastsale.asciipitch.v1_2_4.messages.application.LastSaleMessage;
import omi.cboe.edgaequities.lastsale.asciipitch.v1_2_4.messages.application.TradeBreakMessage;
import omi.cboe.edgaequities.lastsale.asciipitch.v1_2_4.types.Message;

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
        if (sequencedMessageType == 'L') {
            message = new LastSaleMessage();
        } else if (sequencedMessageType == '5') {
            message = new LastSaleExtendedMessage();
        } else if (sequencedMessageType == 'B') {
            message = new TradeBreakMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
