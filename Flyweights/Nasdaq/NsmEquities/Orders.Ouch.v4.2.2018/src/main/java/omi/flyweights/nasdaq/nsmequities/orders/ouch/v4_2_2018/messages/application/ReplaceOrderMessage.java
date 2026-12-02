package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application;

import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums.Display;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums.IntermarketSweepEligibility;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums.TimeInForce;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.Codec;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.Message;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.TextView;

/**
 * Represents the ReplaceOrderMessage message from the Orders protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplaceOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replace Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #existingOrderToken()} starts, from the message's start.
     */
    public static final int EXISTING_ORDER_TOKEN_OFFSET = 0;

    /**
     * Where {@link #replacementOrderToken()} starts, from the message's start.
     */
    public static final int REPLACEMENT_ORDER_TOKEN_OFFSET = 14;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 36;

    /**
     * Where {@link #display()} starts, from the message's start.
     */
    public static final int DISPLAY_OFFSET = 40;

    /**
     * Where {@link #intermarketSweepEligibility()} starts, from the message's start.
     */
    public static final int INTERMARKET_SWEEP_ELIGIBILITY_OFFSET = 41;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 42;

    private final TextView existingOrderTokenView = new TextView(14, (byte) ' ', false, true);

    private final TextView replacementOrderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplaceOrderMessage() {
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
     * This must be filled out with the exact Order Token sent on the Enter Order Message or last Replace Order Message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView existingOrderToken() {
        return existingOrderTokenView.wrap(buffer, offset + EXISTING_ORDER_TOKEN_OFFSET);
    }

    /**
     * The Replacement Order Token field as entered
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView replacementOrderToken() {
        return replacementOrderTokenView.wrap(buffer, offset + REPLACEMENT_ORDER_TOKEN_OFFSET);
    }

    /**
     * Total number of shares. Must be greater than zero and less than 1,000,000
     *
     * @return the value
     */
    public long shares() {
        return Codec.getIntBE(buffer, offset + SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the order. Please refer to the section in Data Types for more clarification.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of seconds that this order should live before being automatically canceled. Special values for Time in Force are listed in Data Types above.
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * The number of seconds that this order should live before being automatically canceled. Special values for Time in Force are listed in Data Types above.
     *
     * @return the value as it was sent
     */
    public long timeInForceRaw() {
        return Codec.getIntBE(buffer, offset + TIME_IN_FORCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Display
     *
     * @return the value, or null when the protocol declares none for {@link #displayRaw()}
     */
    public Display display() {
        return Display.get(displayRaw());
    }

    /**
     * Display
     *
     * @return the value as it was sent
     */
    public char displayRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_OFFSET) & 0xFF);
    }

    /**
     * Intermarket Sweep Eligibility
     *
     * @return the value, or null when the protocol declares none for {@link #intermarketSweepEligibilityRaw()}
     */
    public IntermarketSweepEligibility intermarketSweepEligibility() {
        return IntermarketSweepEligibility.get(intermarketSweepEligibilityRaw());
    }

    /**
     * Intermarket Sweep Eligibility
     *
     * @return the value as it was sent
     */
    public char intermarketSweepEligibilityRaw() {
        return (char) (buffer.getByte(offset + INTERMARKET_SWEEP_ELIGIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Specifies the minimum acceptable quantity to execute
     *
     * @return the value
     */
    public long minimumQuantity() {
        return Codec.getIntBE(buffer, offset + MINIMUM_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("existingOrderToken=").append(existingOrderToken());
        builder.append(", replacementOrderToken=").append(replacementOrderToken());
        builder.append(", shares=").append(shares());
        builder.append(", price=").append(price());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        Display display = display();
        if (display == null) {
            builder.append(", display=").append(displayRaw());
        }
        else {
            builder.append(", display=").append(display.name());
        }
        IntermarketSweepEligibility intermarketSweepEligibility = intermarketSweepEligibility();
        if (intermarketSweepEligibility == null) {
            builder.append(", intermarketSweepEligibility=").append(intermarketSweepEligibilityRaw());
        }
        else {
            builder.append(", intermarketSweepEligibility=").append(intermarketSweepEligibility.name());
        }
        builder.append(", minimumQuantity=").append(minimumQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
