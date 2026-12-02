package omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.dispatch;

import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.messages.application.OpenInterestMessage;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.messages.application.RefreshCompleteMessage;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.messages.application.SequenceResetMessage;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.messages.application.TradingVolumeMessage;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final TradingVolumeMessage tradingVolumeMessage = new TradingVolumeMessage();

    private final RefreshCompleteMessage refreshCompleteMessage = new RefreshCompleteMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 100L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        if (msgType == 420L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
        }
        if (msgType == 424L) {
            tradingVolumeMessage.wrap(buffer, offset, end);
            return tradingVolumeMessage;
        }
        if (msgType == 203L) {
            refreshCompleteMessage.wrap(buffer, offset, end);
            return refreshCompleteMessage;
        }
        return null;
    }
}
