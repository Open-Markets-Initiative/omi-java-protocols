package omi.iex.iexoptions.marketdata.sbe.v1_04.dispatch;

import java.util.Optional;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.AddOrderCustomerMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.AddOrderNonCustomerMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.DeepTradeBreakMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.DeleteOrderMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.HeartbeatMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.InstrumentClearMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventCancelMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventExecutionMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.LiquidityEventNotificationMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.ModifyOrderMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OptionsAuctionSummaryMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OptionsAuctionWidthUpdateMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.OrderExecutionMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.QuoteUpdateCustomerInterestMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.QuoteUpdateNoCustomerInterestMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.RetransmissionRequestMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.RetransmissionResponseMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SequenceNumberResetMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SessionShutdownMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SnapshotHeaderMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.SymbolMappingMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TopsTradeBreakMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradeCorrectionMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradeMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.TradingStatusMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.application.UnderlyingRefDataMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.session.ClientHeartbeatMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.messages.session.ServerHeartbeatMessage;
import omi.iex.iexoptions.marketdata.sbe.v1_04.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: SequencedPacketMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 1L) {
            message = new UnderlyingRefDataMessage();
        } else if (templateId == 2L) {
            message = new SymbolMappingMessage();
        } else if (templateId == 3L) {
            message = new InstrumentClearMessage();
        } else if (templateId == 4L) {
            message = new TradingStatusMessage();
        } else if (templateId == 5L) {
            message = new OptionsAuctionSummaryMessage();
        } else if (templateId == 6L) {
            message = new OptionsAuctionWidthUpdateMessage();
        } else if (templateId == 7L) {
            message = new LiquidityEventNotificationMessage();
        } else if (templateId == 8L) {
            message = new LiquidityEventExecutionMessage();
        } else if (templateId == 9L) {
            message = new LiquidityEventCancelMessage();
        } else if (templateId == 100L) {
            message = new AddOrderNonCustomerMessage();
        } else if (templateId == 101L) {
            message = new AddOrderCustomerMessage();
        } else if (templateId == 102L) {
            message = new ModifyOrderMessage();
        } else if (templateId == 103L) {
            message = new DeleteOrderMessage();
        } else if (templateId == 104L) {
            message = new OrderExecutionMessage();
        } else if (templateId == 105L) {
            message = new DeepTradeBreakMessage();
        } else if (templateId == 200L) {
            message = new QuoteUpdateNoCustomerInterestMessage();
        } else if (templateId == 201L) {
            message = new QuoteUpdateCustomerInterestMessage();
        } else if (templateId == 202L) {
            message = new TradeMessage();
        } else if (templateId == 203L) {
            message = new TradeCorrectionMessage();
        } else if (templateId == 204L) {
            message = new TopsTradeBreakMessage();
        } else if (templateId == 300L) {
            message = new HeartbeatMessage();
        } else if (templateId == 302L) {
            message = new SessionShutdownMessage();
        } else if (templateId == 303L) {
            message = new SequenceNumberResetMessage();
        } else if (templateId == 400L) {
            message = new ServerHeartbeatMessage();
        } else if (templateId == 401L) {
            message = new ClientHeartbeatMessage();
        } else if (templateId == 402L) {
            message = new RetransmissionRequestMessage();
        } else if (templateId == 403L) {
            message = new RetransmissionResponseMessage();
        } else if (templateId == 601L) {
            message = new SnapshotHeaderMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
