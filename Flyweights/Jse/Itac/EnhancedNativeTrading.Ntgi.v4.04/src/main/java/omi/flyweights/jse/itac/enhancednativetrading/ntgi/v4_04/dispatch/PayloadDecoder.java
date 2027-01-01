package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.dispatch;

import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.BusinessRejectMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.ExecutionReportMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.LogonMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.LogonResponseMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.LogoutMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.MissedMessageRequestAckMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.MissedMessageRequestMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.NewOrderMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.NewsMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.OrderCancelRejectMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.OrderCancelReplaceRequestMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.OrderCancelRequestMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.OrderMassCancelReportMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.OrderMassCancelRequestMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.RejectMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.SecurityDefinitionRequestMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.SecurityDefinitionResponseMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.SystemStatusMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application.TransmissionCompleteMessage;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonResponseMessage logonResponseMessage = new LogonResponseMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final MissedMessageRequestMessage missedMessageRequestMessage = new MissedMessageRequestMessage();

    private final MissedMessageRequestAckMessage missedMessageRequestAckMessage = new MissedMessageRequestAckMessage();

    private final TransmissionCompleteMessage transmissionCompleteMessage = new TransmissionCompleteMessage();

    private final SystemStatusMessage systemStatusMessage = new SystemStatusMessage();

    private final NewOrderMessage newOrderMessage = new NewOrderMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final OrderMassCancelRequestMessage orderMassCancelRequestMessage = new OrderMassCancelRequestMessage();

    private final OrderCancelReplaceRequestMessage orderCancelReplaceRequestMessage = new OrderCancelReplaceRequestMessage();

    private final SecurityDefinitionRequestMessage securityDefinitionRequestMessage = new SecurityDefinitionRequestMessage();

    private final ExecutionReportMessage executionReportMessage = new ExecutionReportMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final OrderMassCancelReportMessage orderMassCancelReportMessage = new OrderMassCancelReportMessage();

    private final SecurityDefinitionResponseMessage securityDefinitionResponseMessage = new SecurityDefinitionResponseMessage();

    private final NewsMessage newsMessage = new NewsMessage();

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
     * @throws omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'A':
                logonMessage.wrap(buffer, offset, end);
                return logonMessage;
            case 'B':
                logonResponseMessage.wrap(buffer, offset, end);
                return logonResponseMessage;
            case '5':
                logoutMessage.wrap(buffer, offset, end);
                return logoutMessage;
            case '3':
                rejectMessage.wrap(buffer, offset, end);
                return rejectMessage;
            case 'M':
                missedMessageRequestMessage.wrap(buffer, offset, end);
                return missedMessageRequestMessage;
            case 'N':
                missedMessageRequestAckMessage.wrap(buffer, offset, end);
                return missedMessageRequestAckMessage;
            case 'P':
                transmissionCompleteMessage.wrap(buffer, offset, end);
                return transmissionCompleteMessage;
            case 'n':
                systemStatusMessage.wrap(buffer, offset, end);
                return systemStatusMessage;
            case 'D':
                newOrderMessage.wrap(buffer, offset, end);
                return newOrderMessage;
            case 'F':
                orderCancelRequestMessage.wrap(buffer, offset, end);
                return orderCancelRequestMessage;
            case 'q':
                orderMassCancelRequestMessage.wrap(buffer, offset, end);
                return orderMassCancelRequestMessage;
            case 'G':
                orderCancelReplaceRequestMessage.wrap(buffer, offset, end);
                return orderCancelReplaceRequestMessage;
            case 'O':
                securityDefinitionRequestMessage.wrap(buffer, offset, end);
                return securityDefinitionRequestMessage;
            case '8':
                executionReportMessage.wrap(buffer, offset, end);
                return executionReportMessage;
            case '9':
                orderCancelRejectMessage.wrap(buffer, offset, end);
                return orderCancelRejectMessage;
            case 'r':
                orderMassCancelReportMessage.wrap(buffer, offset, end);
                return orderMassCancelReportMessage;
            case 'R':
                securityDefinitionResponseMessage.wrap(buffer, offset, end);
                return securityDefinitionResponseMessage;
            case 'Z':
                newsMessage.wrap(buffer, offset, end);
                return newsMessage;
            case 'j':
                businessRejectMessage.wrap(buffer, offset, end);
                return businessRejectMessage;
            default:
                return null;
        }
    }
}
