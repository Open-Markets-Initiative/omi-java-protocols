package omi.gpw.wse.pricesandtrades.xdp.v6_8.dispatch;

import java.util.Optional;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.AuctionSummaryMessage;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.PriceUpdateMessage;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.TradeFullInformationMessage;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.TradePublicationMessage;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.messages.application.VwapClosingPriceMessage;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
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
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 240L) {
            message = new TradeFullInformationMessage();
        } else if (messageType == 241L) {
            message = new PriceUpdateMessage();
        } else if (messageType == 243L) {
            message = new TradePublicationMessage();
        } else if (messageType == 245L) {
            message = new AuctionSummaryMessage();
        } else if (messageType == 247L) {
            message = new VwapClosingPriceMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
