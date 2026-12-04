package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.dispatch;

import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.BusinessRejectMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.ExecutionReportMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.LogonMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.LogonReplyMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.LogoutMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.MissedMessageReportMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.MissedMessageRequestAckMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.MissedMessageRequestMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.OrderCancelRejectMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.OrderMassCancelReportMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.RejectMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application.SystemStatusMessage;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonReplyMessage logonReplyMessage = new LogonReplyMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final MissedMessageRequestMessage missedMessageRequestMessage = new MissedMessageRequestMessage();

    private final MissedMessageRequestAckMessage missedMessageRequestAckMessage = new MissedMessageRequestAckMessage();

    private final MissedMessageReportMessage missedMessageReportMessage = new MissedMessageReportMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final SystemStatusMessage systemStatusMessage = new SystemStatusMessage();

    private final ExecutionReportMessage executionReportMessage = new ExecutionReportMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final OrderMassCancelReportMessage orderMassCancelReportMessage = new OrderMassCancelReportMessage();

    private final BusinessRejectMessage businessRejectMessage = new BusinessRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'A':
                logonMessage.wrap(buffer, offset, end);
                return logonMessage;
            case 'B':
                logonReplyMessage.wrap(buffer, offset, end);
                return logonReplyMessage;
            case '5':
                logoutMessage.wrap(buffer, offset, end);
                return logoutMessage;
            case 'M':
                missedMessageRequestMessage.wrap(buffer, offset, end);
                return missedMessageRequestMessage;
            case 'N':
                missedMessageRequestAckMessage.wrap(buffer, offset, end);
                return missedMessageRequestAckMessage;
            case 'P':
                missedMessageReportMessage.wrap(buffer, offset, end);
                return missedMessageReportMessage;
            case '3':
                rejectMessage.wrap(buffer, offset, end);
                return rejectMessage;
            case 'n':
                systemStatusMessage.wrap(buffer, offset, end);
                return systemStatusMessage;
            case '8':
                executionReportMessage.wrap(buffer, offset, end);
                return executionReportMessage;
            case '9':
                orderCancelRejectMessage.wrap(buffer, offset, end);
                return orderCancelRejectMessage;
            case 'r':
                orderMassCancelReportMessage.wrap(buffer, offset, end);
                return orderMassCancelReportMessage;
            case 'j':
                businessRejectMessage.wrap(buffer, offset, end);
                return businessRejectMessage;
            default:
                return null;
        }
    }
}
