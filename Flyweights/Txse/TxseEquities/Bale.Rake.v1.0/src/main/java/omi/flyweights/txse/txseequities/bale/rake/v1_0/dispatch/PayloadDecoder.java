package omi.flyweights.txse.txseequities.bale.rake.v1_0.dispatch;

import omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application.AuctionBandWindowMessage;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application.AuctionPreambleMessage;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application.AuctionPrintMessage;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application.DefineSymbolMessage;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application.SymbolStatusMessage;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application.TopOfBookMessage;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application.TradeMessage;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application.TradingSessionStatusMessage;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final DefineSymbolMessage defineSymbolMessage = new DefineSymbolMessage();

    private final SymbolStatusMessage symbolStatusMessage = new SymbolStatusMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

    private final AuctionPreambleMessage auctionPreambleMessage = new AuctionPreambleMessage();

    private final AuctionBandWindowMessage auctionBandWindowMessage = new AuctionBandWindowMessage();

    private final AuctionPrintMessage auctionPrintMessage = new AuctionPrintMessage();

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
     * @throws omi.flyweights.txse.txseequities.bale.rake.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 105L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (messageType == 115L) {
            defineSymbolMessage.wrap(buffer, offset, end);
            return defineSymbolMessage;
        }
        if (messageType == 121L) {
            symbolStatusMessage.wrap(buffer, offset, end);
            return symbolStatusMessage;
        }
        if (messageType == 120L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 113L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        if (messageType == 117L) {
            auctionPreambleMessage.wrap(buffer, offset, end);
            return auctionPreambleMessage;
        }
        if (messageType == 118L) {
            auctionBandWindowMessage.wrap(buffer, offset, end);
            return auctionBandWindowMessage;
        }
        if (messageType == 110L) {
            auctionPrintMessage.wrap(buffer, offset, end);
            return auctionPrintMessage;
        }
        return null;
    }
}
