package omi.miax.pearloptions.topofmarket.mach.v1_2_a.dispatch;

import java.util.Optional;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.DoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.DoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.LastSaleMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SeriesUpdateMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SystemStateMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.SystemTimeMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatBidMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatOfferMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatBidMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatOfferMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.TradeCancelMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.miax.pearloptions.topofmarket.mach.v1_2_a.types.Message;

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
            message = new TopOfMarketBestBidOrOfferCompactFormatBidMessage();
        } else if (messageType == 'h') {
            message = new TopOfMarketBestBidOrOfferCompactFormatBidPriorityCustomerMessage();
        } else if (messageType == 'O') {
            message = new TopOfMarketBestBidOrOfferCompactFormatOfferMessage();
        } else if (messageType == 'i') {
            message = new TopOfMarketBestBidOrOfferCompactFormatOfferPriorityCustomerMessage();
        } else if (messageType == 'W') {
            message = new TopOfMarketBestBidOrOfferWideFormatBidMessage();
        } else if (messageType == 'j') {
            message = new TopOfMarketBestBidOrOfferWideFormatBidPriorityCustomerMessage();
        } else if (messageType == 'A') {
            message = new TopOfMarketBestBidOrOfferWideFormatOfferMessage();
        } else if (messageType == 'k') {
            message = new TopOfMarketBestBidOrOfferWideFormatOfferPriorityCustomerMessage();
        } else if (messageType == 'd') {
            message = new DoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage();
        } else if (messageType == 'D') {
            message = new DoubleSidedTopOfMarketBestBidOrOfferWideFormatMessage();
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
