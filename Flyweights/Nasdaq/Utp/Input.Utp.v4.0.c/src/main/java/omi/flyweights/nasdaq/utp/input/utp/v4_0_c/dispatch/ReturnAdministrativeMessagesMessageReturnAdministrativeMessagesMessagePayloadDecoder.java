package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.dispatch;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.RejectMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.ReturnGeneralAdministrativeMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.ReturnMarketCenterTradingActionAcknowledgementMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.ReturnMarketClosedMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.ReturnMarketOpenMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.SequenceAcknowledgementMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Return Administrative Messages Message Payload selects by Return Administrative Messages Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ReturnAdministrativeMessagesMessageReturnAdministrativeMessagesMessagePayloadDecoder {

    private final ReturnGeneralAdministrativeMessage returnGeneralAdministrativeMessage = new ReturnGeneralAdministrativeMessage();

    private final ReturnMarketCenterTradingActionAcknowledgementMessage returnMarketCenterTradingActionAcknowledgementMessage = new ReturnMarketCenterTradingActionAcknowledgementMessage();

    private final ReturnMarketOpenMessage returnMarketOpenMessage = new ReturnMarketOpenMessage();

    private final ReturnMarketClosedMessage returnMarketClosedMessage = new ReturnMarketClosedMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final SequenceAcknowledgementMessage sequenceAcknowledgementMessage = new SequenceAcknowledgementMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ReturnAdministrativeMessagesMessageReturnAdministrativeMessagesMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param returnAdministrativeMessagesMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char returnAdministrativeMessagesMessageType, DirectBuffer buffer, int offset, int end) {
        switch (returnAdministrativeMessagesMessageType) {
            case 'A':
                returnGeneralAdministrativeMessage.wrap(buffer, offset, end);
                return returnGeneralAdministrativeMessage;
            case 'J':
                returnMarketCenterTradingActionAcknowledgementMessage.wrap(buffer, offset, end);
                return returnMarketCenterTradingActionAcknowledgementMessage;
            case 'X':
                returnMarketOpenMessage.wrap(buffer, offset, end);
                return returnMarketOpenMessage;
            case 'Y':
                returnMarketClosedMessage.wrap(buffer, offset, end);
                return returnMarketClosedMessage;
            case 'R':
                rejectMessage.wrap(buffer, offset, end);
                return rejectMessage;
            case 'K':
                sequenceAcknowledgementMessage.wrap(buffer, offset, end);
                return sequenceAcknowledgementMessage;
            default:
                return null;
        }
    }
}
