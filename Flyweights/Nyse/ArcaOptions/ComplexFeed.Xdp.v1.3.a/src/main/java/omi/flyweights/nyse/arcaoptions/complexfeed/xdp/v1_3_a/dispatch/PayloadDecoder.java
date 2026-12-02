package omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.dispatch;

import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.ComplexCrossingRfqMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.ComplexCubeRfqMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.ComplexQuoteMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.ComplexStatusMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.ComplexSymbolDefinitionMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.ComplexTradeMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.RefreshComplexQuoteMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.RefreshComplexTradeMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application.StreamIdMessage;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final ComplexQuoteMessage complexQuoteMessage = new ComplexQuoteMessage();

    private final ComplexTradeMessage complexTradeMessage = new ComplexTradeMessage();

    private final ComplexCrossingRfqMessage complexCrossingRfqMessage = new ComplexCrossingRfqMessage();

    private final ComplexCubeRfqMessage complexCubeRfqMessage = new ComplexCubeRfqMessage();

    private final ComplexStatusMessage complexStatusMessage = new ComplexStatusMessage();

    private final RefreshComplexQuoteMessage refreshComplexQuoteMessage = new RefreshComplexQuoteMessage();

    private final RefreshComplexTradeMessage refreshComplexTradeMessage = new RefreshComplexTradeMessage();

    private final ComplexSymbolDefinitionMessage complexSymbolDefinitionMessage = new ComplexSymbolDefinitionMessage();

    private final StreamIdMessage streamIdMessage = new StreamIdMessage();

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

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
     * @throws omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 423L) {
            complexQuoteMessage.wrap(buffer, offset, end);
            return complexQuoteMessage;
        }
        if (messageType == 425L) {
            complexTradeMessage.wrap(buffer, offset, end);
            return complexTradeMessage;
        }
        if (messageType == 429L) {
            complexCrossingRfqMessage.wrap(buffer, offset, end);
            return complexCrossingRfqMessage;
        }
        if (messageType == 472L) {
            complexCubeRfqMessage.wrap(buffer, offset, end);
            return complexCubeRfqMessage;
        }
        if (messageType == 433L) {
            complexStatusMessage.wrap(buffer, offset, end);
            return complexStatusMessage;
        }
        if (messageType == 511L) {
            refreshComplexQuoteMessage.wrap(buffer, offset, end);
            return refreshComplexQuoteMessage;
        }
        if (messageType == 513L) {
            refreshComplexTradeMessage.wrap(buffer, offset, end);
            return refreshComplexTradeMessage;
        }
        if (messageType == 439L) {
            complexSymbolDefinitionMessage.wrap(buffer, offset, end);
            return complexSymbolDefinitionMessage;
        }
        if (messageType == 455L) {
            streamIdMessage.wrap(buffer, offset, end);
            return streamIdMessage;
        }
        if (messageType == 1L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        return null;
    }
}
