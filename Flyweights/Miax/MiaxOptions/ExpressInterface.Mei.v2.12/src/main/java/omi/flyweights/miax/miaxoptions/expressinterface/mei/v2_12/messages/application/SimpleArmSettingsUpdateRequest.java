package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.messages.application;

import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.enums.Action;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.types.Codec;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.types.Flyweight;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.types.Message;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.types.TextView;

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
    public static final int BYTE_LENGTH = 54;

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

    /**
     * Where {@link #marketMakerOriginMultiplier()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_ORIGIN_MULTIPLIER_OFFSET = 26;

    /**
     * Where {@link #awayMarketMakerOriginMultiplier()} starts, from the message's start.
     */
    public static final int AWAY_MARKET_MAKER_ORIGIN_MULTIPLIER_OFFSET = 28;

    /**
     * Where {@link #brokerDealerOriginMultiplier()} starts, from the message's start.
     */
    public static final int BROKER_DEALER_ORIGIN_MULTIPLIER_OFFSET = 30;

    /**
     * Where {@link #firmOriginMultiplier()} starts, from the message's start.
     */
    public static final int FIRM_ORIGIN_MULTIPLIER_OFFSET = 32;

    /**
     * Where {@link #priorityCustomerOriginMultiplier()} starts, from the message's start.
     */
    public static final int PRIORITY_CUSTOMER_ORIGIN_MULTIPLIER_OFFSET = 34;

    /**
     * Where {@link #nonPriorityCustomerOriginMultiplier()} starts, from the message's start.
     */
    public static final int NON_PRIORITY_CUSTOMER_ORIGIN_MULTIPLIER_OFFSET = 36;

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
     * MIAX assigned ID of the Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * MIAX assigned ID of the Market Maker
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
     * Percentage of quote size at which the Market Maker wants MIAX to trigger ARM protection for this underlying. Please refer to the rules for details of ARM. Maximum value is 65,535 (65,535%). See note below on minimum value.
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

    /**
     * Contra side Market Maker Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the value
     */
    public int marketMakerOriginMultiplier() {
        return Codec.getShortLE(buffer, offset + MARKET_MAKER_ORIGIN_MULTIPLIER_OFFSET) & 0xFFFF;
    }

    /**
     * Contra side Away Market Maker Origin Multiplier. Valid values range: Please see Regulatory Circular
     *
     * @return the value
     */
    public int awayMarketMakerOriginMultiplier() {
        return Codec.getShortLE(buffer, offset + AWAY_MARKET_MAKER_ORIGIN_MULTIPLIER_OFFSET) & 0xFFFF;
    }

    /**
     * Contra side Broker Dealer Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the value
     */
    public int brokerDealerOriginMultiplier() {
        return Codec.getShortLE(buffer, offset + BROKER_DEALER_ORIGIN_MULTIPLIER_OFFSET) & 0xFFFF;
    }

    /**
     * Contra side Firm Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the value
     */
    public int firmOriginMultiplier() {
        return Codec.getShortLE(buffer, offset + FIRM_ORIGIN_MULTIPLIER_OFFSET) & 0xFFFF;
    }

    /**
     * Contra side Priority Customer Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the value
     */
    public int priorityCustomerOriginMultiplier() {
        return Codec.getShortLE(buffer, offset + PRIORITY_CUSTOMER_ORIGIN_MULTIPLIER_OFFSET) & 0xFFFF;
    }

    /**
     * Contra side Non-Priority Customer Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the value
     */
    public int nonPriorityCustomerOriginMultiplier() {
        return Codec.getShortLE(buffer, offset + NON_PRIORITY_CUSTOMER_ORIGIN_MULTIPLIER_OFFSET) & 0xFFFF;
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
        builder.append(", marketMakerOriginMultiplier=").append(marketMakerOriginMultiplier());
        builder.append(", awayMarketMakerOriginMultiplier=").append(awayMarketMakerOriginMultiplier());
        builder.append(", brokerDealerOriginMultiplier=").append(brokerDealerOriginMultiplier());
        builder.append(", firmOriginMultiplier=").append(firmOriginMultiplier());
        builder.append(", priorityCustomerOriginMultiplier=").append(priorityCustomerOriginMultiplier());
        builder.append(", nonPriorityCustomerOriginMultiplier=").append(nonPriorityCustomerOriginMultiplier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
