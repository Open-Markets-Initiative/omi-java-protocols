package omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.dispatch;

import omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.messages.application.ExtendedAuctionSummaryMessage;
import omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.messages.application.ExtendedAuctionUpdateMessage;
import omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final AuctionUpdateMessage auctionUpdateMessage = new AuctionUpdateMessage();

    private final ExtendedAuctionUpdateMessage extendedAuctionUpdateMessage = new ExtendedAuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final ExtendedAuctionSummaryMessage extendedAuctionSummaryMessage = new ExtendedAuctionSummaryMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.bzxequities.auctionfeed.asciipitch.v1_3_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'I':
                auctionUpdateMessage.wrap(buffer, offset, end);
                return auctionUpdateMessage;
            case '3':
                extendedAuctionUpdateMessage.wrap(buffer, offset, end);
                return extendedAuctionUpdateMessage;
            case 'J':
                auctionSummaryMessage.wrap(buffer, offset, end);
                return auctionSummaryMessage;
            case '4':
                extendedAuctionSummaryMessage.wrap(buffer, offset, end);
                return extendedAuctionSummaryMessage;
            default:
                return null;
        }
    }
}
