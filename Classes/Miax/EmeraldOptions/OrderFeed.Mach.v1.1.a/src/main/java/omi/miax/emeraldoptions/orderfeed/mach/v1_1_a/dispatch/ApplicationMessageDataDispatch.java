package omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.dispatch;

import java.util.Optional;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application.ComplexOrderMessage;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application.ComplexStrategyDefinitionUpdateMessage;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application.OrderCloseMessage;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application.SimpleOrderMessage;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application.SimpleSeriesUpdateMessage;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application.SystemStateMessage;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application.SystemTimeMessage;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.types.Message;

/**
 * Selects the message a Data branch holds by its Message Type.
 */
public final class ApplicationMessageDataDispatch {

    private ApplicationMessageDataDispatch() {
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
        if (messageType == '1') {
            message = new SystemTimeMessage();
        } else if (messageType == 'P') {
            message = new SimpleSeriesUpdateMessage();
        } else if (messageType == 'S') {
            message = new SystemStateMessage();
        } else if (messageType == 'H') {
            message = new UnderlyingTradingStatusNotificationMessage();
        } else if (messageType == 'F') {
            message = new SimpleOrderMessage();
        } else if (messageType == 'C') {
            message = new ComplexStrategyDefinitionUpdateMessage();
        } else if (messageType == 'R') {
            message = new ComplexOrderMessage();
        } else if (messageType == 'x') {
            message = new OrderCloseMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
