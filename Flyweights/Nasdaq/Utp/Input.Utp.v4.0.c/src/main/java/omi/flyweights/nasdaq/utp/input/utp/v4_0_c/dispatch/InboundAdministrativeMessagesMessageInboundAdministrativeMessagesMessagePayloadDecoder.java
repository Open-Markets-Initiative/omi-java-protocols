package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.dispatch;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.AuctionCollarMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.GeneralAdministrativeMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.MarketCenterMassTradingActionMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.MarketCenterTradingActionMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.MarketClosedMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.MarketOpenMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.OpeningReferenceMidpointPriceMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.T1AdjustedClosingPriceMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Inbound Administrative Messages Message Payload selects by Inbound Administrative Messages Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class InboundAdministrativeMessagesMessageInboundAdministrativeMessagesMessagePayloadDecoder {

    private final GeneralAdministrativeMessage generalAdministrativeMessage = new GeneralAdministrativeMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final MarketCenterTradingActionMessage marketCenterTradingActionMessage = new MarketCenterTradingActionMessage();

    private final MarketCenterMassTradingActionMessage marketCenterMassTradingActionMessage = new MarketCenterMassTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final OpeningReferenceMidpointPriceMessage openingReferenceMidpointPriceMessage = new OpeningReferenceMidpointPriceMessage();

    private final T1AdjustedClosingPriceMessage t1AdjustedClosingPriceMessage = new T1AdjustedClosingPriceMessage();

    private final MarketOpenMessage marketOpenMessage = new MarketOpenMessage();

    private final MarketClosedMessage marketClosedMessage = new MarketClosedMessage();

    private final AuctionCollarMessage auctionCollarMessage = new AuctionCollarMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public InboundAdministrativeMessagesMessageInboundAdministrativeMessagesMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param inboundAdministrativeMessagesMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char inboundAdministrativeMessagesMessageType, DirectBuffer buffer, int offset, int end) {
        switch (inboundAdministrativeMessagesMessageType) {
            case 'A':
                generalAdministrativeMessage.wrap(buffer, offset, end);
                return generalAdministrativeMessage;
            case 'O':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'J':
                marketCenterTradingActionMessage.wrap(buffer, offset, end);
                return marketCenterTradingActionMessage;
            case 'U':
                marketCenterMassTradingActionMessage.wrap(buffer, offset, end);
                return marketCenterMassTradingActionMessage;
            case 'V':
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'M':
                openingReferenceMidpointPriceMessage.wrap(buffer, offset, end);
                return openingReferenceMidpointPriceMessage;
            case 'N':
                t1AdjustedClosingPriceMessage.wrap(buffer, offset, end);
                return t1AdjustedClosingPriceMessage;
            case 'X':
                marketOpenMessage.wrap(buffer, offset, end);
                return marketOpenMessage;
            case 'Y':
                marketClosedMessage.wrap(buffer, offset, end);
                return marketClosedMessage;
            case 'E':
                auctionCollarMessage.wrap(buffer, offset, end);
                return auctionCollarMessage;
            default:
                return null;
        }
    }
}
