package omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.dispatch;

import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.BestBidMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.BestBidOfferMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.BestBidShortMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.BestOfferMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.BestOfferShortMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.ClearBookMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.RegShoRestrictionMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.SecurityTradingStatusMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.SnapshotCompleteMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application.TradingSessionStatusMessage;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final InstrumentDirectoryMessage instrumentDirectoryMessage = new InstrumentDirectoryMessage();

    private final RegShoRestrictionMessage regShoRestrictionMessage = new RegShoRestrictionMessage();

    private final SecurityTradingStatusMessage securityTradingStatusMessage = new SecurityTradingStatusMessage();

    private final SnapshotCompleteMessage snapshotCompleteMessage = new SnapshotCompleteMessage();

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final BestBidOfferMessage bestBidOfferMessage = new BestBidOfferMessage();

    private final BestBidMessage bestBidMessage = new BestBidMessage();

    private final BestOfferMessage bestOfferMessage = new BestOfferMessage();

    private final BestBidShortMessage bestBidShortMessage = new BestBidShortMessage();

    private final BestOfferShortMessage bestOfferShortMessage = new BestOfferShortMessage();

    private final ClearBookMessage clearBookMessage = new ClearBookMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            instrumentDirectoryMessage.wrap(buffer, offset, end);
            return instrumentDirectoryMessage;
        }
        if (templateId == 2L) {
            regShoRestrictionMessage.wrap(buffer, offset, end);
            return regShoRestrictionMessage;
        }
        if (templateId == 3L) {
            securityTradingStatusMessage.wrap(buffer, offset, end);
            return securityTradingStatusMessage;
        }
        if (templateId == 4L) {
            snapshotCompleteMessage.wrap(buffer, offset, end);
            return snapshotCompleteMessage;
        }
        if (templateId == 5L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (templateId == 10L) {
            bestBidOfferMessage.wrap(buffer, offset, end);
            return bestBidOfferMessage;
        }
        if (templateId == 11L) {
            bestBidMessage.wrap(buffer, offset, end);
            return bestBidMessage;
        }
        if (templateId == 12L) {
            bestOfferMessage.wrap(buffer, offset, end);
            return bestOfferMessage;
        }
        if (templateId == 13L) {
            bestBidShortMessage.wrap(buffer, offset, end);
            return bestBidShortMessage;
        }
        if (templateId == 14L) {
            bestOfferShortMessage.wrap(buffer, offset, end);
            return bestOfferShortMessage;
        }
        if (templateId == 15L) {
            clearBookMessage.wrap(buffer, offset, end);
            return clearBookMessage;
        }
        return null;
    }
}
