package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.dispatch;

import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.AddOrderMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.GlimpseSnapshotMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.IndicativePriceQuantityMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.OrderbookDirectoryMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.OrderbookTradingActionMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.PriceTickSizeMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.QuantityTickSizeMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.SystemEventMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application.TimeStampSecondsMessage;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final TimeStampSecondsMessage timeStampSecondsMessage = new TimeStampSecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final QuantityTickSizeMessage quantityTickSizeMessage = new QuantityTickSizeMessage();

    private final PriceTickSizeMessage priceTickSizeMessage = new PriceTickSizeMessage();

    private final OrderbookDirectoryMessage orderbookDirectoryMessage = new OrderbookDirectoryMessage();

    private final OrderbookTradingActionMessage orderbookTradingActionMessage = new OrderbookTradingActionMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final IndicativePriceQuantityMessage indicativePriceQuantityMessage = new IndicativePriceQuantityMessage();

    private final GlimpseSnapshotMessage glimpseSnapshotMessage = new GlimpseSnapshotMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                timeStampSecondsMessage.wrap(buffer, offset, end);
                return timeStampSecondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'M':
                quantityTickSizeMessage.wrap(buffer, offset, end);
                return quantityTickSizeMessage;
            case 'L':
                priceTickSizeMessage.wrap(buffer, offset, end);
                return priceTickSizeMessage;
            case 'R':
                orderbookDirectoryMessage.wrap(buffer, offset, end);
                return orderbookDirectoryMessage;
            case 'H':
                orderbookTradingActionMessage.wrap(buffer, offset, end);
                return orderbookTradingActionMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'I':
                indicativePriceQuantityMessage.wrap(buffer, offset, end);
                return indicativePriceQuantityMessage;
            case 'G':
                glimpseSnapshotMessage.wrap(buffer, offset, end);
                return glimpseSnapshotMessage;
            default:
                return null;
        }
    }
}
