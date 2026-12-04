package omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_8.dispatch;

import java.util.Optional;
import omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_8.messages.application.AuctionSummaryMessage;
import omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_8.messages.application.AuctionUpdateMessage;
import omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_8.messages.application.ExtendedAuctionSummaryMessage;
import omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_8.messages.application.ExtendedAuctionUpdateMessage;
import omi.cboe.bzxequities.auctionfeed.asciipitch.v1_3_8.types.Message;

/**
 * Selects the message a Sequenced Message branch holds by its Sequenced Message Type.
 */
public final class SequencedMessageDispatch {

    private SequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Sequenced Message Type selects.
     *
     * @param sequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char sequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if (sequencedMessageType == 'I') {
            message = new AuctionUpdateMessage();
        } else if (sequencedMessageType == '3') {
            message = new ExtendedAuctionUpdateMessage();
        } else if (sequencedMessageType == 'J') {
            message = new AuctionSummaryMessage();
        } else if (sequencedMessageType == '4') {
            message = new ExtendedAuctionSummaryMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
