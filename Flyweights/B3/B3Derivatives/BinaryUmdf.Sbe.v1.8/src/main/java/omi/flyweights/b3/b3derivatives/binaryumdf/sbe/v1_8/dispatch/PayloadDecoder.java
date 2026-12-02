package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.dispatch;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.AuctionImbalance19Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ChannelReset11Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ClosingPrice17Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.DeleteOrderMbO51Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.EmptyBookMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ExecutionStatistics56Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ExecutionSummary55Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.ForwardTrade54Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.HighPrice24Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.LastTradePrice27Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.LowPrice25Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.MassDeleteOrdersMbO52Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OpenInterest29Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OpeningPrice15Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.OrderMbO50Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.PriceBand20Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.PriceBand22Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.QuantityBand21Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SecurityGroupPhase10Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SecurityStatus3Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SequenceMessage;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SettlementPrice28Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.SnapshotFullRefreshHeader30Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.TheoreticalOpeningPrice16Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.Trade53Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application.TradeBust57Message;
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

    private final ChannelReset11Message channelReset11Message = new ChannelReset11Message();

    private final SecurityStatus3Message securityStatus3Message = new SecurityStatus3Message();

    private final SecurityGroupPhase10Message securityGroupPhase10Message = new SecurityGroupPhase10Message();

    private final OpeningPrice15Message openingPrice15Message = new OpeningPrice15Message();

    private final TheoreticalOpeningPrice16Message theoreticalOpeningPrice16Message = new TheoreticalOpeningPrice16Message();

    private final ClosingPrice17Message closingPrice17Message = new ClosingPrice17Message();

    private final AuctionImbalance19Message auctionImbalance19Message = new AuctionImbalance19Message();

    private final PriceBand20Message priceBand20Message = new PriceBand20Message();

    private final QuantityBand21Message quantityBand21Message = new QuantityBand21Message();

    private final PriceBand22Message priceBand22Message = new PriceBand22Message();

    private final HighPrice24Message highPrice24Message = new HighPrice24Message();

    private final LowPrice25Message lowPrice25Message = new LowPrice25Message();

    private final LastTradePrice27Message lastTradePrice27Message = new LastTradePrice27Message();

    private final SettlementPrice28Message settlementPrice28Message = new SettlementPrice28Message();

    private final OpenInterest29Message openInterest29Message = new OpenInterest29Message();

    private final SnapshotFullRefreshHeader30Message snapshotFullRefreshHeader30Message = new SnapshotFullRefreshHeader30Message();

    private final OrderMbO50Message orderMbO50Message = new OrderMbO50Message();

    private final DeleteOrderMbO51Message deleteOrderMbO51Message = new DeleteOrderMbO51Message();

    private final MassDeleteOrdersMbO52Message massDeleteOrdersMbO52Message = new MassDeleteOrdersMbO52Message();

    private final Trade53Message trade53Message = new Trade53Message();

    private final ForwardTrade54Message forwardTrade54Message = new ForwardTrade54Message();

    private final ExecutionSummary55Message executionSummary55Message = new ExecutionSummary55Message();

    private final ExecutionStatistics56Message executionStatistics56Message = new ExecutionStatistics56Message();

    private final TradeBust57Message tradeBust57Message = new TradeBust57Message();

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
            channelReset11Message.wrap(buffer, offset, end);
            return channelReset11Message;
        }
        if (templateId == 3L) {
            securityStatus3Message.wrap(buffer, offset, end);
            return securityStatus3Message;
        }
        if (templateId == 10L) {
            securityGroupPhase10Message.wrap(buffer, offset, end);
            return securityGroupPhase10Message;
        }
        if (templateId == 15L) {
            openingPrice15Message.wrap(buffer, offset, end);
            return openingPrice15Message;
        }
        if (templateId == 16L) {
            theoreticalOpeningPrice16Message.wrap(buffer, offset, end);
            return theoreticalOpeningPrice16Message;
        }
        if (templateId == 17L) {
            closingPrice17Message.wrap(buffer, offset, end);
            return closingPrice17Message;
        }
        if (templateId == 19L) {
            auctionImbalance19Message.wrap(buffer, offset, end);
            return auctionImbalance19Message;
        }
        if (templateId == 20L) {
            priceBand20Message.wrap(buffer, offset, end);
            return priceBand20Message;
        }
        if (templateId == 21L) {
            quantityBand21Message.wrap(buffer, offset, end);
            return quantityBand21Message;
        }
        if (templateId == 22L) {
            priceBand22Message.wrap(buffer, offset, end);
            return priceBand22Message;
        }
        if (templateId == 24L) {
            highPrice24Message.wrap(buffer, offset, end);
            return highPrice24Message;
        }
        if (templateId == 25L) {
            lowPrice25Message.wrap(buffer, offset, end);
            return lowPrice25Message;
        }
        if (templateId == 27L) {
            lastTradePrice27Message.wrap(buffer, offset, end);
            return lastTradePrice27Message;
        }
        if (templateId == 28L) {
            settlementPrice28Message.wrap(buffer, offset, end);
            return settlementPrice28Message;
        }
        if (templateId == 29L) {
            openInterest29Message.wrap(buffer, offset, end);
            return openInterest29Message;
        }
        if (templateId == 30L) {
            snapshotFullRefreshHeader30Message.wrap(buffer, offset, end);
            return snapshotFullRefreshHeader30Message;
        }
        if (templateId == 50L) {
            orderMbO50Message.wrap(buffer, offset, end);
            return orderMbO50Message;
        }
        if (templateId == 51L) {
            deleteOrderMbO51Message.wrap(buffer, offset, end);
            return deleteOrderMbO51Message;
        }
        if (templateId == 52L) {
            massDeleteOrdersMbO52Message.wrap(buffer, offset, end);
            return massDeleteOrdersMbO52Message;
        }
        if (templateId == 53L) {
            trade53Message.wrap(buffer, offset, end);
            return trade53Message;
        }
        if (templateId == 54L) {
            forwardTrade54Message.wrap(buffer, offset, end);
            return forwardTrade54Message;
        }
        if (templateId == 55L) {
            executionSummary55Message.wrap(buffer, offset, end);
            return executionSummary55Message;
        }
        if (templateId == 56L) {
            executionStatistics56Message.wrap(buffer, offset, end);
            return executionStatistics56Message;
        }
        if (templateId == 57L) {
            tradeBust57Message.wrap(buffer, offset, end);
            return tradeBust57Message;
        }
        return null;
    }
}
