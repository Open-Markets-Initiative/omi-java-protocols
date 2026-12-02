package omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.dispatch;

import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.ConsolidatedQuotationMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.IpoQuotingPeriodUpdate;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.MwcbDeclineLevelMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.MwcbStatusMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.OperationalHaltMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.RegShoRestrictionMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.RetailPriceImprovementMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final ConsolidatedQuotationMessage consolidatedQuotationMessage = new ConsolidatedQuotationMessage();

    private final RetailPriceImprovementMessage retailPriceImprovementMessage = new RetailPriceImprovementMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final RegShoRestrictionMessage regShoRestrictionMessage = new RegShoRestrictionMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final MwcbDeclineLevelMessage mwcbDeclineLevelMessage = new MwcbDeclineLevelMessage();

    private final MwcbStatusMessage mwcbStatusMessage = new MwcbStatusMessage();

    private final IpoQuotingPeriodUpdate ipoQuotingPeriodUpdate = new IpoQuotingPeriodUpdate();

    private final OperationalHaltMessage operationalHaltMessage = new OperationalHaltMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'Q':
                consolidatedQuotationMessage.wrap(buffer, offset, end);
                return consolidatedQuotationMessage;
            case 'N':
                retailPriceImprovementMessage.wrap(buffer, offset, end);
                return retailPriceImprovementMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'Y':
                regShoRestrictionMessage.wrap(buffer, offset, end);
                return regShoRestrictionMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'V':
                mwcbDeclineLevelMessage.wrap(buffer, offset, end);
                return mwcbDeclineLevelMessage;
            case 'W':
                mwcbStatusMessage.wrap(buffer, offset, end);
                return mwcbStatusMessage;
            case 'K':
                ipoQuotingPeriodUpdate.wrap(buffer, offset, end);
                return ipoQuotingPeriodUpdate;
            case 'h':
                operationalHaltMessage.wrap(buffer, offset, end);
                return operationalHaltMessage;
            default:
                return null;
        }
    }
}
