package omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.dispatch;

import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.AssignCopNoOrdersMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.MarketStateUpdateMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.MocImbalanceMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookTermsMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookedMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderBookedTermsMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderCancelledMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderCancelledTermsMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderPriceTimeAssignedMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.OrderPriceTimeAssignedTermsMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.StockStatusMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.SymbolStatusMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCancelledMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCancelledTermsMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCorrectionMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeCorrectionTermsMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeReportMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application.TradeReportTermsMessage;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Business Message selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class BusinessMessageDecoder {

    private final SymbolStatusMessage symbolStatusMessage = new SymbolStatusMessage();

    private final OrderBookMessage orderBookMessage = new OrderBookMessage();

    private final OrderBookTermsMessage orderBookTermsMessage = new OrderBookTermsMessage();

    private final AssignCopNoOrdersMessage assignCopNoOrdersMessage = new AssignCopNoOrdersMessage();

    private final MarketStateUpdateMessage marketStateUpdateMessage = new MarketStateUpdateMessage();

    private final MocImbalanceMessage mocImbalanceMessage = new MocImbalanceMessage();

    private final OrderBookedMessage orderBookedMessage = new OrderBookedMessage();

    private final OrderBookedTermsMessage orderBookedTermsMessage = new OrderBookedTermsMessage();

    private final OrderCancelledMessage orderCancelledMessage = new OrderCancelledMessage();

    private final OrderCancelledTermsMessage orderCancelledTermsMessage = new OrderCancelledTermsMessage();

    private final OrderPriceTimeAssignedMessage orderPriceTimeAssignedMessage = new OrderPriceTimeAssignedMessage();

    private final OrderPriceTimeAssignedTermsMessage orderPriceTimeAssignedTermsMessage = new OrderPriceTimeAssignedTermsMessage();

    private final StockStatusMessage stockStatusMessage = new StockStatusMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final TradeReportTermsMessage tradeReportTermsMessage = new TradeReportTermsMessage();

    private final TradeCancelledMessage tradeCancelledMessage = new TradeCancelledMessage();

    private final TradeCancelledTermsMessage tradeCancelledTermsMessage = new TradeCancelledTermsMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final TradeCorrectionTermsMessage tradeCorrectionTermsMessage = new TradeCorrectionTermsMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public BusinessMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char msgType, DirectBuffer buffer, int offset, int end) {
        switch (msgType) {
            case 'J':
                symbolStatusMessage.wrap(buffer, offset, end);
                return symbolStatusMessage;
            case 'G':
                orderBookMessage.wrap(buffer, offset, end);
                return orderBookMessage;
            case 'j':
                orderBookTermsMessage.wrap(buffer, offset, end);
                return orderBookTermsMessage;
            case 'B':
                assignCopNoOrdersMessage.wrap(buffer, offset, end);
                return assignCopNoOrdersMessage;
            case 'E':
                marketStateUpdateMessage.wrap(buffer, offset, end);
                return marketStateUpdateMessage;
            case 'F':
                mocImbalanceMessage.wrap(buffer, offset, end);
                return mocImbalanceMessage;
            case 'P':
                orderBookedMessage.wrap(buffer, offset, end);
                return orderBookedMessage;
            case 'm':
                orderBookedTermsMessage.wrap(buffer, offset, end);
                return orderBookedTermsMessage;
            case 'Q':
                orderCancelledMessage.wrap(buffer, offset, end);
                return orderCancelledMessage;
            case 'n':
                orderCancelledTermsMessage.wrap(buffer, offset, end);
                return orderCancelledTermsMessage;
            case 'R':
                orderPriceTimeAssignedMessage.wrap(buffer, offset, end);
                return orderPriceTimeAssignedMessage;
            case 'o':
                orderPriceTimeAssignedTermsMessage.wrap(buffer, offset, end);
                return orderPriceTimeAssignedTermsMessage;
            case 'I':
                stockStatusMessage.wrap(buffer, offset, end);
                return stockStatusMessage;
            case 'S':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 'p':
                tradeReportTermsMessage.wrap(buffer, offset, end);
                return tradeReportTermsMessage;
            case 'T':
                tradeCancelledMessage.wrap(buffer, offset, end);
                return tradeCancelledMessage;
            case 'q':
                tradeCancelledTermsMessage.wrap(buffer, offset, end);
                return tradeCancelledTermsMessage;
            case 'U':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'r':
                tradeCorrectionTermsMessage.wrap(buffer, offset, end);
                return tradeCorrectionTermsMessage;
            default:
                return null;
        }
    }
}
