package omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.dispatch;

import java.util.Optional;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.AddOrderMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.GlimpseSnapshotMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.IndicativePriceQuantityMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.OrderbookDirectoryMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.OrderbookTradingActionMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.PriceTickSizeMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.QuantityTickSizeMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.SystemEventMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.TimeStampSecondsMessage;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Message;

/**
 * Selects the message a Sequenced Message branch holds by its Sequenced Message Type.
 */
public final class SequencedMessageDispatch {

    private SequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Sequenced Message Type selects.
     *
     * @param sequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char sequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if (sequencedMessageType == 'T') {
            message = new TimeStampSecondsMessage();
        } else if (sequencedMessageType == 'S') {
            message = new SystemEventMessage();
        } else if (sequencedMessageType == 'M') {
            message = new QuantityTickSizeMessage();
        } else if (sequencedMessageType == 'L') {
            message = new PriceTickSizeMessage();
        } else if (sequencedMessageType == 'R') {
            message = new OrderbookDirectoryMessage();
        } else if (sequencedMessageType == 'H') {
            message = new OrderbookTradingActionMessage();
        } else if (sequencedMessageType == 'A') {
            message = new AddOrderMessage();
        } else if (sequencedMessageType == 'I') {
            message = new IndicativePriceQuantityMessage();
        } else if (sequencedMessageType == 'G') {
            message = new GlimpseSnapshotMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
