package omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.dispatch;

import java.util.Optional;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.CancelOrderEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.ModifyOrderEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.NewOrderEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.PurgeOrdersEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.PurgeResetEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.ClientHeartbeat;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.LoginRequestMessage;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.LogoutRequest;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.types.Message;

/**
 * Selects the message a Firm Message branch holds by its Firm Message Type.
 */
public final class FirmMessageDispatch {

    private FirmMessageDispatch() {
    }

    /**
     * Decodes the message a Firm Message Type selects.
     *
     * @param firmMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long firmMessageType, byte[] data, int offset, int end) {
        Message message;
        if (firmMessageType == 1L) {
            message = new LoginRequestMessage();
        } else if (firmMessageType == 2L) {
            message = new LogoutRequest();
        } else if (firmMessageType == 3L) {
            message = new ClientHeartbeat();
        } else if (firmMessageType == 7001L) {
            message = new NewOrderEuEquitiesV();
        } else if (firmMessageType == 7003L) {
            message = new CancelOrderEuEquitiesV();
        } else if (firmMessageType == 7002L) {
            message = new ModifyOrderEuEquitiesV();
        } else if (firmMessageType == 7004L) {
            message = new PurgeOrdersEuEquitiesV();
        } else if (firmMessageType == 7005L) {
            message = new PurgeResetEuEquitiesV();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
