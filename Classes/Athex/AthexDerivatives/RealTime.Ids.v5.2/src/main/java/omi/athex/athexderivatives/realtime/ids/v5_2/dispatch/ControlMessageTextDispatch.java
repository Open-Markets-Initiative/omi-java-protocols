package omi.athex.athexderivatives.realtime.ids.v5_2.dispatch;

import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.AdministrativeMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.EndOfDayControlMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.LineVerificationControlMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.StartOfDayControlMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;

/**
 * Selects the message a Control Message Text branch holds by its Message Type.
 */
public final class ControlMessageTextDispatch {

    private ControlMessageTextDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 'A') {
            message = new StartOfDayControlMessage();
        } else if (messageType == 'F') {
            message = new AdministrativeMessage();
        } else if (messageType == 'H') {
            message = new EndOfDayControlMessage();
        } else if (messageType == 'T') {
            message = new LineVerificationControlMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
