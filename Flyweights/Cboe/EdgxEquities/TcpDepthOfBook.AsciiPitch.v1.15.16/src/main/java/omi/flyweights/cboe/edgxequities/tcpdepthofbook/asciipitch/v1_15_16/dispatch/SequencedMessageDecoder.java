package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.dispatch;

import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.RetailPriceImprovementMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.SymbolClearMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SymbolClearMessage symbolClearMessage = new SymbolClearMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final RetailPriceImprovementMessage retailPriceImprovementMessage = new RetailPriceImprovementMessage();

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
     * @throws omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 's':
                symbolClearMessage.wrap(buffer, offset, end);
                return symbolClearMessage;
            case 'B':
                tradeBreakMessage.wrap(buffer, offset, end);
                return tradeBreakMessage;
            case 'H':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            case 'R':
                retailPriceImprovementMessage.wrap(buffer, offset, end);
                return retailPriceImprovementMessage;
            default:
                return null;
        }
    }
}
