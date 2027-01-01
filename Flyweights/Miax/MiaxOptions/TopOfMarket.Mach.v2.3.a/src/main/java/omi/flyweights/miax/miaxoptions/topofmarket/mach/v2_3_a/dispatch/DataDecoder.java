package omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.dispatch;

import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.LastSaleMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SimpleDoubleSidedTopOfMarketCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SimpleDoubleSidedTopOfMarketWideMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SimpleSeriesUpdateMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SimpleTopOfMarketBidCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SimpleTopOfMarketBidWideMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SimpleTopOfMarketOfferCompactMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SimpleTopOfMarketOfferWideMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SystemStateMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.SystemTimeMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.TradeCancelMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class DataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SimpleSeriesUpdateMessage simpleSeriesUpdateMessage = new SimpleSeriesUpdateMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final SimpleTopOfMarketBidCompactMessage simpleTopOfMarketBidCompactMessage = new SimpleTopOfMarketBidCompactMessage();

    private final SimpleTopOfMarketOfferCompactMessage simpleTopOfMarketOfferCompactMessage = new SimpleTopOfMarketOfferCompactMessage();

    private final SimpleTopOfMarketBidWideMessage simpleTopOfMarketBidWideMessage = new SimpleTopOfMarketBidWideMessage();

    private final SimpleTopOfMarketOfferWideMessage simpleTopOfMarketOfferWideMessage = new SimpleTopOfMarketOfferWideMessage();

    private final SimpleDoubleSidedTopOfMarketCompactMessage simpleDoubleSidedTopOfMarketCompactMessage = new SimpleDoubleSidedTopOfMarketCompactMessage();

    private final SimpleDoubleSidedTopOfMarketWideMessage simpleDoubleSidedTopOfMarketWideMessage = new SimpleDoubleSidedTopOfMarketWideMessage();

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
     * @throws omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case '1':
                systemTimeMessage.wrap(buffer, offset, end);
                return systemTimeMessage;
            case 'P':
                simpleSeriesUpdateMessage.wrap(buffer, offset, end);
                return simpleSeriesUpdateMessage;
            case 'S':
                systemStateMessage.wrap(buffer, offset, end);
                return systemStateMessage;
            case 'B':
                simpleTopOfMarketBidCompactMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBidCompactMessage;
            case 'O':
                simpleTopOfMarketOfferCompactMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketOfferCompactMessage;
            case 'W':
                simpleTopOfMarketBidWideMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBidWideMessage;
            case 'A':
                simpleTopOfMarketOfferWideMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketOfferWideMessage;
            case 'd':
                simpleDoubleSidedTopOfMarketCompactMessage.wrap(buffer, offset, end);
                return simpleDoubleSidedTopOfMarketCompactMessage;
            case 'D':
                simpleDoubleSidedTopOfMarketWideMessage.wrap(buffer, offset, end);
                return simpleDoubleSidedTopOfMarketWideMessage;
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
