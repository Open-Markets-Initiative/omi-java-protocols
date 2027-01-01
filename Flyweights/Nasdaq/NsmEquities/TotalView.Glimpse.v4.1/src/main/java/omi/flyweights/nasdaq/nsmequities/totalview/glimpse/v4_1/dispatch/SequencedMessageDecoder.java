package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.AddOrderMpidAttributionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.EndOfSnapshotMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.RegShoRestrictionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.RetailPriceImprovementIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application.TimestampSecondsMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final TimestampSecondsMessage timestampSecondsMessage = new TimestampSecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AddOrderMpidAttributionMessage addOrderMpidAttributionMessage = new AddOrderMpidAttributionMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoRestrictionMessage regShoRestrictionMessage = new RegShoRestrictionMessage();

    private final RetailPriceImprovementIndicatorMessage retailPriceImprovementIndicatorMessage = new RetailPriceImprovementIndicatorMessage();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                timestampSecondsMessage.wrap(buffer, offset, end);
                return timestampSecondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'F':
                addOrderMpidAttributionMessage.wrap(buffer, offset, end);
                return addOrderMpidAttributionMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'Y':
                regShoRestrictionMessage.wrap(buffer, offset, end);
                return regShoRestrictionMessage;
            case 'N':
                retailPriceImprovementIndicatorMessage.wrap(buffer, offset, end);
                return retailPriceImprovementIndicatorMessage;
            case 'G':
                endOfSnapshotMessage.wrap(buffer, offset, end);
                return endOfSnapshotMessage;
            default:
                return null;
        }
    }
}
