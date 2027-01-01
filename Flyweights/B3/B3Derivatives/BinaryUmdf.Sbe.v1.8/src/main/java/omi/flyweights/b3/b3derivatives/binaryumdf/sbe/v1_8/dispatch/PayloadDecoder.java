package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.dispatch;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.AuctionImbalanceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ChannelResetMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ClosingPriceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.DeleteOrderMboMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.DeprecatedPriceBandMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.DeprecatedSecurityDefinitionMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.EmptyBookMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ExecutionStatisticsMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ExecutionSummaryMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ForwardTradeMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.HighPriceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.LastTradePriceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.LowPriceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.MassDeleteOrdersMboMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.NewsMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OpenInterestMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OpeningPriceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OrderMboMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.PriceBandMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.QuantityBandMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SecurityDefinitionMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SecurityGroupPhaseMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SecurityStatusMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SequenceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SettlementPriceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SnapshotFullRefreshHeaderMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SnapshotFullRefreshOrdersMboMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.TheoreticalOpeningPriceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.TradeBustMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.TradeMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceMessage sequenceMessage = new SequenceMessage();

    private final EmptyBookMessage emptyBookMessage = new EmptyBookMessage();

    private final ChannelResetMessage channelResetMessage = new ChannelResetMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final SecurityGroupPhaseMessage securityGroupPhaseMessage = new SecurityGroupPhaseMessage();

    private final DeprecatedSecurityDefinitionMessage deprecatedSecurityDefinitionMessage = new DeprecatedSecurityDefinitionMessage();

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final NewsMessage newsMessage = new NewsMessage();

    private final OpeningPriceMessage openingPriceMessage = new OpeningPriceMessage();

    private final TheoreticalOpeningPriceMessage theoreticalOpeningPriceMessage = new TheoreticalOpeningPriceMessage();

    private final ClosingPriceMessage closingPriceMessage = new ClosingPriceMessage();

    private final AuctionImbalanceMessage auctionImbalanceMessage = new AuctionImbalanceMessage();

    private final DeprecatedPriceBandMessage deprecatedPriceBandMessage = new DeprecatedPriceBandMessage();

    private final QuantityBandMessage quantityBandMessage = new QuantityBandMessage();

    private final PriceBandMessage priceBandMessage = new PriceBandMessage();

    private final HighPriceMessage highPriceMessage = new HighPriceMessage();

    private final LowPriceMessage lowPriceMessage = new LowPriceMessage();

    private final LastTradePriceMessage lastTradePriceMessage = new LastTradePriceMessage();

    private final SettlementPriceMessage settlementPriceMessage = new SettlementPriceMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final SnapshotFullRefreshHeaderMessage snapshotFullRefreshHeaderMessage = new SnapshotFullRefreshHeaderMessage();

    private final OrderMboMessage orderMboMessage = new OrderMboMessage();

    private final DeleteOrderMboMessage deleteOrderMboMessage = new DeleteOrderMboMessage();

    private final MassDeleteOrdersMboMessage massDeleteOrdersMboMessage = new MassDeleteOrdersMboMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final ForwardTradeMessage forwardTradeMessage = new ForwardTradeMessage();

    private final ExecutionSummaryMessage executionSummaryMessage = new ExecutionSummaryMessage();

    private final ExecutionStatisticsMessage executionStatisticsMessage = new ExecutionStatisticsMessage();

    private final TradeBustMessage tradeBustMessage = new TradeBustMessage();

    private final SnapshotFullRefreshOrdersMboMessage snapshotFullRefreshOrdersMboMessage = new SnapshotFullRefreshOrdersMboMessage();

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
     * @throws omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 2L) {
            sequenceMessage.wrap(buffer, offset, end);
            return sequenceMessage;
        }
        if (templateId == 9L) {
            emptyBookMessage.wrap(buffer, offset, end);
            return emptyBookMessage;
        }
        if (templateId == 11L) {
            channelResetMessage.wrap(buffer, offset, end);
            return channelResetMessage;
        }
        if (templateId == 3L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (templateId == 10L) {
            securityGroupPhaseMessage.wrap(buffer, offset, end);
            return securityGroupPhaseMessage;
        }
        if (templateId == 4L) {
            deprecatedSecurityDefinitionMessage.wrap(buffer, offset, end);
            return deprecatedSecurityDefinitionMessage;
        }
        if (templateId == 12L) {
            securityDefinitionMessage.wrap(buffer, offset, end);
            return securityDefinitionMessage;
        }
        if (templateId == 5L) {
            newsMessage.wrap(buffer, offset, end);
            return newsMessage;
        }
        if (templateId == 15L) {
            openingPriceMessage.wrap(buffer, offset, end);
            return openingPriceMessage;
        }
        if (templateId == 16L) {
            theoreticalOpeningPriceMessage.wrap(buffer, offset, end);
            return theoreticalOpeningPriceMessage;
        }
        if (templateId == 17L) {
            closingPriceMessage.wrap(buffer, offset, end);
            return closingPriceMessage;
        }
        if (templateId == 19L) {
            auctionImbalanceMessage.wrap(buffer, offset, end);
            return auctionImbalanceMessage;
        }
        if (templateId == 20L) {
            deprecatedPriceBandMessage.wrap(buffer, offset, end);
            return deprecatedPriceBandMessage;
        }
        if (templateId == 21L) {
            quantityBandMessage.wrap(buffer, offset, end);
            return quantityBandMessage;
        }
        if (templateId == 22L) {
            priceBandMessage.wrap(buffer, offset, end);
            return priceBandMessage;
        }
        if (templateId == 24L) {
            highPriceMessage.wrap(buffer, offset, end);
            return highPriceMessage;
        }
        if (templateId == 25L) {
            lowPriceMessage.wrap(buffer, offset, end);
            return lowPriceMessage;
        }
        if (templateId == 27L) {
            lastTradePriceMessage.wrap(buffer, offset, end);
            return lastTradePriceMessage;
        }
        if (templateId == 28L) {
            settlementPriceMessage.wrap(buffer, offset, end);
            return settlementPriceMessage;
        }
        if (templateId == 29L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
        }
        if (templateId == 30L) {
            snapshotFullRefreshHeaderMessage.wrap(buffer, offset, end);
            return snapshotFullRefreshHeaderMessage;
        }
        if (templateId == 50L) {
            orderMboMessage.wrap(buffer, offset, end);
            return orderMboMessage;
        }
        if (templateId == 51L) {
            deleteOrderMboMessage.wrap(buffer, offset, end);
            return deleteOrderMboMessage;
        }
        if (templateId == 52L) {
            massDeleteOrdersMboMessage.wrap(buffer, offset, end);
            return massDeleteOrdersMboMessage;
        }
        if (templateId == 53L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (templateId == 54L) {
            forwardTradeMessage.wrap(buffer, offset, end);
            return forwardTradeMessage;
        }
        if (templateId == 55L) {
            executionSummaryMessage.wrap(buffer, offset, end);
            return executionSummaryMessage;
        }
        if (templateId == 56L) {
            executionStatisticsMessage.wrap(buffer, offset, end);
            return executionStatisticsMessage;
        }
        if (templateId == 57L) {
            tradeBustMessage.wrap(buffer, offset, end);
            return tradeBustMessage;
        }
        if (templateId == 71L) {
            snapshotFullRefreshOrdersMboMessage.wrap(buffer, offset, end);
            return snapshotFullRefreshOrdersMboMessage;
        }
        return null;
    }
}
