package omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.dispatch;

import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxAddOrderExpandedMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxAddOrderLongMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxAddOrderShortMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxAuctionCancelMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxAuctionNotificationMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxAuctionSummaryMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxAuctionTradeMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxConstituentSymbolMappingMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxDeleteOrderMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxEndOfSession;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxModifyOrderLongMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxModifyOrderShortMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxOptionsAuctionUpdateMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxOrderExecutedAtPriceSizeMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxOrderExecutedMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxReduceSizeLongMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxReduceSizeShortMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxSoqStrikeRangeUpdateMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxSymbolMappingMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTimeMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTimeReferenceMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTradeBreakMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTradeExpandedMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTradeLongMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTradeShortMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTradingStatusMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTransactionBeginMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxTransactionEndMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxUnitClearMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.messages.application.OxWidthUpdateMessage;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final OxTimeReferenceMessage oxTimeReferenceMessage = new OxTimeReferenceMessage();

    private final OxTimeMessage oxTimeMessage = new OxTimeMessage();

    private final OxUnitClearMessage oxUnitClearMessage = new OxUnitClearMessage();

    private final OxTransactionBeginMessage oxTransactionBeginMessage = new OxTransactionBeginMessage();

    private final OxTransactionEndMessage oxTransactionEndMessage = new OxTransactionEndMessage();

    private final OxAddOrderLongMessage oxAddOrderLongMessage = new OxAddOrderLongMessage();

    private final OxAddOrderShortMessage oxAddOrderShortMessage = new OxAddOrderShortMessage();

    private final OxAddOrderExpandedMessage oxAddOrderExpandedMessage = new OxAddOrderExpandedMessage();

    private final OxOrderExecutedMessage oxOrderExecutedMessage = new OxOrderExecutedMessage();

    private final OxOrderExecutedAtPriceSizeMessage oxOrderExecutedAtPriceSizeMessage = new OxOrderExecutedAtPriceSizeMessage();

    private final OxReduceSizeLongMessage oxReduceSizeLongMessage = new OxReduceSizeLongMessage();

    private final OxReduceSizeShortMessage oxReduceSizeShortMessage = new OxReduceSizeShortMessage();

    private final OxModifyOrderLongMessage oxModifyOrderLongMessage = new OxModifyOrderLongMessage();

    private final OxModifyOrderShortMessage oxModifyOrderShortMessage = new OxModifyOrderShortMessage();

    private final OxDeleteOrderMessage oxDeleteOrderMessage = new OxDeleteOrderMessage();

    private final OxTradeLongMessage oxTradeLongMessage = new OxTradeLongMessage();

    private final OxTradeShortMessage oxTradeShortMessage = new OxTradeShortMessage();

    private final OxTradeExpandedMessage oxTradeExpandedMessage = new OxTradeExpandedMessage();

    private final OxTradeBreakMessage oxTradeBreakMessage = new OxTradeBreakMessage();

    private final OxEndOfSession oxEndOfSession = new OxEndOfSession();

    private final OxSymbolMappingMessage oxSymbolMappingMessage = new OxSymbolMappingMessage();

    private final OxTradingStatusMessage oxTradingStatusMessage = new OxTradingStatusMessage();

    private final OxWidthUpdateMessage oxWidthUpdateMessage = new OxWidthUpdateMessage();

    private final OxOptionsAuctionUpdateMessage oxOptionsAuctionUpdateMessage = new OxOptionsAuctionUpdateMessage();

    private final OxAuctionSummaryMessage oxAuctionSummaryMessage = new OxAuctionSummaryMessage();

    private final OxAuctionNotificationMessage oxAuctionNotificationMessage = new OxAuctionNotificationMessage();

    private final OxAuctionCancelMessage oxAuctionCancelMessage = new OxAuctionCancelMessage();

    private final OxAuctionTradeMessage oxAuctionTradeMessage = new OxAuctionTradeMessage();

    private final OxSoqStrikeRangeUpdateMessage oxSoqStrikeRangeUpdateMessage = new OxSoqStrikeRangeUpdateMessage();

    private final OxConstituentSymbolMappingMessage oxConstituentSymbolMappingMessage = new OxConstituentSymbolMappingMessage();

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
     * @throws omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 177L) {
            oxTimeReferenceMessage.wrap(buffer, offset, end);
            return oxTimeReferenceMessage;
        }
        if (messageType == 32L) {
            oxTimeMessage.wrap(buffer, offset, end);
            return oxTimeMessage;
        }
        if (messageType == 151L) {
            oxUnitClearMessage.wrap(buffer, offset, end);
            return oxUnitClearMessage;
        }
        if (messageType == 188L) {
            oxTransactionBeginMessage.wrap(buffer, offset, end);
            return oxTransactionBeginMessage;
        }
        if (messageType == 189L) {
            oxTransactionEndMessage.wrap(buffer, offset, end);
            return oxTransactionEndMessage;
        }
        if (messageType == 33L) {
            oxAddOrderLongMessage.wrap(buffer, offset, end);
            return oxAddOrderLongMessage;
        }
        if (messageType == 34L) {
            oxAddOrderShortMessage.wrap(buffer, offset, end);
            return oxAddOrderShortMessage;
        }
        if (messageType == 47L) {
            oxAddOrderExpandedMessage.wrap(buffer, offset, end);
            return oxAddOrderExpandedMessage;
        }
        if (messageType == 35L) {
            oxOrderExecutedMessage.wrap(buffer, offset, end);
            return oxOrderExecutedMessage;
        }
        if (messageType == 36L) {
            oxOrderExecutedAtPriceSizeMessage.wrap(buffer, offset, end);
            return oxOrderExecutedAtPriceSizeMessage;
        }
        if (messageType == 37L) {
            oxReduceSizeLongMessage.wrap(buffer, offset, end);
            return oxReduceSizeLongMessage;
        }
        if (messageType == 38L) {
            oxReduceSizeShortMessage.wrap(buffer, offset, end);
            return oxReduceSizeShortMessage;
        }
        if (messageType == 39L) {
            oxModifyOrderLongMessage.wrap(buffer, offset, end);
            return oxModifyOrderLongMessage;
        }
        if (messageType == 40L) {
            oxModifyOrderShortMessage.wrap(buffer, offset, end);
            return oxModifyOrderShortMessage;
        }
        if (messageType == 41L) {
            oxDeleteOrderMessage.wrap(buffer, offset, end);
            return oxDeleteOrderMessage;
        }
        if (messageType == 42L) {
            oxTradeLongMessage.wrap(buffer, offset, end);
            return oxTradeLongMessage;
        }
        if (messageType == 43L) {
            oxTradeShortMessage.wrap(buffer, offset, end);
            return oxTradeShortMessage;
        }
        if (messageType == 48L) {
            oxTradeExpandedMessage.wrap(buffer, offset, end);
            return oxTradeExpandedMessage;
        }
        if (messageType == 44L) {
            oxTradeBreakMessage.wrap(buffer, offset, end);
            return oxTradeBreakMessage;
        }
        if (messageType == 45L) {
            oxEndOfSession.wrap(buffer, offset, end);
            return oxEndOfSession;
        }
        if (messageType == 46L) {
            oxSymbolMappingMessage.wrap(buffer, offset, end);
            return oxSymbolMappingMessage;
        }
        if (messageType == 49L) {
            oxTradingStatusMessage.wrap(buffer, offset, end);
            return oxTradingStatusMessage;
        }
        if (messageType == 210L) {
            oxWidthUpdateMessage.wrap(buffer, offset, end);
            return oxWidthUpdateMessage;
        }
        if (messageType == 209L) {
            oxOptionsAuctionUpdateMessage.wrap(buffer, offset, end);
            return oxOptionsAuctionUpdateMessage;
        }
        if (messageType == 150L) {
            oxAuctionSummaryMessage.wrap(buffer, offset, end);
            return oxAuctionSummaryMessage;
        }
        if (messageType == 173L) {
            oxAuctionNotificationMessage.wrap(buffer, offset, end);
            return oxAuctionNotificationMessage;
        }
        if (messageType == 174L) {
            oxAuctionCancelMessage.wrap(buffer, offset, end);
            return oxAuctionCancelMessage;
        }
        if (messageType == 175L) {
            oxAuctionTradeMessage.wrap(buffer, offset, end);
            return oxAuctionTradeMessage;
        }
        if (messageType == 157L) {
            oxSoqStrikeRangeUpdateMessage.wrap(buffer, offset, end);
            return oxSoqStrikeRangeUpdateMessage;
        }
        if (messageType == 158L) {
            oxConstituentSymbolMappingMessage.wrap(buffer, offset, end);
            return oxConstituentSymbolMappingMessage;
        }
        return null;
    }
}
