package omi.flyweights.iex.iexequities.deepplus.snap.v1_06.dispatch;

import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.AddOrderMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.ClearBookMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.OperationalHaltStatusMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.OrderDeleteMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.OrderExecutedMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.OrderModifyMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.RetailLiquidityIndicatorMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.SecurityDirectoryMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.SecurityEventMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.ShortSalePriceTestStatusMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.SystemEventMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.TradeBreakMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.TradeMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.TradingStatusMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Iex Tp Message Data selects by Iex Tp Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class IexTpMessageDataDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final SecurityDirectoryMessage securityDirectoryMessage = new SecurityDirectoryMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final RetailLiquidityIndicatorMessage retailLiquidityIndicatorMessage = new RetailLiquidityIndicatorMessage();

    private final OperationalHaltStatusMessage operationalHaltStatusMessage = new OperationalHaltStatusMessage();

    private final ShortSalePriceTestStatusMessage shortSalePriceTestStatusMessage = new ShortSalePriceTestStatusMessage();

    private final SecurityEventMessage securityEventMessage = new SecurityEventMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderModifyMessage orderModifyMessage = new OrderModifyMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final ClearBookMessage clearBookMessage = new ClearBookMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public IexTpMessageDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param iexTpMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char iexTpMessageType, DirectBuffer buffer, int offset, int end) {
        switch (iexTpMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'D':
                securityDirectoryMessage.wrap(buffer, offset, end);
                return securityDirectoryMessage;
            case 'H':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            case 'I':
                retailLiquidityIndicatorMessage.wrap(buffer, offset, end);
                return retailLiquidityIndicatorMessage;
            case 'O':
                operationalHaltStatusMessage.wrap(buffer, offset, end);
                return operationalHaltStatusMessage;
            case 'P':
                shortSalePriceTestStatusMessage.wrap(buffer, offset, end);
                return shortSalePriceTestStatusMessage;
            case 'E':
                securityEventMessage.wrap(buffer, offset, end);
                return securityEventMessage;
            case 'a':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'M':
                orderModifyMessage.wrap(buffer, offset, end);
                return orderModifyMessage;
            case 'R':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'L':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'T':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'B':
                tradeBreakMessage.wrap(buffer, offset, end);
                return tradeBreakMessage;
            case 'C':
                clearBookMessage.wrap(buffer, offset, end);
                return clearBookMessage;
            default:
                return null;
        }
    }
}
