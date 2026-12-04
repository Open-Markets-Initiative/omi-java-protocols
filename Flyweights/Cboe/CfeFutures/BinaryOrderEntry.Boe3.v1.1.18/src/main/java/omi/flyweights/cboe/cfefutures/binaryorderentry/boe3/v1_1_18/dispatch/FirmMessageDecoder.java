package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.dispatch;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.CancelOrder;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.MassCancelOrder;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.ModifyOrder;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.NewComplexInstrumentOption;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.NewOrder;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.PurgeOrders;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.QuoteUpdate;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.QuoteUpdateOption;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application.ResetRisk;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.session.LoginRequestMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Firm Message selects by Firm Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class FirmMessageDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final NewOrder newOrder = new NewOrder();

    private final ModifyOrder modifyOrder = new ModifyOrder();

    private final CancelOrder cancelOrder = new CancelOrder();

    private final MassCancelOrder massCancelOrder = new MassCancelOrder();

    private final PurgeOrders purgeOrders = new PurgeOrders();

    private final QuoteUpdate quoteUpdate = new QuoteUpdate();

    private final QuoteUpdateOption quoteUpdateOption = new QuoteUpdateOption();

    private final ResetRisk resetRisk = new ResetRisk();

    private final NewComplexInstrumentOption newComplexInstrumentOption = new NewComplexInstrumentOption();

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
     * @throws omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long firmMessageType, DirectBuffer buffer, int offset, int end) {
        if (firmMessageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (firmMessageType == 1008L) {
            newOrder.wrap(buffer, offset, end);
            return newOrder;
        }
        if (firmMessageType == 1002L) {
            modifyOrder.wrap(buffer, offset, end);
            return modifyOrder;
        }
        if (firmMessageType == 1003L) {
            cancelOrder.wrap(buffer, offset, end);
            return cancelOrder;
        }
        if (firmMessageType == 1004L) {
            massCancelOrder.wrap(buffer, offset, end);
            return massCancelOrder;
        }
        if (firmMessageType == 1005L) {
            purgeOrders.wrap(buffer, offset, end);
            return purgeOrders;
        }
        if (firmMessageType == 1006L) {
            quoteUpdate.wrap(buffer, offset, end);
            return quoteUpdate;
        }
        if (firmMessageType == 1010L) {
            quoteUpdateOption.wrap(buffer, offset, end);
            return quoteUpdateOption;
        }
        if (firmMessageType == 1007L) {
            resetRisk.wrap(buffer, offset, end);
            return resetRisk;
        }
        if (firmMessageType == 1011L) {
            newComplexInstrumentOption.wrap(buffer, offset, end);
            return newComplexInstrumentOption;
        }
        return null;
    }
}
