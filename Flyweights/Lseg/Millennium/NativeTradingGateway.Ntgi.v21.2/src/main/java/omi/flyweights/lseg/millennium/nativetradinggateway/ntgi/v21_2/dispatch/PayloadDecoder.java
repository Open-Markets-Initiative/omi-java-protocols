package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.dispatch;

import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.BusinessRejectMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.ExecutionReportMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.LogonMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.LogonReplyMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.LogoutMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.NewOrderMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.NewQuoteMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.OrderCancelRejectMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.OrderCancelReplaceRequestMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.OrderCancelRequestMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.OrderMassCancelReportMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.OrderMassCancelRequestMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.QuoteAckMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.QuoteRequestMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.QuoteRequestRejectMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.QuoteResponseMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.QuoteStatusReportMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.RejectMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.RfqExecutionReportMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.RfqQuoteMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application.SystemStatusMessage;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Message;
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

    private final RejectMessage rejectMessage = new RejectMessage();

    private final SystemStatusMessage systemStatusMessage = new SystemStatusMessage();

    private final NewOrderMessage newOrderMessage = new NewOrderMessage();

    private final NewQuoteMessage newQuoteMessage = new NewQuoteMessage();

    private final OrderCancelReplaceRequestMessage orderCancelReplaceRequestMessage = new OrderCancelReplaceRequestMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final OrderMassCancelRequestMessage orderMassCancelRequestMessage = new OrderMassCancelRequestMessage();

    private final ExecutionReportMessage executionReportMessage = new ExecutionReportMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final OrderMassCancelReportMessage orderMassCancelReportMessage = new OrderMassCancelReportMessage();

    private final QuoteRequestMessage quoteRequestMessage = new QuoteRequestMessage();

    private final QuoteStatusReportMessage quoteStatusReportMessage = new QuoteStatusReportMessage();

    private final QuoteRequestRejectMessage quoteRequestRejectMessage = new QuoteRequestRejectMessage();

    private final RfqQuoteMessage rfqQuoteMessage = new RfqQuoteMessage();

    private final QuoteAckMessage quoteAckMessage = new QuoteAckMessage();

    private final QuoteResponseMessage quoteResponseMessage = new QuoteResponseMessage();

    private final RfqExecutionReportMessage rfqExecutionReportMessage = new RfqExecutionReportMessage();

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
     * @throws omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.DecodeException when the bytes are too few for the message selected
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
            case '3':
                rejectMessage.wrap(buffer, offset, end);
                return rejectMessage;
            case 'n':
                systemStatusMessage.wrap(buffer, offset, end);
                return systemStatusMessage;
            case 'D':
                newOrderMessage.wrap(buffer, offset, end);
                return newOrderMessage;
            case 'S':
                newQuoteMessage.wrap(buffer, offset, end);
                return newQuoteMessage;
            case 'G':
                orderCancelReplaceRequestMessage.wrap(buffer, offset, end);
                return orderCancelReplaceRequestMessage;
            case 'F':
                orderCancelRequestMessage.wrap(buffer, offset, end);
                return orderCancelRequestMessage;
            case 'q':
                orderMassCancelRequestMessage.wrap(buffer, offset, end);
                return orderMassCancelRequestMessage;
            case '8':
                executionReportMessage.wrap(buffer, offset, end);
                return executionReportMessage;
            case '9':
                orderCancelRejectMessage.wrap(buffer, offset, end);
                return orderCancelRejectMessage;
            case 'r':
                orderMassCancelReportMessage.wrap(buffer, offset, end);
                return orderMassCancelReportMessage;
            case 'a':
                quoteRequestMessage.wrap(buffer, offset, end);
                return quoteRequestMessage;
            case 'c':
                quoteStatusReportMessage.wrap(buffer, offset, end);
                return quoteStatusReportMessage;
            case 'b':
                quoteRequestRejectMessage.wrap(buffer, offset, end);
                return quoteRequestRejectMessage;
            case 'd':
                rfqQuoteMessage.wrap(buffer, offset, end);
                return rfqQuoteMessage;
            case 'e':
                quoteAckMessage.wrap(buffer, offset, end);
                return quoteAckMessage;
            case 'f':
                quoteResponseMessage.wrap(buffer, offset, end);
                return quoteResponseMessage;
            case 'g':
                rfqExecutionReportMessage.wrap(buffer, offset, end);
                return rfqExecutionReportMessage;
            case 'j':
                businessRejectMessage.wrap(buffer, offset, end);
                return businessRejectMessage;
            default:
                return null;
        }
    }
}
