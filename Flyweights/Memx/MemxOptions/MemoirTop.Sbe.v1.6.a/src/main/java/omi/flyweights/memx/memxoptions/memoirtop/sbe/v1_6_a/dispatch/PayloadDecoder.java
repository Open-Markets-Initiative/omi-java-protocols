package omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.dispatch;

import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.BestBidMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.BestBidOfferMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.BestBidShortMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.BestOfferMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.BestOfferShortMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.BrokenTradeMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.ClearBookMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.CorrectedTradeMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.OptionsInstrumentStatusMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.SnapshotCompleteMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.TradeMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application.UnderlierInstrumentStatusMessage;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final InstrumentDirectoryMessage instrumentDirectoryMessage = new InstrumentDirectoryMessage();

    private final OptionsInstrumentStatusMessage optionsInstrumentStatusMessage = new OptionsInstrumentStatusMessage();

    private final UnderlierInstrumentStatusMessage underlierInstrumentStatusMessage = new UnderlierInstrumentStatusMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final CorrectedTradeMessage correctedTradeMessage = new CorrectedTradeMessage();

    private final SnapshotCompleteMessage snapshotCompleteMessage = new SnapshotCompleteMessage();

    private final BestBidOfferMessage bestBidOfferMessage = new BestBidOfferMessage();

    private final BestBidMessage bestBidMessage = new BestBidMessage();

    private final BestOfferMessage bestOfferMessage = new BestOfferMessage();

    private final BestBidShortMessage bestBidShortMessage = new BestBidShortMessage();

    private final BestOfferShortMessage bestOfferShortMessage = new BestOfferShortMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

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
     * @throws omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            instrumentDirectoryMessage.wrap(buffer, offset, end);
            return instrumentDirectoryMessage;
        }
        if (templateId == 2L) {
            optionsInstrumentStatusMessage.wrap(buffer, offset, end);
            return optionsInstrumentStatusMessage;
        }
        if (templateId == 3L) {
            underlierInstrumentStatusMessage.wrap(buffer, offset, end);
            return underlierInstrumentStatusMessage;
        }
        if (templateId == 5L) {
            brokenTradeMessage.wrap(buffer, offset, end);
            return brokenTradeMessage;
        }
        if (templateId == 6L) {
            correctedTradeMessage.wrap(buffer, offset, end);
            return correctedTradeMessage;
        }
        if (templateId == 7L) {
            snapshotCompleteMessage.wrap(buffer, offset, end);
            return snapshotCompleteMessage;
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
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (templateId == 16L) {
            clearBookMessage.wrap(buffer, offset, end);
            return clearBookMessage;
        }
        return null;
    }
}
