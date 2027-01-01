package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.dispatch;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.CancelReplaceRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.CancelRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.ExecutionReportCancelMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.ExecutionReportModifyMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.ExecutionReportNewMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.ExecutionReportRejectMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.ExecutionReportSnapshotMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.ExecutionReportTradeMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.IpReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.IpRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.MassQuoteReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.MassQuoteRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.NewOrderCrossReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.NewOrderCrossRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.NewOrderRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.NewsMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.OrderMassCancelReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.OrderMassCancelRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.QuoteCancelRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.QuoteReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.QuoteRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.SecurityDefinitionRejectMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.SecurityDefinitionReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.SecurityDefinitionReportProductMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.SecurityDefinitionReportStrategyMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.SecurityDefinitionRequestCreateFlexMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.SecurityDefinitionRequestCreateStrategyMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.SecurityDefinitionRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application.SimpleOpenFramingHeaderMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.ErrorMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.LogonReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.LogonRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.LogoutReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.LogoutRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.ResendReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.ResendRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.SequenceResetMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.TraderLogonReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.TraderLogonRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.TraderLogoutReportMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session.TraderLogoutRequestMessage;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SimpleOpenFramingHeaderMessage simpleOpenFramingHeaderMessage = new SimpleOpenFramingHeaderMessage();

    private final LogonRequestMessage logonRequestMessage = new LogonRequestMessage();

    private final LogonReportMessage logonReportMessage = new LogonReportMessage();

    private final LogoutRequestMessage logoutRequestMessage = new LogoutRequestMessage();

    private final LogoutReportMessage logoutReportMessage = new LogoutReportMessage();

    private final ErrorMessage errorMessage = new ErrorMessage();

    private final NewsMessage newsMessage = new NewsMessage();

    private final SecurityDefinitionReportStrategyMessage securityDefinitionReportStrategyMessage = new SecurityDefinitionReportStrategyMessage();

    private final SecurityDefinitionReportMessage securityDefinitionReportMessage = new SecurityDefinitionReportMessage();

    private final SecurityDefinitionRejectMessage securityDefinitionRejectMessage = new SecurityDefinitionRejectMessage();

    private final SecurityDefinitionRequestMessage securityDefinitionRequestMessage = new SecurityDefinitionRequestMessage();

    private final SecurityDefinitionReportProductMessage securityDefinitionReportProductMessage = new SecurityDefinitionReportProductMessage();

    private final IpRequestMessage ipRequestMessage = new IpRequestMessage();

    private final IpReportMessage ipReportMessage = new IpReportMessage();

    private final TraderLogonRequestMessage traderLogonRequestMessage = new TraderLogonRequestMessage();

    private final TraderLogonReportMessage traderLogonReportMessage = new TraderLogonReportMessage();

    private final TraderLogoutRequestMessage traderLogoutRequestMessage = new TraderLogoutRequestMessage();

    private final TraderLogoutReportMessage traderLogoutReportMessage = new TraderLogoutReportMessage();

    private final NewOrderRequestMessage newOrderRequestMessage = new NewOrderRequestMessage();

    private final CancelReplaceRequestMessage cancelReplaceRequestMessage = new CancelReplaceRequestMessage();

    private final CancelRequestMessage cancelRequestMessage = new CancelRequestMessage();

    private final QuoteRequestMessage quoteRequestMessage = new QuoteRequestMessage();

    private final NewOrderCrossRequestMessage newOrderCrossRequestMessage = new NewOrderCrossRequestMessage();

    private final OrderMassCancelRequestMessage orderMassCancelRequestMessage = new OrderMassCancelRequestMessage();

    private final MassQuoteRequestMessage massQuoteRequestMessage = new MassQuoteRequestMessage();

    private final QuoteCancelRequestMessage quoteCancelRequestMessage = new QuoteCancelRequestMessage();

    private final SecurityDefinitionRequestCreateStrategyMessage securityDefinitionRequestCreateStrategyMessage = new SecurityDefinitionRequestCreateStrategyMessage();

    private final SecurityDefinitionRequestCreateFlexMessage securityDefinitionRequestCreateFlexMessage = new SecurityDefinitionRequestCreateFlexMessage();

    private final ExecutionReportNewMessage executionReportNewMessage = new ExecutionReportNewMessage();

    private final ExecutionReportModifyMessage executionReportModifyMessage = new ExecutionReportModifyMessage();

    private final ExecutionReportCancelMessage executionReportCancelMessage = new ExecutionReportCancelMessage();

    private final ExecutionReportRejectMessage executionReportRejectMessage = new ExecutionReportRejectMessage();

    private final ExecutionReportSnapshotMessage executionReportSnapshotMessage = new ExecutionReportSnapshotMessage();

    private final ExecutionReportTradeMessage executionReportTradeMessage = new ExecutionReportTradeMessage();

    private final QuoteReportMessage quoteReportMessage = new QuoteReportMessage();

    private final NewOrderCrossReportMessage newOrderCrossReportMessage = new NewOrderCrossReportMessage();

    private final OrderMassCancelReportMessage orderMassCancelReportMessage = new OrderMassCancelReportMessage();

    private final MassQuoteReportMessage massQuoteReportMessage = new MassQuoteReportMessage();

    private final ResendRequestMessage resendRequestMessage = new ResendRequestMessage();

    private final ResendReportMessage resendReportMessage = new ResendReportMessage();

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 0L) {
            simpleOpenFramingHeaderMessage.wrap(buffer, offset, end);
            return simpleOpenFramingHeaderMessage;
        }
        if (templateId == 1L) {
            logonRequestMessage.wrap(buffer, offset, end);
            return logonRequestMessage;
        }
        if (templateId == 101L) {
            logonReportMessage.wrap(buffer, offset, end);
            return logonReportMessage;
        }
        if (templateId == 13L) {
            logoutRequestMessage.wrap(buffer, offset, end);
            return logoutRequestMessage;
        }
        if (templateId == 113L) {
            logoutReportMessage.wrap(buffer, offset, end);
            return logoutReportMessage;
        }
        if (templateId == 114L) {
            errorMessage.wrap(buffer, offset, end);
            return errorMessage;
        }
        if (templateId == 116L) {
            newsMessage.wrap(buffer, offset, end);
            return newsMessage;
        }
        if (templateId == 112L) {
            securityDefinitionReportStrategyMessage.wrap(buffer, offset, end);
            return securityDefinitionReportStrategyMessage;
        }
        if (templateId == 115L) {
            securityDefinitionReportMessage.wrap(buffer, offset, end);
            return securityDefinitionReportMessage;
        }
        if (templateId == 155L) {
            securityDefinitionRejectMessage.wrap(buffer, offset, end);
            return securityDefinitionRejectMessage;
        }
        if (templateId == 15L) {
            securityDefinitionRequestMessage.wrap(buffer, offset, end);
            return securityDefinitionRequestMessage;
        }
        if (templateId == 154L) {
            securityDefinitionReportProductMessage.wrap(buffer, offset, end);
            return securityDefinitionReportProductMessage;
        }
        if (templateId == 2001L) {
            ipRequestMessage.wrap(buffer, offset, end);
            return ipRequestMessage;
        }
        if (templateId == 2002L) {
            ipReportMessage.wrap(buffer, offset, end);
            return ipReportMessage;
        }
        if (templateId == 2L) {
            traderLogonRequestMessage.wrap(buffer, offset, end);
            return traderLogonRequestMessage;
        }
        if (templateId == 102L) {
            traderLogonReportMessage.wrap(buffer, offset, end);
            return traderLogonReportMessage;
        }
        if (templateId == 3L) {
            traderLogoutRequestMessage.wrap(buffer, offset, end);
            return traderLogoutRequestMessage;
        }
        if (templateId == 103L) {
            traderLogoutReportMessage.wrap(buffer, offset, end);
            return traderLogoutReportMessage;
        }
        if (templateId == 4L) {
            newOrderRequestMessage.wrap(buffer, offset, end);
            return newOrderRequestMessage;
        }
        if (templateId == 5L) {
            cancelReplaceRequestMessage.wrap(buffer, offset, end);
            return cancelReplaceRequestMessage;
        }
        if (templateId == 6L) {
            cancelRequestMessage.wrap(buffer, offset, end);
            return cancelRequestMessage;
        }
        if (templateId == 7L) {
            quoteRequestMessage.wrap(buffer, offset, end);
            return quoteRequestMessage;
        }
        if (templateId == 8L) {
            newOrderCrossRequestMessage.wrap(buffer, offset, end);
            return newOrderCrossRequestMessage;
        }
        if (templateId == 9L) {
            orderMassCancelRequestMessage.wrap(buffer, offset, end);
            return orderMassCancelRequestMessage;
        }
        if (templateId == 10L) {
            massQuoteRequestMessage.wrap(buffer, offset, end);
            return massQuoteRequestMessage;
        }
        if (templateId == 11L) {
            quoteCancelRequestMessage.wrap(buffer, offset, end);
            return quoteCancelRequestMessage;
        }
        if (templateId == 12L) {
            securityDefinitionRequestCreateStrategyMessage.wrap(buffer, offset, end);
            return securityDefinitionRequestCreateStrategyMessage;
        }
        if (templateId == 14L) {
            securityDefinitionRequestCreateFlexMessage.wrap(buffer, offset, end);
            return securityDefinitionRequestCreateFlexMessage;
        }
        if (templateId == 104L) {
            executionReportNewMessage.wrap(buffer, offset, end);
            return executionReportNewMessage;
        }
        if (templateId == 105L) {
            executionReportModifyMessage.wrap(buffer, offset, end);
            return executionReportModifyMessage;
        }
        if (templateId == 106L) {
            executionReportCancelMessage.wrap(buffer, offset, end);
            return executionReportCancelMessage;
        }
        if (templateId == 151L) {
            executionReportRejectMessage.wrap(buffer, offset, end);
            return executionReportRejectMessage;
        }
        if (templateId == 152L) {
            executionReportSnapshotMessage.wrap(buffer, offset, end);
            return executionReportSnapshotMessage;
        }
        if (templateId == 153L) {
            executionReportTradeMessage.wrap(buffer, offset, end);
            return executionReportTradeMessage;
        }
        if (templateId == 107L) {
            quoteReportMessage.wrap(buffer, offset, end);
            return quoteReportMessage;
        }
        if (templateId == 108L) {
            newOrderCrossReportMessage.wrap(buffer, offset, end);
            return newOrderCrossReportMessage;
        }
        if (templateId == 109L) {
            orderMassCancelReportMessage.wrap(buffer, offset, end);
            return orderMassCancelReportMessage;
        }
        if (templateId == 110L) {
            massQuoteReportMessage.wrap(buffer, offset, end);
            return massQuoteReportMessage;
        }
        if (templateId == 16L) {
            resendRequestMessage.wrap(buffer, offset, end);
            return resendRequestMessage;
        }
        if (templateId == 117L) {
            resendReportMessage.wrap(buffer, offset, end);
            return resendReportMessage;
        }
        if (templateId == 111L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        return null;
    }
}
