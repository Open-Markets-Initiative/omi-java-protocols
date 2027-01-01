package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.dispatch;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application.QuickAcknowledgementMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Trimmed Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class TrimmedMessageTrimmedMessagePayloadDecoder {

    private final QuickAcknowledgementMessage quickAcknowledgementMessage = new QuickAcknowledgementMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public TrimmedMessageTrimmedMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 20401L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20403L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20405L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20407L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20409L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20411L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20413L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20415L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        if (transactionCode == 20417L) {
            quickAcknowledgementMessage.wrap(buffer, offset, end);
            return quickAcknowledgementMessage;
        }
        return null;
    }
}
