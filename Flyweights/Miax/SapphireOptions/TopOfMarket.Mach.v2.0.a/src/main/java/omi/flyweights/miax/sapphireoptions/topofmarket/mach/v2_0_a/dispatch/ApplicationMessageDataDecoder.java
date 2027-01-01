package omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.dispatch;

import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.LastSaleMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SeriesUpdateMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatBidMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatBidMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatOfferMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SystemStateMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SystemTimeMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.TradeCancelMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ApplicationMessageDataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SeriesUpdateMessage seriesUpdateMessage = new SeriesUpdateMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final SimpleTopOfMarketBestBidOrOfferCompactFormatBidMessage simpleTopOfMarketBestBidOrOfferCompactFormatBidMessage = new SimpleTopOfMarketBestBidOrOfferCompactFormatBidMessage();

    private final SimpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage simpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage = new SimpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage();

    private final SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage simpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage = new SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage();

    private final SimpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage simpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage = new SimpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage();

    private final SimpleTopOfMarketBestBidOrOfferWideFormatBidMessage simpleTopOfMarketBestBidOrOfferWideFormatBidMessage = new SimpleTopOfMarketBestBidOrOfferWideFormatBidMessage();

    private final SimpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage simpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage = new SimpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage();

    private final SimpleTopOfMarketBestBidOrOfferWideFormatOfferMessage simpleTopOfMarketBestBidOrOfferWideFormatOfferMessage = new SimpleTopOfMarketBestBidOrOfferWideFormatOfferMessage();

    private final SimpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage simpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage = new SimpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage();

    private final SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage simpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage = new SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage();

    private final SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage simpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage = new SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage();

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
     * @throws omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.DecodeException when the bytes are too few for the message selected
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
                simpleTopOfMarketBestBidOrOfferCompactFormatBidMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferCompactFormatBidMessage;
            case 'h':
                simpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage;
            case 'O':
                simpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage;
            case 'i':
                simpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage;
            case 'W':
                simpleTopOfMarketBestBidOrOfferWideFormatBidMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferWideFormatBidMessage;
            case 'j':
                simpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage;
            case 'A':
                simpleTopOfMarketBestBidOrOfferWideFormatOfferMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferWideFormatOfferMessage;
            case 'k':
                simpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage.wrap(buffer, offset, end);
                return simpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage;
            case 'd':
                simpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage.wrap(buffer, offset, end);
                return simpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage;
            case 'D':
                simpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage.wrap(buffer, offset, end);
                return simpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage;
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
