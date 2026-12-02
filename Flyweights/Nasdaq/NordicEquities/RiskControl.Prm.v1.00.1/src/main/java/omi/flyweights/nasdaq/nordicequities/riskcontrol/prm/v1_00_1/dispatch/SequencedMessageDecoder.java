package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.dispatch;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.AccountCurrencySettingResponseMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.AccountQueryResponseMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.AccountRateBreachMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.AccountSettingsResponseMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.AccumulatedValuesMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.ApiPortRateBreachMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.LimitSettingsResponseMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.MarketSegmentRestrictionResponseMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.OrderBookRestrictionResponseMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.RejectMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final AccountQueryResponseMessage accountQueryResponseMessage = new AccountQueryResponseMessage();

    private final AccountSettingsResponseMessage accountSettingsResponseMessage = new AccountSettingsResponseMessage();

    private final OrderBookRestrictionResponseMessage orderBookRestrictionResponseMessage = new OrderBookRestrictionResponseMessage();

    private final MarketSegmentRestrictionResponseMessage marketSegmentRestrictionResponseMessage = new MarketSegmentRestrictionResponseMessage();

    private final LimitSettingsResponseMessage limitSettingsResponseMessage = new LimitSettingsResponseMessage();

    private final AccountCurrencySettingResponseMessage accountCurrencySettingResponseMessage = new AccountCurrencySettingResponseMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final ApiPortRateBreachMessage apiPortRateBreachMessage = new ApiPortRateBreachMessage();

    private final AccountRateBreachMessage accountRateBreachMessage = new AccountRateBreachMessage();

    private final AccumulatedValuesMessage accumulatedValuesMessage = new AccumulatedValuesMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'Q':
                accountQueryResponseMessage.wrap(buffer, offset, end);
                return accountQueryResponseMessage;
            case 'C':
                accountSettingsResponseMessage.wrap(buffer, offset, end);
                return accountSettingsResponseMessage;
            case 'R':
                orderBookRestrictionResponseMessage.wrap(buffer, offset, end);
                return orderBookRestrictionResponseMessage;
            case 'S':
                marketSegmentRestrictionResponseMessage.wrap(buffer, offset, end);
                return marketSegmentRestrictionResponseMessage;
            case 'L':
                limitSettingsResponseMessage.wrap(buffer, offset, end);
                return limitSettingsResponseMessage;
            case 'F':
                accountCurrencySettingResponseMessage.wrap(buffer, offset, end);
                return accountCurrencySettingResponseMessage;
            case 'J':
                rejectMessage.wrap(buffer, offset, end);
                return rejectMessage;
            case 'P':
                apiPortRateBreachMessage.wrap(buffer, offset, end);
                return apiPortRateBreachMessage;
            case 'B':
                accountRateBreachMessage.wrap(buffer, offset, end);
                return accountRateBreachMessage;
            case 'V':
                accumulatedValuesMessage.wrap(buffer, offset, end);
                return accumulatedValuesMessage;
            default:
                return null;
        }
    }
}
