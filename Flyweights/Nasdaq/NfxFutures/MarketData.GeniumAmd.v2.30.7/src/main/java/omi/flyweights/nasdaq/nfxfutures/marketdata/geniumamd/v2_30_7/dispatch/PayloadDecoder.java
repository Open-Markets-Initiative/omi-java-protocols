package omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.dispatch;

import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.CombinationOrderBookLeg;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.OpenInterestMessage;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.OrderBookDirectory;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.OrderBookStateMessage;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.PriceMessage;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.ReportedTrade;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application.TickSizeTableEntry;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectory orderBookDirectory = new OrderBookDirectory();

    private final CombinationOrderBookLeg combinationOrderBookLeg = new CombinationOrderBookLeg();

    private final TickSizeTableEntry tickSizeTableEntry = new TickSizeTableEntry();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final ReportedTrade reportedTrade = new ReportedTrade();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final PriceMessage priceMessage = new PriceMessage();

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
     * @throws omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectory.wrap(buffer, offset, end);
                return orderBookDirectory;
            case 'M':
                combinationOrderBookLeg.wrap(buffer, offset, end);
                return combinationOrderBookLeg;
            case 'L':
                tickSizeTableEntry.wrap(buffer, offset, end);
                return tickSizeTableEntry;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'r':
                reportedTrade.wrap(buffer, offset, end);
                return reportedTrade;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'o':
                openInterestMessage.wrap(buffer, offset, end);
                return openInterestMessage;
            case 'p':
                priceMessage.wrap(buffer, offset, end);
                return priceMessage;
            default:
                return null;
        }
    }
}
