package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.dispatch;

import java.util.Optional;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.messages.application.RiskNotificationMessage;
import omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.types.Message;

/**
 * Selects the message a Unsequenced Message branch holds by its Unsequenced Message Type.
 */
public final class UnsequencedMessageDispatch {

    private UnsequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Unsequenced Message Type selects.
     *
     * @param unsequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char unsequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if (unsequencedMessageType == 'R') {
            message = new RiskNotificationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
