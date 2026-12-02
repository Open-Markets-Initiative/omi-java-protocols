package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.dispatch;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.ModifyAccountCurrencySettingMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.ModifyAccountSettingsMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.ModifyLimitSettingsMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.ModifyMarketSegmentRestrictionMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application.ModifyOrderBookRestrictionMessage;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Unsequenced Message selects by Unsequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UnsequencedMessageDecoder {

    private final ModifyAccountSettingsMessage modifyAccountSettingsMessage = new ModifyAccountSettingsMessage();

    private final ModifyOrderBookRestrictionMessage modifyOrderBookRestrictionMessage = new ModifyOrderBookRestrictionMessage();

    private final ModifyMarketSegmentRestrictionMessage modifyMarketSegmentRestrictionMessage = new ModifyMarketSegmentRestrictionMessage();

    private final ModifyLimitSettingsMessage modifyLimitSettingsMessage = new ModifyLimitSettingsMessage();

    private final ModifyAccountCurrencySettingMessage modifyAccountCurrencySettingMessage = new ModifyAccountCurrencySettingMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public UnsequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param unsequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char unsequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (unsequencedMessageType) {
            case 'C':
                modifyAccountSettingsMessage.wrap(buffer, offset, end);
                return modifyAccountSettingsMessage;
            case 'R':
                modifyOrderBookRestrictionMessage.wrap(buffer, offset, end);
                return modifyOrderBookRestrictionMessage;
            case 'S':
                modifyMarketSegmentRestrictionMessage.wrap(buffer, offset, end);
                return modifyMarketSegmentRestrictionMessage;
            case 'L':
                modifyLimitSettingsMessage.wrap(buffer, offset, end);
                return modifyLimitSettingsMessage;
            case 'F':
                modifyAccountCurrencySettingMessage.wrap(buffer, offset, end);
                return modifyAccountCurrencySettingMessage;
            default:
                return null;
        }
    }
}
