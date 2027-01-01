package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.dispatch;

import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.AggregateOrderBookUpdateMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.BrokerQueueMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.ClosingPriceMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.CurrencyRateMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.DisasterRecoverySignalMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.IndicativeEquilibriumPriceMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.LiquidityProviderMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.LogonMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.LogonResponseMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.MarketDefinitionMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.MarketTurnoverMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.NominalPriceMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.OrderImbalanceMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.ReferencePriceMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.RefreshCompleteMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.RetransmissionRequestMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.RetransmissionResponseMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.SecurityDefinitionMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.SecurityStatusMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.SequenceResetMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.StatisticsMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.TradeTickerMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.TradingSessionStatusMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.VcmTriggerMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.messages.application.YieldMessage;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final AggregateOrderBookUpdateMessage aggregateOrderBookUpdateMessage = new AggregateOrderBookUpdateMessage();

    private final BrokerQueueMessage brokerQueueMessage = new BrokerQueueMessage();

    private final ClosingPriceMessage closingPriceMessage = new ClosingPriceMessage();

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    private final DisasterRecoverySignalMessage disasterRecoverySignalMessage = new DisasterRecoverySignalMessage();

    private final IndicativeEquilibriumPriceMessage indicativeEquilibriumPriceMessage = new IndicativeEquilibriumPriceMessage();

    private final NominalPriceMessage nominalPriceMessage = new NominalPriceMessage();

    private final OrderImbalanceMessage orderImbalanceMessage = new OrderImbalanceMessage();

    private final MarketDefinitionMessage marketDefinitionMessage = new MarketDefinitionMessage();

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final LiquidityProviderMessage liquidityProviderMessage = new LiquidityProviderMessage();

    private final CurrencyRateMessage currencyRateMessage = new CurrencyRateMessage();

    private final ReferencePriceMessage referencePriceMessage = new ReferencePriceMessage();

    private final RefreshCompleteMessage refreshCompleteMessage = new RefreshCompleteMessage();

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonResponseMessage logonResponseMessage = new LogonResponseMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RetransmissionResponseMessage retransmissionResponseMessage = new RetransmissionResponseMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final MarketTurnoverMessage marketTurnoverMessage = new MarketTurnoverMessage();

    private final YieldMessage yieldMessage = new YieldMessage();

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final TradeTickerMessage tradeTickerMessage = new TradeTickerMessage();

    private final VcmTriggerMessage vcmTriggerMessage = new VcmTriggerMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_46.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 53L) {
            aggregateOrderBookUpdateMessage.wrap(buffer, offset, end);
            return aggregateOrderBookUpdateMessage;
        }
        if (msgType == 54L) {
            brokerQueueMessage.wrap(buffer, offset, end);
            return brokerQueueMessage;
        }
        if (msgType == 62L) {
            closingPriceMessage.wrap(buffer, offset, end);
            return closingPriceMessage;
        }
        if (msgType == 100L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        if (msgType == 105L) {
            disasterRecoverySignalMessage.wrap(buffer, offset, end);
            return disasterRecoverySignalMessage;
        }
        if (msgType == 41L) {
            indicativeEquilibriumPriceMessage.wrap(buffer, offset, end);
            return indicativeEquilibriumPriceMessage;
        }
        if (msgType == 40L) {
            nominalPriceMessage.wrap(buffer, offset, end);
            return nominalPriceMessage;
        }
        if (msgType == 56L) {
            orderImbalanceMessage.wrap(buffer, offset, end);
            return orderImbalanceMessage;
        }
        if (msgType == 10L) {
            marketDefinitionMessage.wrap(buffer, offset, end);
            return marketDefinitionMessage;
        }
        if (msgType == 11L) {
            securityDefinitionMessage.wrap(buffer, offset, end);
            return securityDefinitionMessage;
        }
        if (msgType == 13L) {
            liquidityProviderMessage.wrap(buffer, offset, end);
            return liquidityProviderMessage;
        }
        if (msgType == 14L) {
            currencyRateMessage.wrap(buffer, offset, end);
            return currencyRateMessage;
        }
        if (msgType == 43L) {
            referencePriceMessage.wrap(buffer, offset, end);
            return referencePriceMessage;
        }
        if (msgType == 203L) {
            refreshCompleteMessage.wrap(buffer, offset, end);
            return refreshCompleteMessage;
        }
        if (msgType == 101L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (msgType == 102L) {
            logonResponseMessage.wrap(buffer, offset, end);
            return logonResponseMessage;
        }
        if (msgType == 201L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (msgType == 202L) {
            retransmissionResponseMessage.wrap(buffer, offset, end);
            return retransmissionResponseMessage;
        }
        if (msgType == 60L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (msgType == 61L) {
            marketTurnoverMessage.wrap(buffer, offset, end);
            return marketTurnoverMessage;
        }
        if (msgType == 44L) {
            yieldMessage.wrap(buffer, offset, end);
            return yieldMessage;
        }
        if (msgType == 20L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (msgType == 21L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (msgType == 52L) {
            tradeTickerMessage.wrap(buffer, offset, end);
            return tradeTickerMessage;
        }
        if (msgType == 23L) {
            vcmTriggerMessage.wrap(buffer, offset, end);
            return vcmTriggerMessage;
        }
        return null;
    }
}
