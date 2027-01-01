package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.dispatch;

import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.DoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.DoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.LastSaleMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SeriesUpdateMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SystemStateMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SystemTimeMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatBidMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatOfferMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatBidMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatOfferMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TradeCancelMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.types.Message;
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

    private final TopOfMarketBestBidOrOfferCompactFormatBidMessage topOfMarketBestBidOrOfferCompactFormatBidMessage = new TopOfMarketBestBidOrOfferCompactFormatBidMessage();

    private final TopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage topOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage = new TopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage();

    private final TopOfMarketBestBidOrOfferCompactFormatOfferMessage topOfMarketBestBidOrOfferCompactFormatOfferMessage = new TopOfMarketBestBidOrOfferCompactFormatOfferMessage();

    private final TopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage topOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage = new TopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage();

    private final TopOfMarketBestBidOrOfferWideFormatBidMessage topOfMarketBestBidOrOfferWideFormatBidMessage = new TopOfMarketBestBidOrOfferWideFormatBidMessage();

    private final TopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage topOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage = new TopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage();

    private final TopOfMarketBestBidOrOfferWideFormatOfferMessage topOfMarketBestBidOrOfferWideFormatOfferMessage = new TopOfMarketBestBidOrOfferWideFormatOfferMessage();

    private final TopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage topOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage = new TopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage();

    private final DoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage doubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage = new DoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage();

    private final DoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage doubleSidedTopOfMarketBestBidOrOfferWideFormatMessage = new DoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage();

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
     * @throws omi.flyweights.miax.pearloptions.topofmarket.mach.v1_2_a.types.DecodeException when the bytes are too few for the message selected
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
                topOfMarketBestBidOrOfferCompactFormatBidMessage.wrap(buffer, offset, end);
                return topOfMarketBestBidOrOfferCompactFormatBidMessage;
            case 'h':
                topOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage.wrap(buffer, offset, end);
                return topOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage;
            case 'O':
                topOfMarketBestBidOrOfferCompactFormatOfferMessage.wrap(buffer, offset, end);
                return topOfMarketBestBidOrOfferCompactFormatOfferMessage;
            case 'i':
                topOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage.wrap(buffer, offset, end);
                return topOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage;
            case 'W':
                topOfMarketBestBidOrOfferWideFormatBidMessage.wrap(buffer, offset, end);
                return topOfMarketBestBidOrOfferWideFormatBidMessage;
            case 'j':
                topOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage.wrap(buffer, offset, end);
                return topOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage;
            case 'A':
                topOfMarketBestBidOrOfferWideFormatOfferMessage.wrap(buffer, offset, end);
                return topOfMarketBestBidOrOfferWideFormatOfferMessage;
            case 'k':
                topOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage.wrap(buffer, offset, end);
                return topOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage;
            case 'd':
                doubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage.wrap(buffer, offset, end);
                return doubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage;
            case 'D':
                doubleSidedTopOfMarketBestBidOrOfferWideFormatMessage.wrap(buffer, offset, end);
                return doubleSidedTopOfMarketBestBidOrOfferWideFormatMessage;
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
