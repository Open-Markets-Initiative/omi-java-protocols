package omi.flyweights.asx.asxderivatives.t24.itch.v1_14.dispatch;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.AdHocTextMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.AnomalousOrderThresholdPublishMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.CustomMarketExecutedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.CustomMarketOrderDeletedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.CustomMarketOrderReplacedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.CustomMarketTradeMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.EquilibriumPriceAuctionInfoMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.FutureSymbolDirectoryMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.ImpliedOrderAddedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.ImpliedOrderDeletedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.ImpliedOrderReplacedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.MarketSettlementMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OpenHighLowLastTradeAdjustmentMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OptionSymbolDirectoryMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OrderAddedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OrderBookStateMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OrderDeletedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OrderExecutedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OrderReplacedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.OrderVolumeCancelledMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.RequestForQuoteMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.SpreadExecutedMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.SpreadSymbolDirectoryMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.SystemEventMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.TimeMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.TradeCancellationMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.TradeSpreadExecutionChainMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application.VolumeAndOpenInterestMessage;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeMessage timeMessage = new TimeMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final FutureSymbolDirectoryMessage futureSymbolDirectoryMessage = new FutureSymbolDirectoryMessage();

    private final SpreadSymbolDirectoryMessage spreadSymbolDirectoryMessage = new SpreadSymbolDirectoryMessage();

    private final OptionSymbolDirectoryMessage optionSymbolDirectoryMessage = new OptionSymbolDirectoryMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final OrderAddedMessage orderAddedMessage = new OrderAddedMessage();

    private final OrderReplacedMessage orderReplacedMessage = new OrderReplacedMessage();

    private final OrderVolumeCancelledMessage orderVolumeCancelledMessage = new OrderVolumeCancelledMessage();

    private final OrderDeletedMessage orderDeletedMessage = new OrderDeletedMessage();

    private final ImpliedOrderAddedMessage impliedOrderAddedMessage = new ImpliedOrderAddedMessage();

    private final ImpliedOrderReplacedMessage impliedOrderReplacedMessage = new ImpliedOrderReplacedMessage();

    private final ImpliedOrderDeletedMessage impliedOrderDeletedMessage = new ImpliedOrderDeletedMessage();

    private final CustomMarketOrderReplacedMessage customMarketOrderReplacedMessage = new CustomMarketOrderReplacedMessage();

    private final CustomMarketOrderDeletedMessage customMarketOrderDeletedMessage = new CustomMarketOrderDeletedMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final SpreadExecutedMessage spreadExecutedMessage = new SpreadExecutedMessage();

    private final TradeSpreadExecutionChainMessage tradeSpreadExecutionChainMessage = new TradeSpreadExecutionChainMessage();

    private final CustomMarketExecutedMessage customMarketExecutedMessage = new CustomMarketExecutedMessage();

    private final CustomMarketTradeMessage customMarketTradeMessage = new CustomMarketTradeMessage();

    private final TradeCancellationMessage tradeCancellationMessage = new TradeCancellationMessage();

    private final EquilibriumPriceAuctionInfoMessage equilibriumPriceAuctionInfoMessage = new EquilibriumPriceAuctionInfoMessage();

    private final OpenHighLowLastTradeAdjustmentMessage openHighLowLastTradeAdjustmentMessage = new OpenHighLowLastTradeAdjustmentMessage();

    private final MarketSettlementMessage marketSettlementMessage = new MarketSettlementMessage();

    private final AdHocTextMessage adHocTextMessage = new AdHocTextMessage();

    private final RequestForQuoteMessage requestForQuoteMessage = new RequestForQuoteMessage();

    private final AnomalousOrderThresholdPublishMessage anomalousOrderThresholdPublishMessage = new AnomalousOrderThresholdPublishMessage();

    private final VolumeAndOpenInterestMessage volumeAndOpenInterestMessage = new VolumeAndOpenInterestMessage();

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
     * @throws omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                timeMessage.wrap(buffer, offset, end);
                return timeMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'f':
                futureSymbolDirectoryMessage.wrap(buffer, offset, end);
                return futureSymbolDirectoryMessage;
            case 'g':
                spreadSymbolDirectoryMessage.wrap(buffer, offset, end);
                return spreadSymbolDirectoryMessage;
            case 'h':
                optionSymbolDirectoryMessage.wrap(buffer, offset, end);
                return optionSymbolDirectoryMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                orderAddedMessage.wrap(buffer, offset, end);
                return orderAddedMessage;
            case 'U':
                orderReplacedMessage.wrap(buffer, offset, end);
                return orderReplacedMessage;
            case 'X':
                orderVolumeCancelledMessage.wrap(buffer, offset, end);
                return orderVolumeCancelledMessage;
            case 'D':
                orderDeletedMessage.wrap(buffer, offset, end);
                return orderDeletedMessage;
            case 'j':
                impliedOrderAddedMessage.wrap(buffer, offset, end);
                return impliedOrderAddedMessage;
            case 'l':
                impliedOrderReplacedMessage.wrap(buffer, offset, end);
                return impliedOrderReplacedMessage;
            case 'k':
                impliedOrderDeletedMessage.wrap(buffer, offset, end);
                return impliedOrderDeletedMessage;
            case 'n':
                customMarketOrderReplacedMessage.wrap(buffer, offset, end);
                return customMarketOrderReplacedMessage;
            case 'r':
                customMarketOrderDeletedMessage.wrap(buffer, offset, end);
                return customMarketOrderDeletedMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'e':
                spreadExecutedMessage.wrap(buffer, offset, end);
                return spreadExecutedMessage;
            case 'P':
                tradeSpreadExecutionChainMessage.wrap(buffer, offset, end);
                return tradeSpreadExecutionChainMessage;
            case 'u':
                customMarketExecutedMessage.wrap(buffer, offset, end);
                return customMarketExecutedMessage;
            case 'p':
                customMarketTradeMessage.wrap(buffer, offset, end);
                return customMarketTradeMessage;
            case 'B':
                tradeCancellationMessage.wrap(buffer, offset, end);
                return tradeCancellationMessage;
            case 'Z':
                equilibriumPriceAuctionInfoMessage.wrap(buffer, offset, end);
                return equilibriumPriceAuctionInfoMessage;
            case 't':
                openHighLowLastTradeAdjustmentMessage.wrap(buffer, offset, end);
                return openHighLowLastTradeAdjustmentMessage;
            case 'Y':
                marketSettlementMessage.wrap(buffer, offset, end);
                return marketSettlementMessage;
            case 'x':
                adHocTextMessage.wrap(buffer, offset, end);
                return adHocTextMessage;
            case 'q':
                requestForQuoteMessage.wrap(buffer, offset, end);
                return requestForQuoteMessage;
            case 'W':
                anomalousOrderThresholdPublishMessage.wrap(buffer, offset, end);
                return anomalousOrderThresholdPublishMessage;
            case 'V':
                volumeAndOpenInterestMessage.wrap(buffer, offset, end);
                return volumeAndOpenInterestMessage;
            default:
                return null;
        }
    }
}
