package omi.b3.b3derivatives.binaryumdf.sbe.v1_8.dispatch;

import java.util.Optional;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.AuctionImbalanceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ChannelResetMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ClosingPriceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.DeleteOrderMboMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.DeprecatedPriceBandMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.DeprecatedSecurityDefinitionMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.EmptyBookMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ExecutionStatisticsMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ExecutionSummaryMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ForwardTradeMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.HighPriceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.LastTradePriceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.LowPriceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.MassDeleteOrdersMboMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.NewsMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OpenInterestMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OpeningPriceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OrderMboMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.PriceBandMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.QuantityBandMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SecurityDefinitionMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SecurityGroupPhaseMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SecurityStatusMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SequenceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SequenceResetMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SettlementPriceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SnapshotFullRefreshHeaderMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SnapshotFullRefreshOrdersMboMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.TheoreticalOpeningPriceMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.TradeBustMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.TradeMessage;
import omi.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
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
            message = new SequenceResetMessage();
        } else if (templateId == 2L) {
            message = new SequenceMessage();
        } else if (templateId == 9L) {
            message = new EmptyBookMessage();
        } else if (templateId == 11L) {
            message = new ChannelResetMessage();
        } else if (templateId == 3L) {
            message = new SecurityStatusMessage();
        } else if (templateId == 10L) {
            message = new SecurityGroupPhaseMessage();
        } else if (templateId == 4L) {
            message = new DeprecatedSecurityDefinitionMessage();
        } else if (templateId == 12L) {
            message = new SecurityDefinitionMessage();
        } else if (templateId == 5L) {
            message = new NewsMessage();
        } else if (templateId == 15L) {
            message = new OpeningPriceMessage();
        } else if (templateId == 16L) {
            message = new TheoreticalOpeningPriceMessage();
        } else if (templateId == 17L) {
            message = new ClosingPriceMessage();
        } else if (templateId == 19L) {
            message = new AuctionImbalanceMessage();
        } else if (templateId == 20L) {
            message = new DeprecatedPriceBandMessage();
        } else if (templateId == 21L) {
            message = new QuantityBandMessage();
        } else if (templateId == 22L) {
            message = new PriceBandMessage();
        } else if (templateId == 24L) {
            message = new HighPriceMessage();
        } else if (templateId == 25L) {
            message = new LowPriceMessage();
        } else if (templateId == 27L) {
            message = new LastTradePriceMessage();
        } else if (templateId == 28L) {
            message = new SettlementPriceMessage();
        } else if (templateId == 29L) {
            message = new OpenInterestMessage();
        } else if (templateId == 30L) {
            message = new SnapshotFullRefreshHeaderMessage();
        } else if (templateId == 50L) {
            message = new OrderMboMessage();
        } else if (templateId == 51L) {
            message = new DeleteOrderMboMessage();
        } else if (templateId == 52L) {
            message = new MassDeleteOrdersMboMessage();
        } else if (templateId == 53L) {
            message = new TradeMessage();
        } else if (templateId == 54L) {
            message = new ForwardTradeMessage();
        } else if (templateId == 55L) {
            message = new ExecutionSummaryMessage();
        } else if (templateId == 56L) {
            message = new ExecutionStatisticsMessage();
        } else if (templateId == 57L) {
            message = new TradeBustMessage();
        } else if (templateId == 71L) {
            message = new SnapshotFullRefreshOrdersMboMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
