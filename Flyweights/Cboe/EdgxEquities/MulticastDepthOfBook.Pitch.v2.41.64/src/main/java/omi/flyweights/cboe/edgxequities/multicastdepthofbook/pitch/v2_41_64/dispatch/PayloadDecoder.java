package omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.dispatch;

import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqAddOrderExpandedMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqAddOrderLongMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqAddOrderShortMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqAuctionSummaryMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqAuctionUpdateMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqDeleteOrderMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqEndOfSession;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqModifyOrderLongMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqModifyOrderShortMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqOrderExecutedAtPriceSizeMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqOrderExecutedMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqReduceSizeLongMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqReduceSizeShortMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqRetailPriceImprovementMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqTimeMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqTradeBreakMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqTradeExpandedMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqTradeLongMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqTradeShortMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqTradingStatusMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application.EqUnitClearMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final EqTimeMessage eqTimeMessage = new EqTimeMessage();

    private final EqUnitClearMessage eqUnitClearMessage = new EqUnitClearMessage();

    private final EqAddOrderLongMessage eqAddOrderLongMessage = new EqAddOrderLongMessage();

    private final EqAddOrderShortMessage eqAddOrderShortMessage = new EqAddOrderShortMessage();

    private final EqAddOrderExpandedMessage eqAddOrderExpandedMessage = new EqAddOrderExpandedMessage();

    private final EqOrderExecutedMessage eqOrderExecutedMessage = new EqOrderExecutedMessage();

    private final EqOrderExecutedAtPriceSizeMessage eqOrderExecutedAtPriceSizeMessage = new EqOrderExecutedAtPriceSizeMessage();

    private final EqReduceSizeLongMessage eqReduceSizeLongMessage = new EqReduceSizeLongMessage();

    private final EqReduceSizeShortMessage eqReduceSizeShortMessage = new EqReduceSizeShortMessage();

    private final EqModifyOrderLongMessage eqModifyOrderLongMessage = new EqModifyOrderLongMessage();

    private final EqModifyOrderShortMessage eqModifyOrderShortMessage = new EqModifyOrderShortMessage();

    private final EqDeleteOrderMessage eqDeleteOrderMessage = new EqDeleteOrderMessage();

    private final EqTradeLongMessage eqTradeLongMessage = new EqTradeLongMessage();

    private final EqTradeShortMessage eqTradeShortMessage = new EqTradeShortMessage();

    private final EqTradeExpandedMessage eqTradeExpandedMessage = new EqTradeExpandedMessage();

    private final EqTradeBreakMessage eqTradeBreakMessage = new EqTradeBreakMessage();

    private final EqEndOfSession eqEndOfSession = new EqEndOfSession();

    private final EqTradingStatusMessage eqTradingStatusMessage = new EqTradingStatusMessage();

    private final EqAuctionUpdateMessage eqAuctionUpdateMessage = new EqAuctionUpdateMessage();

    private final EqAuctionSummaryMessage eqAuctionSummaryMessage = new EqAuctionSummaryMessage();

    private final EqRetailPriceImprovementMessage eqRetailPriceImprovementMessage = new EqRetailPriceImprovementMessage();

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
     * @throws omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 32L) {
            eqTimeMessage.wrap(buffer, offset, end);
            return eqTimeMessage;
        }
        if (messageType == 151L) {
            eqUnitClearMessage.wrap(buffer, offset, end);
            return eqUnitClearMessage;
        }
        if (messageType == 33L) {
            eqAddOrderLongMessage.wrap(buffer, offset, end);
            return eqAddOrderLongMessage;
        }
        if (messageType == 34L) {
            eqAddOrderShortMessage.wrap(buffer, offset, end);
            return eqAddOrderShortMessage;
        }
        if (messageType == 47L) {
            eqAddOrderExpandedMessage.wrap(buffer, offset, end);
            return eqAddOrderExpandedMessage;
        }
        if (messageType == 35L) {
            eqOrderExecutedMessage.wrap(buffer, offset, end);
            return eqOrderExecutedMessage;
        }
        if (messageType == 36L) {
            eqOrderExecutedAtPriceSizeMessage.wrap(buffer, offset, end);
            return eqOrderExecutedAtPriceSizeMessage;
        }
        if (messageType == 37L) {
            eqReduceSizeLongMessage.wrap(buffer, offset, end);
            return eqReduceSizeLongMessage;
        }
        if (messageType == 38L) {
            eqReduceSizeShortMessage.wrap(buffer, offset, end);
            return eqReduceSizeShortMessage;
        }
        if (messageType == 39L) {
            eqModifyOrderLongMessage.wrap(buffer, offset, end);
            return eqModifyOrderLongMessage;
        }
        if (messageType == 40L) {
            eqModifyOrderShortMessage.wrap(buffer, offset, end);
            return eqModifyOrderShortMessage;
        }
        if (messageType == 41L) {
            eqDeleteOrderMessage.wrap(buffer, offset, end);
            return eqDeleteOrderMessage;
        }
        if (messageType == 42L) {
            eqTradeLongMessage.wrap(buffer, offset, end);
            return eqTradeLongMessage;
        }
        if (messageType == 43L) {
            eqTradeShortMessage.wrap(buffer, offset, end);
            return eqTradeShortMessage;
        }
        if (messageType == 48L) {
            eqTradeExpandedMessage.wrap(buffer, offset, end);
            return eqTradeExpandedMessage;
        }
        if (messageType == 44L) {
            eqTradeBreakMessage.wrap(buffer, offset, end);
            return eqTradeBreakMessage;
        }
        if (messageType == 45L) {
            eqEndOfSession.wrap(buffer, offset, end);
            return eqEndOfSession;
        }
        if (messageType == 49L) {
            eqTradingStatusMessage.wrap(buffer, offset, end);
            return eqTradingStatusMessage;
        }
        if (messageType == 149L) {
            eqAuctionUpdateMessage.wrap(buffer, offset, end);
            return eqAuctionUpdateMessage;
        }
        if (messageType == 150L) {
            eqAuctionSummaryMessage.wrap(buffer, offset, end);
            return eqAuctionSummaryMessage;
        }
        if (messageType == 152L) {
            eqRetailPriceImprovementMessage.wrap(buffer, offset, end);
            return eqRetailPriceImprovementMessage;
        }
        return null;
    }
}
