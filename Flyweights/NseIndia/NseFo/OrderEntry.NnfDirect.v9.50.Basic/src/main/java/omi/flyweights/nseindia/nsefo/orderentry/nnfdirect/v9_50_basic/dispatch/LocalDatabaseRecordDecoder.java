package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.dispatch;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application.InstrumentMasterChangeMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application.ParticipantMasterChangeMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Local Database Record selects by Inner Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class LocalDatabaseRecordDecoder {

    private final ParticipantMasterChangeMessage participantMasterChangeMessage = new ParticipantMasterChangeMessage();

    private final InstrumentMasterChangeMessage instrumentMasterChangeMessage = new InstrumentMasterChangeMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public LocalDatabaseRecordDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param innerTransactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long innerTransactionCode, DirectBuffer buffer, int offset, int end) {
        if (innerTransactionCode == 7306L) {
            participantMasterChangeMessage.wrap(buffer, offset, end);
            return participantMasterChangeMessage;
        }
        if (innerTransactionCode == 7324L) {
            instrumentMasterChangeMessage.wrap(buffer, offset, end);
            return instrumentMasterChangeMessage;
        }
        return null;
    }
}
