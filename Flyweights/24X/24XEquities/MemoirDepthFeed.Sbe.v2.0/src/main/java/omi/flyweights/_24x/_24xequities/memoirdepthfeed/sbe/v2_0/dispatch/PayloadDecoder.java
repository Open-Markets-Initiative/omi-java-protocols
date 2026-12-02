package omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.dispatch;

import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.AuctionStatusMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.AuctionTradeMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.BrokenAuctionTradeMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.BrokenTradeMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.ClearBookMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.CorrectedAuctionTradeMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.CorrectedTradeMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.InstrumentDirectoryMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.OrderAddedMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.OrderDeletedMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.OrderExecutedMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.OrderReducedMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.RegShoRestrictionMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.SecurityTradingStatusMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.SnapshotCompleteMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.TradeMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.messages.application.TradingSessionStatusMessage;
import omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final InstrumentDirectoryMessage instrumentDirectoryMessage = new InstrumentDirectoryMessage();

    private final RegShoRestrictionMessage regShoRestrictionMessage = new RegShoRestrictionMessage();

    private final SecurityTradingStatusMessage securityTradingStatusMessage = new SecurityTradingStatusMessage();

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final OrderAddedMessage orderAddedMessage = new OrderAddedMessage();

    private final OrderDeletedMessage orderDeletedMessage = new OrderDeletedMessage();

    private final OrderReducedMessage orderReducedMessage = new OrderReducedMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final CorrectedTradeMessage correctedTradeMessage = new CorrectedTradeMessage();

    private final ClearBookMessage clearBookMessage = new ClearBookMessage();

    private final AuctionStatusMessage auctionStatusMessage = new AuctionStatusMessage();

    private final AuctionTradeMessage auctionTradeMessage = new AuctionTradeMessage();

    private final BrokenAuctionTradeMessage brokenAuctionTradeMessage = new BrokenAuctionTradeMessage();

    private final CorrectedAuctionTradeMessage correctedAuctionTradeMessage = new CorrectedAuctionTradeMessage();

    private final SnapshotCompleteMessage snapshotCompleteMessage = new SnapshotCompleteMessage();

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
     * @throws omi.flyweights._24x._24xequities.memoirdepthfeed.sbe.v2_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            instrumentDirectoryMessage.wrap(buffer, offset, end);
            return instrumentDirectoryMessage;
        }
        if (templateId == 2L) {
            regShoRestrictionMessage.wrap(buffer, offset, end);
            return regShoRestrictionMessage;
        }
        if (templateId == 3L) {
            securityTradingStatusMessage.wrap(buffer, offset, end);
            return securityTradingStatusMessage;
        }
        if (templateId == 5L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (templateId == 10L) {
            orderAddedMessage.wrap(buffer, offset, end);
            return orderAddedMessage;
        }
        if (templateId == 11L) {
            orderDeletedMessage.wrap(buffer, offset, end);
            return orderDeletedMessage;
        }
        if (templateId == 12L) {
            orderReducedMessage.wrap(buffer, offset, end);
            return orderReducedMessage;
        }
        if (templateId == 13L) {
            orderExecutedMessage.wrap(buffer, offset, end);
            return orderExecutedMessage;
        }
        if (templateId == 14L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (templateId == 15L) {
            brokenTradeMessage.wrap(buffer, offset, end);
            return brokenTradeMessage;
        }
        if (templateId == 16L) {
            correctedTradeMessage.wrap(buffer, offset, end);
            return correctedTradeMessage;
        }
        if (templateId == 18L) {
            clearBookMessage.wrap(buffer, offset, end);
            return clearBookMessage;
        }
        if (templateId == 19L) {
            auctionStatusMessage.wrap(buffer, offset, end);
            return auctionStatusMessage;
        }
        if (templateId == 20L) {
            auctionTradeMessage.wrap(buffer, offset, end);
            return auctionTradeMessage;
        }
        if (templateId == 21L) {
            brokenAuctionTradeMessage.wrap(buffer, offset, end);
            return brokenAuctionTradeMessage;
        }
        if (templateId == 22L) {
            correctedAuctionTradeMessage.wrap(buffer, offset, end);
            return correctedAuctionTradeMessage;
        }
        if (templateId == 100L) {
            snapshotCompleteMessage.wrap(buffer, offset, end);
            return snapshotCompleteMessage;
        }
        return null;
    }
}
