package omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.dispatch;

import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.MwcbDeclineLevelMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.MwcbStatusMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.NextSharesQuotationMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.OperationalHaltMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.QuotationMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.types.Message;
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

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final MwcbDeclineLevelMessage mwcbDeclineLevelMessage = new MwcbDeclineLevelMessage();

    private final MwcbStatusMessage mwcbStatusMessage = new MwcbStatusMessage();

    private final OperationalHaltMessage operationalHaltMessage = new OperationalHaltMessage();

    private final QuotationMessage quotationMessage = new QuotationMessage();

    private final NextSharesQuotationMessage nextSharesQuotationMessage = new NextSharesQuotationMessage();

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
     * @throws omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2018.types.DecodeException when the bytes are too few for the message selected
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
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'V':
                mwcbDeclineLevelMessage.wrap(buffer, offset, end);
                return mwcbDeclineLevelMessage;
            case 'W':
                mwcbStatusMessage.wrap(buffer, offset, end);
                return mwcbStatusMessage;
            case 'h':
                operationalHaltMessage.wrap(buffer, offset, end);
                return operationalHaltMessage;
            case 'Q':
                quotationMessage.wrap(buffer, offset, end);
                return quotationMessage;
            case 'A':
                nextSharesQuotationMessage.wrap(buffer, offset, end);
                return nextSharesQuotationMessage;
            default:
                return null;
        }
    }
}
