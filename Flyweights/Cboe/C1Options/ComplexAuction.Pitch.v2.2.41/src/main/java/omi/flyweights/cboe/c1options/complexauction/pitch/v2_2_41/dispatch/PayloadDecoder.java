package omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.dispatch;

import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.AuctionCancelMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.AuctionNotificationMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.AuctionTradeMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.ComplexInstrumentDefinitionExpandedMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.OptionsAuctionUpdateMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.SymbolMappingMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.TimeMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final ComplexInstrumentDefinitionExpandedMessage complexInstrumentDefinitionExpandedMessage = new ComplexInstrumentDefinitionExpandedMessage();

    private final SymbolMappingMessage symbolMappingMessage = new SymbolMappingMessage();

    private final AuctionNotificationMessage auctionNotificationMessage = new AuctionNotificationMessage();

    private final AuctionCancelMessage auctionCancelMessage = new AuctionCancelMessage();

    private final AuctionTradeMessage auctionTradeMessage = new AuctionTradeMessage();

    private final OptionsAuctionUpdateMessage optionsAuctionUpdateMessage = new OptionsAuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final EndOfSessionMessage endOfSessionMessage = new EndOfSessionMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.c1options.complexauction.pitch.v2_2_41.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 177L) {
            timeReferenceMessage.wrap(buffer, offset, end);
            return timeReferenceMessage;
        }
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 154L) {
            complexInstrumentDefinitionExpandedMessage.wrap(buffer, offset, end);
            return complexInstrumentDefinitionExpandedMessage;
        }
        if (messageType == 46L) {
            symbolMappingMessage.wrap(buffer, offset, end);
            return symbolMappingMessage;
        }
        if (messageType == 173L) {
            auctionNotificationMessage.wrap(buffer, offset, end);
            return auctionNotificationMessage;
        }
        if (messageType == 174L) {
            auctionCancelMessage.wrap(buffer, offset, end);
            return auctionCancelMessage;
        }
        if (messageType == 175L) {
            auctionTradeMessage.wrap(buffer, offset, end);
            return auctionTradeMessage;
        }
        if (messageType == 209L) {
            optionsAuctionUpdateMessage.wrap(buffer, offset, end);
            return optionsAuctionUpdateMessage;
        }
        if (messageType == 150L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        return null;
    }
}
