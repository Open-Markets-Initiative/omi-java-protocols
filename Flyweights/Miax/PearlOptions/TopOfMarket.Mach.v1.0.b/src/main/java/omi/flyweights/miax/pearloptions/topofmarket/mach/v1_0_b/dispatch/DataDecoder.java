package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.dispatch;

import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.CompactDoubleSidedTopOfMarketMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.CompactTopOfMarketBestOfferMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.CompactTopOfMarketBidMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.LastSaleMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.SeriesUpdateMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.SystemStateMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.SystemTimeMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.TradeCancelMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.UnderlyingTradingStatusNotification;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.WideDoubleSidedTopOfMarketMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.WideTopOfMarketBestBidMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.messages.application.WideTopOfMarketBestOfferMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.types.Message;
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

    private final CompactTopOfMarketBidMessage compactTopOfMarketBidMessage = new CompactTopOfMarketBidMessage();

    private final CompactTopOfMarketBestOfferMessage compactTopOfMarketBestOfferMessage = new CompactTopOfMarketBestOfferMessage();

    private final WideTopOfMarketBestBidMessage wideTopOfMarketBestBidMessage = new WideTopOfMarketBestBidMessage();

    private final WideTopOfMarketBestOfferMessage wideTopOfMarketBestOfferMessage = new WideTopOfMarketBestOfferMessage();

    private final CompactDoubleSidedTopOfMarketMessage compactDoubleSidedTopOfMarketMessage = new CompactDoubleSidedTopOfMarketMessage();

    private final WideDoubleSidedTopOfMarketMessage wideDoubleSidedTopOfMarketMessage = new WideDoubleSidedTopOfMarketMessage();

    private final LastSaleMessage lastSaleMessage = new LastSaleMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final UnderlyingTradingStatusNotification underlyingTradingStatusNotification = new UnderlyingTradingStatusNotification();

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
     * @throws omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.types.DecodeException when the bytes are too few for the message selected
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
                compactTopOfMarketBidMessage.wrap(buffer, offset, end);
                return compactTopOfMarketBidMessage;
            case 'O':
                compactTopOfMarketBestOfferMessage.wrap(buffer, offset, end);
                return compactTopOfMarketBestOfferMessage;
            case 'W':
                wideTopOfMarketBestBidMessage.wrap(buffer, offset, end);
                return wideTopOfMarketBestBidMessage;
            case 'A':
                wideTopOfMarketBestOfferMessage.wrap(buffer, offset, end);
                return wideTopOfMarketBestOfferMessage;
            case 'd':
                compactDoubleSidedTopOfMarketMessage.wrap(buffer, offset, end);
                return compactDoubleSidedTopOfMarketMessage;
            case 'D':
                wideDoubleSidedTopOfMarketMessage.wrap(buffer, offset, end);
                return wideDoubleSidedTopOfMarketMessage;
            case 'T':
                lastSaleMessage.wrap(buffer, offset, end);
                return lastSaleMessage;
            case 'X':
                tradeCancelMessage.wrap(buffer, offset, end);
                return tradeCancelMessage;
            case 'H':
                underlyingTradingStatusNotification.wrap(buffer, offset, end);
                return underlyingTradingStatusNotification;
            default:
                return null;
        }
    }
}
