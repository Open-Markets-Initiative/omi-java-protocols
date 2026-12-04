package omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.dispatch;

import java.util.Optional;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.LastSaleMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SeriesUpdateMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatBidMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatBidMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatOfferMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SimpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SystemStateMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.SystemTimeMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.TradeCancelMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;

/**
 * Selects the message a Data branch holds by its Message Type.
 */
public final class ApplicationMessageDataDispatch {

    private ApplicationMessageDataDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == '1') {
            message = new SystemTimeMessage();
        } else if (messageType == 'P') {
            message = new SeriesUpdateMessage();
        } else if (messageType == 'S') {
            message = new SystemStateMessage();
        } else if (messageType == 'B') {
            message = new SimpleTopOfMarketBestBidOrOfferCompactFormatBidMessage();
        } else if (messageType == 'h') {
            message = new SimpleTopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage();
        } else if (messageType == 'O') {
            message = new SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage();
        } else if (messageType == 'i') {
            message = new SimpleTopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage();
        } else if (messageType == 'W') {
            message = new SimpleTopOfMarketBestBidOrOfferWideFormatBidMessage();
        } else if (messageType == 'j') {
            message = new SimpleTopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage();
        } else if (messageType == 'A') {
            message = new SimpleTopOfMarketBestBidOrOfferWideFormatOfferMessage();
        } else if (messageType == 'k') {
            message = new SimpleTopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage();
        } else if (messageType == 'd') {
            message = new SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage();
        } else if (messageType == 'D') {
            message = new SimpleDoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage();
        } else if (messageType == 'T') {
            message = new LastSaleMessage();
        } else if (messageType == 'X') {
            message = new TradeCancelMessage();
        } else if (messageType == 'H') {
            message = new UnderlyingTradingStatusNotificationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
