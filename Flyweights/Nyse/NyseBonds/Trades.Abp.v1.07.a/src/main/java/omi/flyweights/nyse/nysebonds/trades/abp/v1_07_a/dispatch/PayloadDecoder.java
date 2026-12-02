package omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.dispatch;

import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.messages.application.LastSaleMessage;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.messages.application.LoginAcceptedMessage;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.messages.application.LoginRejectedMessage;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.messages.application.NyseBondClosingPriceMessage;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.messages.application.TestResponseMessage;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.messages.application.TradeBustOrCorrectionMessage;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginAcceptedMessage loginAcceptedMessage = new LoginAcceptedMessage();

    private final LoginRejectedMessage loginRejectedMessage = new LoginRejectedMessage();

    private final TestResponseMessage testResponseMessage = new TestResponseMessage();

    private final LastSaleMessage lastSaleMessage = new LastSaleMessage();

    private final TradeBustOrCorrectionMessage tradeBustOrCorrectionMessage = new TradeBustOrCorrectionMessage();

    private final NyseBondClosingPriceMessage nyseBondClosingPriceMessage = new NyseBondClosingPriceMessage();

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
     * @throws omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'Q':
                loginAcceptedMessage.wrap(buffer, offset, end);
                return loginAcceptedMessage;
            case 'R':
                loginRejectedMessage.wrap(buffer, offset, end);
                return loginRejectedMessage;
            case 'S':
                testResponseMessage.wrap(buffer, offset, end);
                return testResponseMessage;
            case 'X':
                lastSaleMessage.wrap(buffer, offset, end);
                return lastSaleMessage;
            case 'U':
                tradeBustOrCorrectionMessage.wrap(buffer, offset, end);
                return tradeBustOrCorrectionMessage;
            case 'Z':
                nyseBondClosingPriceMessage.wrap(buffer, offset, end);
                return nyseBondClosingPriceMessage;
            default:
                return null;
        }
    }
}
