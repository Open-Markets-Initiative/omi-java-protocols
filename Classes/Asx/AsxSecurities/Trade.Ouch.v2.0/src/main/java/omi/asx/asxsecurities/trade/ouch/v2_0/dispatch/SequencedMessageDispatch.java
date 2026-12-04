package omi.asx.asxsecurities.trade.ouch.v2_0.dispatch;

import java.util.Optional;
import omi.asx.asxsecurities.trade.ouch.v2_0.messages.application.OrderAcceptedMessage;
import omi.asx.asxsecurities.trade.ouch.v2_0.messages.application.OrderCancelledMessage;
import omi.asx.asxsecurities.trade.ouch.v2_0.messages.application.OrderExecutedMessage;
import omi.asx.asxsecurities.trade.ouch.v2_0.messages.application.OrderRejectedMessage;
import omi.asx.asxsecurities.trade.ouch.v2_0.messages.application.OrderReplacedMessage;
import omi.asx.asxsecurities.trade.ouch.v2_0.types.Message;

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
        if (sequencedMessageType == 'A') {
            message = new OrderAcceptedMessage();
        } else if (sequencedMessageType == 'J') {
            message = new OrderRejectedMessage();
        } else if (sequencedMessageType == 'U') {
            message = new OrderReplacedMessage();
        } else if (sequencedMessageType == 'C') {
            message = new OrderCancelledMessage();
        } else if (sequencedMessageType == 'E') {
            message = new OrderExecutedMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
