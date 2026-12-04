package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.dispatch;

import java.util.Optional;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.BusinessRejectMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.CrossBtfCancelRequestMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.ExecutionReportMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.HeartbeatMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.LogonMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.LogonReplyMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.LogoutMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.NewCrossBtfMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.NewOrderMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.OrderCancelRejectMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.OrderCancelReplaceRequestMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.OrderCancelRequestMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.OrderMassCancelReportMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.OrderMassCancelRequestMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application.RejectMessage;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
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
            message = new LogonMessage();
        } else if (messageType == 'B') {
            message = new LogonReplyMessage();
        } else if (messageType == '5') {
            message = new LogoutMessage();
        } else if (messageType == '0') {
            message = new HeartbeatMessage();
        } else if (messageType == '3') {
            message = new RejectMessage();
        } else if (messageType == 'D') {
            message = new NewOrderMessage();
        } else if (messageType == 'G') {
            message = new OrderCancelReplaceRequestMessage();
        } else if (messageType == 'F') {
            message = new OrderCancelRequestMessage();
        } else if (messageType == 'q') {
            message = new OrderMassCancelRequestMessage();
        } else if (messageType == '8') {
            message = new ExecutionReportMessage();
        } else if (messageType == '9') {
            message = new OrderCancelRejectMessage();
        } else if (messageType == 'r') {
            message = new OrderMassCancelReportMessage();
        } else if (messageType == 'C') {
            message = new NewCrossBtfMessage();
        } else if (messageType == 'H') {
            message = new CrossBtfCancelRequestMessage();
        } else if (messageType == 'j') {
            message = new BusinessRejectMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
