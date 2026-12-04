package omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.dispatch;

import java.util.Optional;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.AddOddLotOrderMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.AddOrderMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.AggregateOrderBookUpdateMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.BrokerQueueMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.ClosingPriceMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.CurrencyRateMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.DeleteOddLotOrderMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.DeleteOrderMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.DisasterRecoverySignalMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.IndexDataMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.IndexDefinitionMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.IndicativeEquilibriumPriceMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.LiquidityProviderMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.LogonMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.LogonResponseMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.MarketDefinitionMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.MarketTurnoverMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.ModifyOrderMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.NominalPriceMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.OrderImbalanceMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.ReferencePriceMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.RefreshCompleteMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.RetransmissionRequestMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.RetransmissionResponseMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.SecurityDefinitionMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.SecurityStatusMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.SequenceResetMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.StatisticsMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.StockConnectDailyQuotaBalanceMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.StockConnectMarketTurnoverMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.TradeCancelMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.TradeMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.TradeTickerMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.TradingSessionStatusMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.VcmTriggerMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application.YieldMessage;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.Message;

/**
 * Selects the message a Payload branch holds by its Msg Type.
 *
 * <p>Messages it may select that this library does not decode: NewsMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Msg Type selects.
     *
     * @param msgType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long msgType, byte[] data, int offset, int end) {
        Message message;
        if (msgType == 33L) {
            message = new AddOddLotOrderMessage();
        } else if (msgType == 30L) {
            message = new AddOrderMessage();
        } else if (msgType == 53L) {
            message = new AggregateOrderBookUpdateMessage();
        } else if (msgType == 54L) {
            message = new BrokerQueueMessage();
        } else if (msgType == 62L) {
            message = new ClosingPriceMessage();
        } else if (msgType == 100L) {
            message = new SequenceResetMessage();
        } else if (msgType == 105L) {
            message = new DisasterRecoverySignalMessage();
        } else if (msgType == 34L) {
            message = new DeleteOddLotOrderMessage();
        } else if (msgType == 32L) {
            message = new DeleteOrderMessage();
        } else if (msgType == 70L) {
            message = new IndexDefinitionMessage();
        } else if (msgType == 71L) {
            message = new IndexDataMessage();
        } else if (msgType == 41L) {
            message = new IndicativeEquilibriumPriceMessage();
        } else if (msgType == 31L) {
            message = new ModifyOrderMessage();
        } else if (msgType == 40L) {
            message = new NominalPriceMessage();
        } else if (msgType == 56L) {
            message = new OrderImbalanceMessage();
        } else if (msgType == 10L) {
            message = new MarketDefinitionMessage();
        } else if (msgType == 11L) {
            message = new SecurityDefinitionMessage();
        } else if (msgType == 13L) {
            message = new LiquidityProviderMessage();
        } else if (msgType == 14L) {
            message = new CurrencyRateMessage();
        } else if (msgType == 43L) {
            message = new ReferencePriceMessage();
        } else if (msgType == 203L) {
            message = new RefreshCompleteMessage();
        } else if (msgType == 101L) {
            message = new LogonMessage();
        } else if (msgType == 102L) {
            message = new LogonResponseMessage();
        } else if (msgType == 201L) {
            message = new RetransmissionRequestMessage();
        } else if (msgType == 202L) {
            message = new RetransmissionResponseMessage();
        } else if (msgType == 60L) {
            message = new StatisticsMessage();
        } else if (msgType == 61L) {
            message = new MarketTurnoverMessage();
        } else if (msgType == 44L) {
            message = new YieldMessage();
        } else if (msgType == 20L) {
            message = new TradingSessionStatusMessage();
        } else if (msgType == 21L) {
            message = new SecurityStatusMessage();
        } else if (msgType == 80L) {
            message = new StockConnectDailyQuotaBalanceMessage();
        } else if (msgType == 81L) {
            message = new StockConnectMarketTurnoverMessage();
        } else if (msgType == 50L) {
            message = new TradeMessage();
        } else if (msgType == 51L) {
            message = new TradeCancelMessage();
        } else if (msgType == 52L) {
            message = new TradeTickerMessage();
        } else if (msgType == 23L) {
            message = new VcmTriggerMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
