package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.dispatch;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.AddOrderMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.AnomalousOrderThresholdPublishMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.AuctionOrderExecutedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.CombinationOrderExecutedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.CombinationTradeExecutedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.EndOfBusinessTradeDateMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.EquilibriumPriceMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.FutureSymbolDirectoryMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.ImpliedOrderAddedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.ImpliedOrderDeletedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.ImpliedOrderReplacedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.MarketSettlementMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.OpenHighLowLastTradeAdjustmentMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.OptionsSymbolDirectoryMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.OrderBookStateMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.OrderDeletedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.OrderExecutedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.OrderVolumeCancelledMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.RequestForQuoteMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.SecondsMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.TextMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.TradeCancellationMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.TradeExecutedMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application.VolumeAndOpenInterestMessage;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final EndOfBusinessTradeDateMessage endOfBusinessTradeDateMessage = new EndOfBusinessTradeDateMessage();

    private final FutureSymbolDirectoryMessage futureSymbolDirectoryMessage = new FutureSymbolDirectoryMessage();

    private final OptionsSymbolDirectoryMessage optionsSymbolDirectoryMessage = new OptionsSymbolDirectoryMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderVolumeCancelledMessage orderVolumeCancelledMessage = new OrderVolumeCancelledMessage();

    private final OrderDeletedMessage orderDeletedMessage = new OrderDeletedMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final AuctionOrderExecutedMessage auctionOrderExecutedMessage = new AuctionOrderExecutedMessage();

    private final CombinationOrderExecutedMessage combinationOrderExecutedMessage = new CombinationOrderExecutedMessage();

    private final ImpliedOrderAddedMessage impliedOrderAddedMessage = new ImpliedOrderAddedMessage();

    private final ImpliedOrderReplacedMessage impliedOrderReplacedMessage = new ImpliedOrderReplacedMessage();

    private final ImpliedOrderDeletedMessage impliedOrderDeletedMessage = new ImpliedOrderDeletedMessage();

    private final TradeExecutedMessage tradeExecutedMessage = new TradeExecutedMessage();

    private final CombinationTradeExecutedMessage combinationTradeExecutedMessage = new CombinationTradeExecutedMessage();

    private final TradeCancellationMessage tradeCancellationMessage = new TradeCancellationMessage();

    private final EquilibriumPriceMessage equilibriumPriceMessage = new EquilibriumPriceMessage();

    private final OpenHighLowLastTradeAdjustmentMessage openHighLowLastTradeAdjustmentMessage = new OpenHighLowLastTradeAdjustmentMessage();

    private final MarketSettlementMessage marketSettlementMessage = new MarketSettlementMessage();

    private final TextMessage textMessage = new TextMessage();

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
     * @throws omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'S':
                endOfBusinessTradeDateMessage.wrap(buffer, offset, end);
                return endOfBusinessTradeDateMessage;
            case 'f':
                futureSymbolDirectoryMessage.wrap(buffer, offset, end);
                return futureSymbolDirectoryMessage;
            case 'h':
                optionsSymbolDirectoryMessage.wrap(buffer, offset, end);
                return optionsSymbolDirectoryMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'X':
                orderVolumeCancelledMessage.wrap(buffer, offset, end);
                return orderVolumeCancelledMessage;
            case 'D':
                orderDeletedMessage.wrap(buffer, offset, end);
                return orderDeletedMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                auctionOrderExecutedMessage.wrap(buffer, offset, end);
                return auctionOrderExecutedMessage;
            case 'e':
                combinationOrderExecutedMessage.wrap(buffer, offset, end);
                return combinationOrderExecutedMessage;
            case 'j':
                impliedOrderAddedMessage.wrap(buffer, offset, end);
                return impliedOrderAddedMessage;
            case 'l':
                impliedOrderReplacedMessage.wrap(buffer, offset, end);
                return impliedOrderReplacedMessage;
            case 'k':
                impliedOrderDeletedMessage.wrap(buffer, offset, end);
                return impliedOrderDeletedMessage;
            case 'P':
                tradeExecutedMessage.wrap(buffer, offset, end);
                return tradeExecutedMessage;
            case 'p':
                combinationTradeExecutedMessage.wrap(buffer, offset, end);
                return combinationTradeExecutedMessage;
            case 'B':
                tradeCancellationMessage.wrap(buffer, offset, end);
                return tradeCancellationMessage;
            case 'Z':
                equilibriumPriceMessage.wrap(buffer, offset, end);
                return equilibriumPriceMessage;
            case 't':
                openHighLowLastTradeAdjustmentMessage.wrap(buffer, offset, end);
                return openHighLowLastTradeAdjustmentMessage;
            case 'Y':
                marketSettlementMessage.wrap(buffer, offset, end);
                return marketSettlementMessage;
            case 'x':
                textMessage.wrap(buffer, offset, end);
                return textMessage;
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
