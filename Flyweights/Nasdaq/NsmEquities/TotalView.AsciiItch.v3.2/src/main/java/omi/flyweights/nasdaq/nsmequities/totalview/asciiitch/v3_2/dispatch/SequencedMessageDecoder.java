package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.messages.application.MarketParticipantPositionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.messages.application.RetailPriceImprovementIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final MarketParticipantPositionMessage marketParticipantPositionMessage = new MarketParticipantPositionMessage();

    private final RetailPriceImprovementIndicatorMessage retailPriceImprovementIndicatorMessage = new RetailPriceImprovementIndicatorMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'Y':
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'L':
                marketParticipantPositionMessage.wrap(buffer, offset, end);
                return marketParticipantPositionMessage;
            case 'N':
                retailPriceImprovementIndicatorMessage.wrap(buffer, offset, end);
                return retailPriceImprovementIndicatorMessage;
            default:
                return null;
        }
    }
}
