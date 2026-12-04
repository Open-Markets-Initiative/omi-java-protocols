package omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.dispatch;

import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.BestQuoteUpdateMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.CboeMarketStatusMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.CboeOneLoginMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.ClearQuoteMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.FractionalEndOfDaySummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.FractionalSymbolSummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.FractionalTradeBreakMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.FractionalTradeMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.LoginResponseMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.OpeningClosingPriceMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.ReplayCompleteMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.RpiMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final CboeOneLoginMessage cboeOneLoginMessage = new CboeOneLoginMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final ReplayCompleteMessage replayCompleteMessage = new ReplayCompleteMessage();

    private final ClearQuoteMessage clearQuoteMessage = new ClearQuoteMessage();

    private final FractionalSymbolSummaryMessage fractionalSymbolSummaryMessage = new FractionalSymbolSummaryMessage();

    private final BestQuoteUpdateMessage bestQuoteUpdateMessage = new BestQuoteUpdateMessage();

    private final CboeMarketStatusMessage cboeMarketStatusMessage = new CboeMarketStatusMessage();

    private final RpiMessage rpiMessage = new RpiMessage();

    private final FractionalTradeMessage fractionalTradeMessage = new FractionalTradeMessage();

    private final FractionalTradeBreakMessage fractionalTradeBreakMessage = new FractionalTradeBreakMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final OpeningClosingPriceMessage openingClosingPriceMessage = new OpeningClosingPriceMessage();

    private final FractionalEndOfDaySummaryMessage fractionalEndOfDaySummaryMessage = new FractionalEndOfDaySummaryMessage();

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
     * @throws omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 160L) {
            cboeOneLoginMessage.wrap(buffer, offset, end);
            return cboeOneLoginMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 161L) {
            replayCompleteMessage.wrap(buffer, offset, end);
            return replayCompleteMessage;
        }
        if (messageType == 162L) {
            clearQuoteMessage.wrap(buffer, offset, end);
            return clearQuoteMessage;
        }
        if (messageType == 231L) {
            fractionalSymbolSummaryMessage.wrap(buffer, offset, end);
            return fractionalSymbolSummaryMessage;
        }
        if (messageType == 165L) {
            bestQuoteUpdateMessage.wrap(buffer, offset, end);
            return bestQuoteUpdateMessage;
        }
        if (messageType == 166L) {
            cboeMarketStatusMessage.wrap(buffer, offset, end);
            return cboeMarketStatusMessage;
        }
        if (messageType == 168L) {
            rpiMessage.wrap(buffer, offset, end);
            return rpiMessage;
        }
        if (messageType == 232L) {
            fractionalTradeMessage.wrap(buffer, offset, end);
            return fractionalTradeMessage;
        }
        if (messageType == 233L) {
            fractionalTradeBreakMessage.wrap(buffer, offset, end);
            return fractionalTradeBreakMessage;
        }
        if (messageType == 171L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 176L) {
            openingClosingPriceMessage.wrap(buffer, offset, end);
            return openingClosingPriceMessage;
        }
        if (messageType == 234L) {
            fractionalEndOfDaySummaryMessage.wrap(buffer, offset, end);
            return fractionalEndOfDaySummaryMessage;
        }
        return null;
    }
}
