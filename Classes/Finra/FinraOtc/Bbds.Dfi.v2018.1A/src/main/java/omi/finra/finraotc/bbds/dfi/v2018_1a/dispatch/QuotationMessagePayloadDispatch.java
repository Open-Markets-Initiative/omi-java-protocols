package omi.finra.finraotc.bbds.dfi.v2018_1a.dispatch;

import java.util.Optional;
import omi.finra.finraotc.bbds.dfi.v2018_1a.messages.application.MarketParticipantQuoteUpdateMessage;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.Message;

/**
 * Selects the message a Quotation Message Payload branch holds by its Quotation Message Type.
 */
public final class QuotationMessagePayloadDispatch {

    private QuotationMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Quotation Message Type selects.
     *
     * @param quotationMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char quotationMessageType, byte[] data, int offset, int end) {
        Message message;
        if (quotationMessageType == '1') {
            message = new MarketParticipantQuoteUpdateMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
