package omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.dispatch;

import omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.messages.application.RegShoShortSalePriceTestRestrictedIndicator;
import omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.messages.application.StockDirectory;
import omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.messages.application.StockTradingAction;
import omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.messages.application.SystemEventMessage;
import omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.messages.application.TradeCancelMessage;
import omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.messages.application.TradeReportMessage;
import omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectory stockDirectory = new StockDirectory();

    private final StockTradingAction stockTradingAction = new StockTradingAction();

    private final RegShoShortSalePriceTestRestrictedIndicator regShoShortSalePriceTestRestrictedIndicator = new RegShoShortSalePriceTestRestrictedIndicator();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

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
     * @throws omi.flyweights.bruceats.bruceequities.lastsale.itch.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectory.wrap(buffer, offset, end);
                return stockDirectory;
            case 'H':
                stockTradingAction.wrap(buffer, offset, end);
                return stockTradingAction;
            case 'Y':
                regShoShortSalePriceTestRestrictedIndicator.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicator;
            case 'T':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 'X':
                tradeCancelMessage.wrap(buffer, offset, end);
                return tradeCancelMessage;
            default:
                return null;
        }
    }
}
