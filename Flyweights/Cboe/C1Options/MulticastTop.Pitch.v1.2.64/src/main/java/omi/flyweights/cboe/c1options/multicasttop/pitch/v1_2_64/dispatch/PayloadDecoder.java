package omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.dispatch;

import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.ConstituentSymbolMappingMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.OptionsAuctionUpdateMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.SingleSideUpdateExpandedLongMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.SingleSideUpdateExpandedShortMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.SoqStrikeRangeUpdateMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.SymbolMappingMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.TimeMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.TopTradeMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.TwoSideUpdateExpandedLongMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.TwoSideUpdateExpandedShortMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.UnitClearMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.messages.application.WidthUpdateMessage;
import omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final SymbolMappingMessage symbolMappingMessage = new SymbolMappingMessage();

    private final SingleSideUpdateExpandedShortMessage singleSideUpdateExpandedShortMessage = new SingleSideUpdateExpandedShortMessage();

    private final SingleSideUpdateExpandedLongMessage singleSideUpdateExpandedLongMessage = new SingleSideUpdateExpandedLongMessage();

    private final TwoSideUpdateExpandedShortMessage twoSideUpdateExpandedShortMessage = new TwoSideUpdateExpandedShortMessage();

    private final TwoSideUpdateExpandedLongMessage twoSideUpdateExpandedLongMessage = new TwoSideUpdateExpandedLongMessage();

    private final TopTradeMessage topTradeMessage = new TopTradeMessage();

    private final OptionsAuctionUpdateMessage optionsAuctionUpdateMessage = new OptionsAuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final WidthUpdateMessage widthUpdateMessage = new WidthUpdateMessage();

    private final EndOfSessionMessage endOfSessionMessage = new EndOfSessionMessage();

    private final SoqStrikeRangeUpdateMessage soqStrikeRangeUpdateMessage = new SoqStrikeRangeUpdateMessage();

    private final ConstituentSymbolMappingMessage constituentSymbolMappingMessage = new ConstituentSymbolMappingMessage();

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
     * @throws omi.flyweights.cboe.c1options.multicasttop.pitch.v1_2_64.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 177L) {
            timeReferenceMessage.wrap(buffer, offset, end);
            return timeReferenceMessage;
        }
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 151L) {
            unitClearMessage.wrap(buffer, offset, end);
            return unitClearMessage;
        }
        if (messageType == 46L) {
            symbolMappingMessage.wrap(buffer, offset, end);
            return symbolMappingMessage;
        }
        if (messageType == 212L) {
            singleSideUpdateExpandedShortMessage.wrap(buffer, offset, end);
            return singleSideUpdateExpandedShortMessage;
        }
        if (messageType == 213L) {
            singleSideUpdateExpandedLongMessage.wrap(buffer, offset, end);
            return singleSideUpdateExpandedLongMessage;
        }
        if (messageType == 214L) {
            twoSideUpdateExpandedShortMessage.wrap(buffer, offset, end);
            return twoSideUpdateExpandedShortMessage;
        }
        if (messageType == 215L) {
            twoSideUpdateExpandedLongMessage.wrap(buffer, offset, end);
            return twoSideUpdateExpandedLongMessage;
        }
        if (messageType == 184L) {
            topTradeMessage.wrap(buffer, offset, end);
            return topTradeMessage;
        }
        if (messageType == 209L) {
            optionsAuctionUpdateMessage.wrap(buffer, offset, end);
            return optionsAuctionUpdateMessage;
        }
        if (messageType == 150L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 210L) {
            widthUpdateMessage.wrap(buffer, offset, end);
            return widthUpdateMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        if (messageType == 157L) {
            soqStrikeRangeUpdateMessage.wrap(buffer, offset, end);
            return soqStrikeRangeUpdateMessage;
        }
        if (messageType == 158L) {
            constituentSymbolMappingMessage.wrap(buffer, offset, end);
            return constituentSymbolMappingMessage;
        }
        return null;
    }
}
