package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.dispatch;

import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application.SingleSideUpdateMessage;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application.TradeCorrectionMessage;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application.TradeMessage;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application.UnitClearMessage;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final InstrumentDirectoryMessage instrumentDirectoryMessage = new InstrumentDirectoryMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final SingleSideUpdateMessage singleSideUpdateMessage = new SingleSideUpdateMessage();

    private final EndOfSessionMessage endOfSessionMessage = new EndOfSessionMessage();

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
     * @throws omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 151L) {
            unitClearMessage.wrap(buffer, offset, end);
            return unitClearMessage;
        }
        if (messageType == 96L) {
            instrumentDirectoryMessage.wrap(buffer, offset, end);
            return instrumentDirectoryMessage;
        }
        if (messageType == 97L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 103L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 104L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 105L) {
            tradeCorrectionMessage.wrap(buffer, offset, end);
            return tradeCorrectionMessage;
        }
        if (messageType == 106L) {
            singleSideUpdateMessage.wrap(buffer, offset, end);
            return singleSideUpdateMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        return null;
    }
}
