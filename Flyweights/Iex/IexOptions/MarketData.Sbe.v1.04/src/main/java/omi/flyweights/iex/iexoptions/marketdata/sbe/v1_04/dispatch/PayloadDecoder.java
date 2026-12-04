package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.dispatch;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.AddOrderCustomerMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.AddOrderNonCustomerMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.DeepTradeBreakMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.DeleteOrderMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.HeartbeatMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.InstrumentClearMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventCancelMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventExecutionMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventNotificationMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.ModifyOrderMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OptionsAuctionSummaryMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OptionsAuctionWidthUpdateMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OrderExecutionMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.QuoteUpdateCustomerInterestMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.QuoteUpdateNoCustomerInterestMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.RetransmissionRequestMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.RetransmissionResponseMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SequenceNumberResetMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SessionShutdownMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SnapshotHeaderMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TopsTradeBreakMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradeCorrectionMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradeMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradingStatusMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application.UnderlyingRefDataMessage;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final UnderlyingRefDataMessage underlyingRefDataMessage = new UnderlyingRefDataMessage();

    private final InstrumentClearMessage instrumentClearMessage = new InstrumentClearMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final OptionsAuctionSummaryMessage optionsAuctionSummaryMessage = new OptionsAuctionSummaryMessage();

    private final OptionsAuctionWidthUpdateMessage optionsAuctionWidthUpdateMessage = new OptionsAuctionWidthUpdateMessage();

    private final LiquidityEventNotificationMessage liquidityEventNotificationMessage = new LiquidityEventNotificationMessage();

    private final LiquidityEventExecutionMessage liquidityEventExecutionMessage = new LiquidityEventExecutionMessage();

    private final LiquidityEventCancelMessage liquidityEventCancelMessage = new LiquidityEventCancelMessage();

    private final AddOrderNonCustomerMessage addOrderNonCustomerMessage = new AddOrderNonCustomerMessage();

    private final AddOrderCustomerMessage addOrderCustomerMessage = new AddOrderCustomerMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    private final DeepTradeBreakMessage deepTradeBreakMessage = new DeepTradeBreakMessage();

    private final QuoteUpdateNoCustomerInterestMessage quoteUpdateNoCustomerInterestMessage = new QuoteUpdateNoCustomerInterestMessage();

    private final QuoteUpdateCustomerInterestMessage quoteUpdateCustomerInterestMessage = new QuoteUpdateCustomerInterestMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final TopsTradeBreakMessage topsTradeBreakMessage = new TopsTradeBreakMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final SessionShutdownMessage sessionShutdownMessage = new SessionShutdownMessage();

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RetransmissionResponseMessage retransmissionResponseMessage = new RetransmissionResponseMessage();

    private final SnapshotHeaderMessage snapshotHeaderMessage = new SnapshotHeaderMessage();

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
     * @throws omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            underlyingRefDataMessage.wrap(buffer, offset, end);
            return underlyingRefDataMessage;
        }
        if (templateId == 3L) {
            instrumentClearMessage.wrap(buffer, offset, end);
            return instrumentClearMessage;
        }
        if (templateId == 4L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (templateId == 5L) {
            optionsAuctionSummaryMessage.wrap(buffer, offset, end);
            return optionsAuctionSummaryMessage;
        }
        if (templateId == 6L) {
            optionsAuctionWidthUpdateMessage.wrap(buffer, offset, end);
            return optionsAuctionWidthUpdateMessage;
        }
        if (templateId == 7L) {
            liquidityEventNotificationMessage.wrap(buffer, offset, end);
            return liquidityEventNotificationMessage;
        }
        if (templateId == 8L) {
            liquidityEventExecutionMessage.wrap(buffer, offset, end);
            return liquidityEventExecutionMessage;
        }
        if (templateId == 9L) {
            liquidityEventCancelMessage.wrap(buffer, offset, end);
            return liquidityEventCancelMessage;
        }
        if (templateId == 100L) {
            addOrderNonCustomerMessage.wrap(buffer, offset, end);
            return addOrderNonCustomerMessage;
        }
        if (templateId == 101L) {
            addOrderCustomerMessage.wrap(buffer, offset, end);
            return addOrderCustomerMessage;
        }
        if (templateId == 102L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (templateId == 103L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (templateId == 104L) {
            orderExecutionMessage.wrap(buffer, offset, end);
            return orderExecutionMessage;
        }
        if (templateId == 105L) {
            deepTradeBreakMessage.wrap(buffer, offset, end);
            return deepTradeBreakMessage;
        }
        if (templateId == 200L) {
            quoteUpdateNoCustomerInterestMessage.wrap(buffer, offset, end);
            return quoteUpdateNoCustomerInterestMessage;
        }
        if (templateId == 201L) {
            quoteUpdateCustomerInterestMessage.wrap(buffer, offset, end);
            return quoteUpdateCustomerInterestMessage;
        }
        if (templateId == 202L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (templateId == 203L) {
            tradeCorrectionMessage.wrap(buffer, offset, end);
            return tradeCorrectionMessage;
        }
        if (templateId == 204L) {
            topsTradeBreakMessage.wrap(buffer, offset, end);
            return topsTradeBreakMessage;
        }
        if (templateId == 300L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (templateId == 302L) {
            sessionShutdownMessage.wrap(buffer, offset, end);
            return sessionShutdownMessage;
        }
        if (templateId == 303L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        if (templateId == 402L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (templateId == 403L) {
            retransmissionResponseMessage.wrap(buffer, offset, end);
            return retransmissionResponseMessage;
        }
        if (templateId == 601L) {
            snapshotHeaderMessage.wrap(buffer, offset, end);
            return snapshotHeaderMessage;
        }
        return null;
    }
}
