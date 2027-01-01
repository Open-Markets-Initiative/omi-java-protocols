package omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.dispatch;

import omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.messages.application.GiveupAppConfirmTmMessage;
import omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.messages.application.GiveupRejConfirmTmMessage;
import omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.messages.application.SignOnOutMessage;
import omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerRegistrationPacketServerMessagePayloadDecoder {

    private final SignOnOutMessage signOnOutMessage = new SignOnOutMessage();

    private final GiveupAppConfirmTmMessage giveupAppConfirmTmMessage = new GiveupAppConfirmTmMessage();

    private final GiveupRejConfirmTmMessage giveupRejConfirmTmMessage = new GiveupRejConfirmTmMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerRegistrationPacketServerMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2301L) {
            signOnOutMessage.wrap(buffer, offset, end);
            return signOnOutMessage;
        }
        if (transactionCode == 4506L) {
            giveupAppConfirmTmMessage.wrap(buffer, offset, end);
            return giveupAppConfirmTmMessage;
        }
        if (transactionCode == 4507L) {
            giveupRejConfirmTmMessage.wrap(buffer, offset, end);
            return giveupRejConfirmTmMessage;
        }
        return null;
    }
}
