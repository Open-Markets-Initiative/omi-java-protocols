package omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.dispatch;

import java.util.Optional;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.messages.application.DisconnectMessage;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.messages.application.HeartbeatMessage;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.messages.application.MarketStateMessage;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Message;

/**
 * Selects the message a Payload branch holds by its Body Encoding.
 *
 * <p>Messages it may select that this library does not decode: PricefeedBody, LoginBody.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Body Encoding selects.
     *
     * @param bodyEncoding the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String bodyEncoding, byte[] data, int offset, int end) {
        Message message;
        if ("MS".equals(bodyEncoding)) {
            message = new MarketStateMessage();
        } else if ("HB".equals(bodyEncoding)) {
            message = new HeartbeatMessage();
        } else if ("DN".equals(bodyEncoding)) {
            message = new DisconnectMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
