package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.dispatch;

import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.BrokenTradeMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.ClearBookMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.CorrectedTradeMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.OptionsInstrumentStatusMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.OrderAddedExtendedMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.OrderAddedLongMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.OrderAddedShortMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.OrderDeletedMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.OrderExecutedMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.OrderReducedMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.SnapshotCompleteMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application.UnderlierInstrumentStatusMessage;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Message;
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

    private final OrderAddedShortMessage orderAddedShortMessage = new OrderAddedShortMessage();

    private final OrderAddedLongMessage orderAddedLongMessage = new OrderAddedLongMessage();

    private final OrderAddedExtendedMessage orderAddedExtendedMessage = new OrderAddedExtendedMessage();

    private final OrderDeletedMessage orderDeletedMessage = new OrderDeletedMessage();

    private final OrderReducedMessage orderReducedMessage = new OrderReducedMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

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
     * @throws omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.DecodeException when the bytes are too few for the message selected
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
            orderAddedShortMessage.wrap(buffer, offset, end);
            return orderAddedShortMessage;
        }
        if (templateId == 11L) {
            orderAddedLongMessage.wrap(buffer, offset, end);
            return orderAddedLongMessage;
        }
        if (templateId == 12L) {
            orderAddedExtendedMessage.wrap(buffer, offset, end);
            return orderAddedExtendedMessage;
        }
        if (templateId == 13L) {
            orderDeletedMessage.wrap(buffer, offset, end);
            return orderDeletedMessage;
        }
        if (templateId == 14L) {
            orderReducedMessage.wrap(buffer, offset, end);
            return orderReducedMessage;
        }
        if (templateId == 15L) {
            orderExecutedMessage.wrap(buffer, offset, end);
            return orderExecutedMessage;
        }
        if (templateId == 18L) {
            clearBookMessage.wrap(buffer, offset, end);
            return clearBookMessage;
        }
        return null;
    }
}
