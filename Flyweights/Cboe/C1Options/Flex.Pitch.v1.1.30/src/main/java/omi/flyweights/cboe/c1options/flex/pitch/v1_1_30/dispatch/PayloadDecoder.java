package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.dispatch;

import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.AuctionCancelMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.AuctionNotificationMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.AuctionTradeMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.ComplexFlexInstrumentDefinitionMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.DacAuctionNotificationMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.DacTradeMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.FlexInstrumentDefinitionMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.SymbolMappingMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.TimeMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.TradeLongMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.TradeShortMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final FlexInstrumentDefinitionMessage flexInstrumentDefinitionMessage = new FlexInstrumentDefinitionMessage();

    private final ComplexFlexInstrumentDefinitionMessage complexFlexInstrumentDefinitionMessage = new ComplexFlexInstrumentDefinitionMessage();

    private final AuctionNotificationMessage auctionNotificationMessage = new AuctionNotificationMessage();

    private final DacAuctionNotificationMessage dacAuctionNotificationMessage = new DacAuctionNotificationMessage();

    private final AuctionCancelMessage auctionCancelMessage = new AuctionCancelMessage();

    private final AuctionTradeMessage auctionTradeMessage = new AuctionTradeMessage();

    private final TradeLongMessage tradeLongMessage = new TradeLongMessage();

    private final TradeShortMessage tradeShortMessage = new TradeShortMessage();

    private final DacTradeMessage dacTradeMessage = new DacTradeMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final SymbolMappingMessage symbolMappingMessage = new SymbolMappingMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final EndOfSessionMessage endOfSessionMessage = new EndOfSessionMessage();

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
     * @throws omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 177L) {
            timeReferenceMessage.wrap(buffer, offset, end);
            return timeReferenceMessage;
        }
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 156L) {
            flexInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return flexInstrumentDefinitionMessage;
        }
        if (messageType == 155L) {
            complexFlexInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return complexFlexInstrumentDefinitionMessage;
        }
        if (messageType == 173L) {
            auctionNotificationMessage.wrap(buffer, offset, end);
            return auctionNotificationMessage;
        }
        if (messageType == 221L) {
            dacAuctionNotificationMessage.wrap(buffer, offset, end);
            return dacAuctionNotificationMessage;
        }
        if (messageType == 174L) {
            auctionCancelMessage.wrap(buffer, offset, end);
            return auctionCancelMessage;
        }
        if (messageType == 175L) {
            auctionTradeMessage.wrap(buffer, offset, end);
            return auctionTradeMessage;
        }
        if (messageType == 42L) {
            tradeLongMessage.wrap(buffer, offset, end);
            return tradeLongMessage;
        }
        if (messageType == 43L) {
            tradeShortMessage.wrap(buffer, offset, end);
            return tradeShortMessage;
        }
        if (messageType == 54L) {
            dacTradeMessage.wrap(buffer, offset, end);
            return dacTradeMessage;
        }
        if (messageType == 44L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 46L) {
            symbolMappingMessage.wrap(buffer, offset, end);
            return symbolMappingMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        return null;
    }
}
