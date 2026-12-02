package omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.dispatch;

import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.messages.application.CompactTopOfMarketBestBidAndOfferMessage;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.messages.application.LastSaleMessage;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.messages.application.SecurityTradingStatusNotificationMessage;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.messages.application.SymbolUpdateMessage;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.messages.application.SystemStateMessage;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.messages.application.SystemTimeMessage;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.messages.application.TradeCancelMessage;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.messages.application.WideTopOfMarketBestBidAndOfferMessage;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class DataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SymbolUpdateMessage symbolUpdateMessage = new SymbolUpdateMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final SecurityTradingStatusNotificationMessage securityTradingStatusNotificationMessage = new SecurityTradingStatusNotificationMessage();

    private final CompactTopOfMarketBestBidAndOfferMessage compactTopOfMarketBestBidAndOfferMessage = new CompactTopOfMarketBestBidAndOfferMessage();

    private final WideTopOfMarketBestBidAndOfferMessage wideTopOfMarketBestBidAndOfferMessage = new WideTopOfMarketBestBidAndOfferMessage();

    private final LastSaleMessage lastSaleMessage = new LastSaleMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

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
     * @throws omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 49L) {
            systemTimeMessage.wrap(buffer, offset, end);
            return systemTimeMessage;
        }
        if (messageType == 1L) {
            symbolUpdateMessage.wrap(buffer, offset, end);
            return symbolUpdateMessage;
        }
        if (messageType == 83L) {
            systemStateMessage.wrap(buffer, offset, end);
            return systemStateMessage;
        }
        if (messageType == 4L) {
            securityTradingStatusNotificationMessage.wrap(buffer, offset, end);
            return securityTradingStatusNotificationMessage;
        }
        if (messageType == 2L) {
            compactTopOfMarketBestBidAndOfferMessage.wrap(buffer, offset, end);
            return compactTopOfMarketBestBidAndOfferMessage;
        }
        if (messageType == 3L) {
            wideTopOfMarketBestBidAndOfferMessage.wrap(buffer, offset, end);
            return wideTopOfMarketBestBidAndOfferMessage;
        }
        if (messageType == 10L) {
            lastSaleMessage.wrap(buffer, offset, end);
            return lastSaleMessage;
        }
        if (messageType == 11L) {
            tradeCancelMessage.wrap(buffer, offset, end);
            return tradeCancelMessage;
        }
        return null;
    }
}
