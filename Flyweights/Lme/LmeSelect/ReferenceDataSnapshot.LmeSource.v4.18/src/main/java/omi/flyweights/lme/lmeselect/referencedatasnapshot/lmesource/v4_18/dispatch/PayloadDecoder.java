package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.dispatch;

import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application.ContractDefinitionMessage;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application.OutrightDefinitionMessage;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application.PriceLimitsMessage;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application.RefreshCompleteMessage;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application.SequenceResetMessage;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application.TradeStatisticsEndOfDayMessage;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    private final ContractDefinitionMessage contractDefinitionMessage = new ContractDefinitionMessage();

    private final OutrightDefinitionMessage outrightDefinitionMessage = new OutrightDefinitionMessage();

    private final PriceLimitsMessage priceLimitsMessage = new PriceLimitsMessage();

    private final TradeStatisticsEndOfDayMessage tradeStatisticsEndOfDayMessage = new TradeStatisticsEndOfDayMessage();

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
     * @throws omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 100L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        if (msgType == 300L) {
            contractDefinitionMessage.wrap(buffer, offset, end);
            return contractDefinitionMessage;
        }
        if (msgType == 301L) {
            outrightDefinitionMessage.wrap(buffer, offset, end);
            return outrightDefinitionMessage;
        }
        if (msgType == 305L) {
            priceLimitsMessage.wrap(buffer, offset, end);
            return priceLimitsMessage;
        }
        if (msgType == 351L) {
            tradeStatisticsEndOfDayMessage.wrap(buffer, offset, end);
            return tradeStatisticsEndOfDayMessage;
        }
        if (msgType == 203L) {
            refreshCompleteMessage.wrap(buffer, offset, end);
            return refreshCompleteMessage;
        }
        return null;
    }
}
