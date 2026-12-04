package omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.CapitalMarketMultiplesMessage;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.CapitalizationRulesMessage;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.DollarBuySellMessage;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.EventsSystemMessage;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.ShortSalesBalancesPerInstrumentMessage;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final EventsSystemMessage eventsSystemMessage = new EventsSystemMessage();

    private final DollarBuySellMessage dollarBuySellMessage = new DollarBuySellMessage();

    private final ShortSalesBalancesPerInstrumentMessage shortSalesBalancesPerInstrumentMessage = new ShortSalesBalancesPerInstrumentMessage();

    private final CapitalMarketMultiplesMessage capitalMarketMultiplesMessage = new CapitalMarketMultiplesMessage();

    private final CapitalizationRulesMessage capitalizationRulesMessage = new CapitalizationRulesMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 83L) {
            eventsSystemMessage.wrap(buffer, offset, end);
            return eventsSystemMessage;
        }
        if (messageType == 114L) {
            dollarBuySellMessage.wrap(buffer, offset, end);
            return dollarBuySellMessage;
        }
        if (messageType == 115L) {
            shortSalesBalancesPerInstrumentMessage.wrap(buffer, offset, end);
            return shortSalesBalancesPerInstrumentMessage;
        }
        if (messageType == 116L) {
            capitalMarketMultiplesMessage.wrap(buffer, offset, end);
            return capitalMarketMultiplesMessage;
        }
        if (messageType == 122L) {
            capitalizationRulesMessage.wrap(buffer, offset, end);
            return capitalizationRulesMessage;
        }
        return null;
    }
}
