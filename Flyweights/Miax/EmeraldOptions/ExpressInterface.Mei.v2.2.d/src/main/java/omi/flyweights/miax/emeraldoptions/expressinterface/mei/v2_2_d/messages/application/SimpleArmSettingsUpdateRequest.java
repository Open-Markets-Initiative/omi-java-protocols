package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.messages.application;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums.Action;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Message;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.TextView;

/**
 * Represents the SimpleArmSettingsUpdateRequest message from the ExpressInterface protocol.
 *
 * <p>
 * Firms can use this message format to set up their ARM protection settings for each session. Changes to these settings can be made throughout the day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleArmSettingsUpdateRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Arm Settings Update Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 8;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 9;

    /**
     * Where {@link #allowableEngagementPercentage()} starts, from the message's start.
     */
    public static final int ALLOWABLE_ENGAGEMENT_PERCENTAGE_OFFSET = 20;

    /**
     * Where {@link #countingPeriod()} starts, from the message's start.
     */
    public static final int COUNTING_PERIOD_OFFSET = 24;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleArmSettingsUpdateRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Action
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Action
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * Stock Symbol for the option.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Percentage of quote size at which the Market Maker wants Emerald to trigger ARM protection for this underlying. Please refer to the rules for details of ARM. Maximum value is 65,535 (65,535%). See note below on minimum value.
     *
     * @return the value
     */
    public long allowableEngagementPercentage() {
        return Codec.getIntLE(buffer, offset + ALLOWABLE_ENGAGEMENT_PERCENTAGE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Duration (in number of milliseconds) in which Engagement percentage is calculated in order to determine if the MPID should be put on ARM protection for this underlying. Allowable Range: 100 to 15,000 milliseconds Must be a multiple of 100 milliseconds.
     *
     * @return the value
     */
    public int countingPeriod() {
        return Codec.getShortLE(buffer, offset + COUNTING_PERIOD_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", allowableEngagementPercentage=").append(allowableEngagementPercentage());
        builder.append(", countingPeriod=").append(countingPeriod());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
