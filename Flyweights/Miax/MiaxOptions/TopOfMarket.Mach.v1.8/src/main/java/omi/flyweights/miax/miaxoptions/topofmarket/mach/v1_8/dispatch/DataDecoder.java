package omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.dispatch;

import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.DoubleSidedTopOfMarketCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.DoubleSidedTopOfMarketWideMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.LastSaleMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.SeriesUpdateMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.SystemStateMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.SystemTimeMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.TopOfMarketBidCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.TopOfMarketBidWideMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.TopOfMarketOfferCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.TopOfMarketOfferWideMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.TradeCancelMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class DataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SeriesUpdateMessage seriesUpdateMessage = new SeriesUpdateMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final TopOfMarketBidCompactMessage topOfMarketBidCompactMessage = new TopOfMarketBidCompactMessage();

    private final TopOfMarketOfferCompactMessage topOfMarketOfferCompactMessage = new TopOfMarketOfferCompactMessage();

    private final TopOfMarketBidWideMessage topOfMarketBidWideMessage = new TopOfMarketBidWideMessage();

    private final TopOfMarketOfferWideMessage topOfMarketOfferWideMessage = new TopOfMarketOfferWideMessage();

    private final DoubleSidedTopOfMarketCompactMessage doubleSidedTopOfMarketCompactMessage = new DoubleSidedTopOfMarketCompactMessage();

    private final DoubleSidedTopOfMarketWideMessage doubleSidedTopOfMarketWideMessage = new DoubleSidedTopOfMarketWideMessage();

    private final LastSaleMessage lastSaleMessage = new LastSaleMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final UnderlyingTradingStatusNotificationMessage underlyingTradingStatusNotificationMessage = new UnderlyingTradingStatusNotificationMessage();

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
     * @throws omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case '1':
                systemTimeMessage.wrap(buffer, offset, end);
                return systemTimeMessage;
            case 'P':
                seriesUpdateMessage.wrap(buffer, offset, end);
                return seriesUpdateMessage;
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
                topOfMarketBidWideMessage.wrap(buffer, offset, end);
                return topOfMarketBidWideMessage;
            case 'A':
                topOfMarketOfferWideMessage.wrap(buffer, offset, end);
                return topOfMarketOfferWideMessage;
            case 'd':
                doubleSidedTopOfMarketCompactMessage.wrap(buffer, offset, end);
                return doubleSidedTopOfMarketCompactMessage;
            case 'D':
                doubleSidedTopOfMarketWideMessage.wrap(buffer, offset, end);
                return doubleSidedTopOfMarketWideMessage;
            case 'T':
                lastSaleMessage.wrap(buffer, offset, end);
                return lastSaleMessage;
            case 'X':
                tradeCancelMessage.wrap(buffer, offset, end);
                return tradeCancelMessage;
            case 'H':
                underlyingTradingStatusNotificationMessage.wrap(buffer, offset, end);
                return underlyingTradingStatusNotificationMessage;
            default:
                return null;
        }
    }
}
