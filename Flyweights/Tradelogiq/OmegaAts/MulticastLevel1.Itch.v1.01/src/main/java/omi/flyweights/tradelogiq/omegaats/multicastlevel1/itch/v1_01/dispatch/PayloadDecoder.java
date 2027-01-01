package omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.dispatch;

import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application.ExtendedStockDirectoryMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application.QuoteMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application.StockDirectoryMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application.StockStatusMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application.SystemEventMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application.TradeBustMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application.TradeCorrectionMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application.TradeReportMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final QuoteMessage quoteMessage = new QuoteMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final TradeBustMessage tradeBustMessage = new TradeBustMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final ExtendedStockDirectoryMessage extendedStockDirectoryMessage = new ExtendedStockDirectoryMessage();

    private final StockStatusMessage stockStatusMessage = new StockStatusMessage();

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
     * @throws omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'W':
                quoteMessage.wrap(buffer, offset, end);
                return quoteMessage;
            case 'T':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 'N':
                tradeBustMessage.wrap(buffer, offset, end);
                return tradeBustMessage;
            case 'M':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'r':
                extendedStockDirectoryMessage.wrap(buffer, offset, end);
                return extendedStockDirectoryMessage;
            case 'H':
                stockStatusMessage.wrap(buffer, offset, end);
                return stockStatusMessage;
            default:
                return null;
        }
    }
}
