package omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.dispatch;

import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.DoubleSidedTopOfMarketCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.SeriesUpdate;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.SystemStateMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.SystemTimeMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.TopOfMarketBidCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.TopOfMarketOfferCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.TradeCancelMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.TradeMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.UnderlyingTradingStatusMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.WideDoubleSidedTopOfMarketMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.WideTopOfMarketBidMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.messages.application.WideTopOfMarketOfferMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class DataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SeriesUpdate seriesUpdate = new SeriesUpdate();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final TopOfMarketBidCompactMessage topOfMarketBidCompactMessage = new TopOfMarketBidCompactMessage();

    private final TopOfMarketOfferCompactMessage topOfMarketOfferCompactMessage = new TopOfMarketOfferCompactMessage();

    private final WideTopOfMarketBidMessage wideTopOfMarketBidMessage = new WideTopOfMarketBidMessage();

    private final WideTopOfMarketOfferMessage wideTopOfMarketOfferMessage = new WideTopOfMarketOfferMessage();

    private final DoubleSidedTopOfMarketCompactMessage doubleSidedTopOfMarketCompactMessage = new DoubleSidedTopOfMarketCompactMessage();

    private final WideDoubleSidedTopOfMarketMessage wideDoubleSidedTopOfMarketMessage = new WideDoubleSidedTopOfMarketMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final UnderlyingTradingStatusMessage underlyingTradingStatusMessage = new UnderlyingTradingStatusMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public DataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case '1':
                systemTimeMessage.wrap(buffer, offset, end);
                return systemTimeMessage;
            case 'P':
                seriesUpdate.wrap(buffer, offset, end);
                return seriesUpdate;
            case 'S':
                systemStateMessage.wrap(buffer, offset, end);
                return systemStateMessage;
            case 'B':
                topOfMarketBidCompactMessage.wrap(buffer, offset, end);
                return topOfMarketBidCompactMessage;
            case 'O':
                topOfMarketOfferCompactMessage.wrap(buffer, offset, end);
                return topOfMarketOfferCompactMessage;
            case 'W':
                wideTopOfMarketBidMessage.wrap(buffer, offset, end);
                return wideTopOfMarketBidMessage;
            case 'A':
                wideTopOfMarketOfferMessage.wrap(buffer, offset, end);
                return wideTopOfMarketOfferMessage;
            case 'd':
                doubleSidedTopOfMarketCompactMessage.wrap(buffer, offset, end);
                return doubleSidedTopOfMarketCompactMessage;
            case 'D':
                wideDoubleSidedTopOfMarketMessage.wrap(buffer, offset, end);
                return wideDoubleSidedTopOfMarketMessage;
            case 'T':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'X':
                tradeCancelMessage.wrap(buffer, offset, end);
                return tradeCancelMessage;
            case 'H':
                underlyingTradingStatusMessage.wrap(buffer, offset, end);
                return underlyingTradingStatusMessage;
            default:
                return null;
        }
    }
}
