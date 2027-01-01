package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.AddOrderMpidAttributionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.EndOfSnapshotMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.MillisecondsMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.RegShoRestrictionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.RetailPriceImprovementIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final MillisecondsMessage millisecondsMessage = new MillisecondsMessage();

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
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'M':
                millisecondsMessage.wrap(buffer, offset, end);
                return millisecondsMessage;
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
