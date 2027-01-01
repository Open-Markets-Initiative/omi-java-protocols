package omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.dispatch;

import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.LastSaleMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferWideMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleSeriesUpdateMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleTopOfMarketBestBidOrOfferCompactBidMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleTopOfMarketBestBidOrOfferCompactOfferMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleTopOfMarketBestBidOrOfferWideBidMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleTopOfMarketBestBidOrOfferWideOfferMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SystemStateMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SystemTimeMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.TradeCancelMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ApplicationMessageDataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SimpleSeriesUpdateMessage simpleSeriesUpdateMessage = new SimpleSeriesUpdateMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final SimpleTopOfMarketBestBidOrOfferCompactBidMessage simpleTopOfMarketBestBidOrOfferCompactBidMessage = new SimpleTopOfMarketBestBidOrOfferCompactBidMessage();

    private final SimpleTopOfMarketBestBidOrOfferCompactOfferMessage simpleTopOfMarketBestBidOrOfferCompactOfferMessage = new SimpleTopOfMarketBestBidOrOfferCompactOfferMessage();

    private final SimpleTopOfMarketBestBidOrOfferWideBidMessage simpleTopOfMarketBestBidOrOfferWideBidMessage = new SimpleTopOfMarketBestBidOrOfferWideBidMessage();

    private final SimpleTopOfMarketBestBidOrOfferWideOfferMessage simpleTopOfMarketBestBidOrOfferWideOfferMessage = new SimpleTopOfMarketBestBidOrOfferWideOfferMessage();

    private final SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactMessage simpleDoubleSidedTopOfMarketBestBidOrOfferCompactMessage = new SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactMessage();

    private final SimpleDoubleSidedTopOfMarketBestBidOrOfferWideMessage simpleDoubleSidedTopOfMarketBestBidOrOfferWideMessage = new SimpleDoubleSidedTopOfMarketBestBidOrOfferWideMessage();

    private final LastSaleMessage lastSaleMessage = new LastSaleMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final UnderlyingTradingStatusNotificationMessage underlyingTradingStatusNotificationMessage = new UnderlyingTradingStatusNotificationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ApplicationMessageDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_1_b.types.DecodeException when the bytes are too few for the message selected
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
                simpleTopOfMarketBestBidOrOfferCompactBidMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferCompactBidMessage;
            case 'O':
                simpleTopOfMarketBestBidOrOfferCompactOfferMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferCompactOfferMessage;
            case 'W':
                simpleTopOfMarketBestBidOrOfferWideBidMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferWideBidMessage;
            case 'A':
                simpleTopOfMarketBestBidOrOfferWideOfferMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferWideOfferMessage;
            case 'd':
                simpleDoubleSidedTopOfMarketBestBidOrOfferCompactMessage.wrap(buffer, offset, end);
                return simpleDoubleSidedTopOfMarketBestBidOrOfferCompactMessage;
            case 'D':
                simpleDoubleSidedTopOfMarketBestBidOrOfferWideMessage.wrap(buffer, offset, end);
                return simpleDoubleSidedTopOfMarketBestBidOrOfferWideMessage;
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
