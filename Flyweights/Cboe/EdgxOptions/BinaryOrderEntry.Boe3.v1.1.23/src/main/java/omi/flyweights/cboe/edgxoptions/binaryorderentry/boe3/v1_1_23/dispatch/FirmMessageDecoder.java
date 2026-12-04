package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.dispatch;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.CancelOrderMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.MassCancelOrderMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.ModifyOrderMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.NewComplexInstrumentMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.NewOrderCrossMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.NewOrderMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.NewOrderShortMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.QuoteUpdateMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.QuoteUpdateShortMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application.ResetRiskMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.session.LoginRequestMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Firm Message selects by Firm Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class FirmMessageDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final NewOrderMessage newOrderMessage = new NewOrderMessage();

    private final NewOrderShortMessage newOrderShortMessage = new NewOrderShortMessage();

    private final NewOrderCrossMessage newOrderCrossMessage = new NewOrderCrossMessage();

    private final NewComplexInstrumentMessage newComplexInstrumentMessage = new NewComplexInstrumentMessage();

    private final CancelOrderMessage cancelOrderMessage = new CancelOrderMessage();

    private final MassCancelOrderMessage massCancelOrderMessage = new MassCancelOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final QuoteUpdateMessage quoteUpdateMessage = new QuoteUpdateMessage();

    private final QuoteUpdateShortMessage quoteUpdateShortMessage = new QuoteUpdateShortMessage();

    private final ResetRiskMessage resetRiskMessage = new ResetRiskMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public FirmMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param firmMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long firmMessageType, DirectBuffer buffer, int offset, int end) {
        if (firmMessageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (firmMessageType == 2001L) {
            newOrderMessage.wrap(buffer, offset, end);
            return newOrderMessage;
        }
        if (firmMessageType == 2002L) {
            newOrderShortMessage.wrap(buffer, offset, end);
            return newOrderShortMessage;
        }
        if (firmMessageType == 2003L) {
            newOrderCrossMessage.wrap(buffer, offset, end);
            return newOrderCrossMessage;
        }
        if (firmMessageType == 2005L) {
            newComplexInstrumentMessage.wrap(buffer, offset, end);
            return newComplexInstrumentMessage;
        }
        if (firmMessageType == 2010L) {
            cancelOrderMessage.wrap(buffer, offset, end);
            return cancelOrderMessage;
        }
        if (firmMessageType == 2015L) {
            massCancelOrderMessage.wrap(buffer, offset, end);
            return massCancelOrderMessage;
        }
        if (firmMessageType == 2011L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (firmMessageType == 2012L) {
            quoteUpdateMessage.wrap(buffer, offset, end);
            return quoteUpdateMessage;
        }
        if (firmMessageType == 2013L) {
            quoteUpdateShortMessage.wrap(buffer, offset, end);
            return quoteUpdateShortMessage;
        }
        if (firmMessageType == 2014L) {
            resetRiskMessage.wrap(buffer, offset, end);
            return resetRiskMessage;
        }
        return null;
    }
}
