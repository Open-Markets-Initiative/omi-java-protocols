package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.dispatch;

import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.AddOrderMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.CurrencyRateMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.DeleteOrderMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.DisasterRecoverySignalMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.IndicativeEquilibriumPriceMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.LiquidityProviderMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.LogonMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.LogonResponseMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.MarketDefinitionMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.ModifyOrderMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.OrderImbalanceMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.ReferencePriceMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.RefreshCompleteMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.RetransmissionRequestMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.RetransmissionResponseMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.SecurityDefinitionMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.SecurityStatusMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.SequenceResetMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.TradeCancelMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.TradeMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.TradingSessionStatusMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application.VcmTriggerMessage;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    private final DisasterRecoverySignalMessage disasterRecoverySignalMessage = new DisasterRecoverySignalMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final IndicativeEquilibriumPriceMessage indicativeEquilibriumPriceMessage = new IndicativeEquilibriumPriceMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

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

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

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
     * @throws omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 30L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (msgType == 100L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        if (msgType == 105L) {
            disasterRecoverySignalMessage.wrap(buffer, offset, end);
            return disasterRecoverySignalMessage;
        }
        if (msgType == 32L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (msgType == 41L) {
            indicativeEquilibriumPriceMessage.wrap(buffer, offset, end);
            return indicativeEquilibriumPriceMessage;
        }
        if (msgType == 31L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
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
        if (msgType == 20L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (msgType == 21L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (msgType == 50L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (msgType == 51L) {
            tradeCancelMessage.wrap(buffer, offset, end);
            return tradeCancelMessage;
        }
        if (msgType == 23L) {
            vcmTriggerMessage.wrap(buffer, offset, end);
            return vcmTriggerMessage;
        }
        return null;
    }
}
