package omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.dispatch;

import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.AddOrderMpidAttributionMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.AddOrderNoMpidAttributionMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.CrossTradeMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.LuldAuctionCollarMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.MarketParticipantPositionMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.MwcbDeclineLevelMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.MwcbStatusMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.NonCrossTradeMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.OperationalHaltMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.OrderDeleteMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.OrderReplaceMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.RetailInterestMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final MarketParticipantPositionMessage marketParticipantPositionMessage = new MarketParticipantPositionMessage();

    private final MwcbDeclineLevelMessage mwcbDeclineLevelMessage = new MwcbDeclineLevelMessage();

    private final MwcbStatusMessage mwcbStatusMessage = new MwcbStatusMessage();

    private final LuldAuctionCollarMessage luldAuctionCollarMessage = new LuldAuctionCollarMessage();

    private final OperationalHaltMessage operationalHaltMessage = new OperationalHaltMessage();

    private final AddOrderNoMpidAttributionMessage addOrderNoMpidAttributionMessage = new AddOrderNoMpidAttributionMessage();

    private final AddOrderMpidAttributionMessage addOrderMpidAttributionMessage = new AddOrderMpidAttributionMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final NonCrossTradeMessage nonCrossTradeMessage = new NonCrossTradeMessage();

    private final CrossTradeMessage crossTradeMessage = new CrossTradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final NetOrderImbalanceIndicatorMessage netOrderImbalanceIndicatorMessage = new NetOrderImbalanceIndicatorMessage();

    private final RetailInterestMessage retailInterestMessage = new RetailInterestMessage();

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
     * @throws omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'Y':
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'L':
                marketParticipantPositionMessage.wrap(buffer, offset, end);
                return marketParticipantPositionMessage;
            case 'V':
                mwcbDeclineLevelMessage.wrap(buffer, offset, end);
                return mwcbDeclineLevelMessage;
            case 'W':
                mwcbStatusMessage.wrap(buffer, offset, end);
                return mwcbStatusMessage;
            case 'J':
                luldAuctionCollarMessage.wrap(buffer, offset, end);
                return luldAuctionCollarMessage;
            case 'h':
                operationalHaltMessage.wrap(buffer, offset, end);
                return operationalHaltMessage;
            case 'A':
                addOrderNoMpidAttributionMessage.wrap(buffer, offset, end);
                return addOrderNoMpidAttributionMessage;
            case 'F':
                addOrderMpidAttributionMessage.wrap(buffer, offset, end);
                return addOrderMpidAttributionMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'P':
                nonCrossTradeMessage.wrap(buffer, offset, end);
                return nonCrossTradeMessage;
            case 'Q':
                crossTradeMessage.wrap(buffer, offset, end);
                return crossTradeMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'I':
                netOrderImbalanceIndicatorMessage.wrap(buffer, offset, end);
                return netOrderImbalanceIndicatorMessage;
            case 'N':
                retailInterestMessage.wrap(buffer, offset, end);
                return retailInterestMessage;
            default:
                return null;
        }
    }
}
