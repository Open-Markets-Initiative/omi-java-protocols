package omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.dispatch;

import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.BboQuotationMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.IpoQuotingPeriodUpdateMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.MwcbBreachMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.MwcbDeclineLevelMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.OperationalHaltMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.PriceImprovementMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.RegShoRestrictionMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.Message;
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

    private final RegShoRestrictionMessage regShoRestrictionMessage = new RegShoRestrictionMessage();

    private final MwcbDeclineLevelMessage mwcbDeclineLevelMessage = new MwcbDeclineLevelMessage();

    private final MwcbBreachMessage mwcbBreachMessage = new MwcbBreachMessage();

    private final OperationalHaltMessage operationalHaltMessage = new OperationalHaltMessage();

    private final BboQuotationMessage bboQuotationMessage = new BboQuotationMessage();

    private final PriceImprovementMessage priceImprovementMessage = new PriceImprovementMessage();

    private final IpoQuotingPeriodUpdateMessage ipoQuotingPeriodUpdateMessage = new IpoQuotingPeriodUpdateMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.DecodeException when the bytes are too few for the message selected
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
                regShoRestrictionMessage.wrap(buffer, offset, end);
                return regShoRestrictionMessage;
            case 'V':
                mwcbDeclineLevelMessage.wrap(buffer, offset, end);
                return mwcbDeclineLevelMessage;
            case 'W':
                mwcbBreachMessage.wrap(buffer, offset, end);
                return mwcbBreachMessage;
            case 'h':
                operationalHaltMessage.wrap(buffer, offset, end);
                return operationalHaltMessage;
            case 'Q':
                bboQuotationMessage.wrap(buffer, offset, end);
                return bboQuotationMessage;
            case 'N':
                priceImprovementMessage.wrap(buffer, offset, end);
                return priceImprovementMessage;
            case 'K':
                ipoQuotingPeriodUpdateMessage.wrap(buffer, offset, end);
                return ipoQuotingPeriodUpdateMessage;
            default:
                return null;
        }
    }
}
