package omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.dispatch;

import java.util.Optional;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.LastSaleMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleDoubleSidedTopOfMarketBestBidOrOfferWideMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleSeriesUpdateMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleTopOfMarketBestBidOrOfferCompactBidMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleTopOfMarketBestBidOrOfferCompactOfferMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleTopOfMarketBestBidOrOfferWideBidMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SimpleTopOfMarketBestBidOrOfferWideOfferMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SystemStateMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.SystemTimeMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.TradeCancelMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.messages.application.UnderlyingTradingStatusNotificationMessage;
import omi.miax.emeraldoptions.topofmarket.mach.v1_1_b.types.Message;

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
            message = new SimpleSeriesUpdateMessage();
        } else if (messageType == 'S') {
            message = new SystemStateMessage();
        } else if (messageType == 'B') {
            message = new SimpleTopOfMarketBestBidOrOfferCompactBidMessage();
        } else if (messageType == 'O') {
            message = new SimpleTopOfMarketBestBidOrOfferCompactOfferMessage();
        } else if (messageType == 'W') {
            message = new SimpleTopOfMarketBestBidOrOfferWideBidMessage();
        } else if (messageType == 'A') {
            message = new SimpleTopOfMarketBestBidOrOfferWideOfferMessage();
        } else if (messageType == 'd') {
            message = new SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactMessage();
        } else if (messageType == 'D') {
            message = new SimpleDoubleSidedTopOfMarketBestBidOrOfferWideMessage();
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
