package omi.bmv.bmvmarketdata.product22.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.CapitalMarketMultiplesMessage;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.CapitalizationRulesMessage;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.DollarBuySellMessage;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.EventsSystemMessage;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.messages.application.ShortSalesBalancesPerInstrumentMessage;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 83L) {
            message = new EventsSystemMessage();
        } else if (messageType == 114L) {
            message = new DollarBuySellMessage();
        } else if (messageType == 115L) {
            message = new ShortSalesBalancesPerInstrumentMessage();
        } else if (messageType == 116L) {
            message = new CapitalMarketMultiplesMessage();
        } else if (messageType == 122L) {
            message = new CapitalizationRulesMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
