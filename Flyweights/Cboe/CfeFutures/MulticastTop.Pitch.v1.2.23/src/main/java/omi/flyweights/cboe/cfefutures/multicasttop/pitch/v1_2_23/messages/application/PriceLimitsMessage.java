package omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_23.messages.application;

import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_23.types.Codec;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_23.types.Flyweight;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_23.types.Message;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_23.types.TextView;

/**
 * Represents the PriceLimitsMessage message from the MulticastTop protocol.
 *
 * <p>
 * The Price Limits message can be sent as a sequenced or un-sequenced message. It is sent out at the start of the session for products subject to price limits per the contract specifications.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceLimitsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Limits Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #upperPriceLimit()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_LIMIT_OFFSET = 10;

    /**
     * The decimal places of {@link #upperPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_PRICE_LIMIT_DECIMALS = 4;

    /**
     * Where {@link #lowerPriceLimit()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_LIMIT_OFFSET = 18;

    /**
     * The decimal places of {@link #lowerPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PRICE_LIMIT_DECIMALS = 4;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceLimitsMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Six character, base 62 symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Six character, base 62 symbol.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Upper price limit
     *
     * @return the raw integer, the value times ten to the power of UPPER_PRICE_LIMIT_DECIMALS
     */
    public long upperPriceLimit() {
        return Codec.getLongLE(buffer, offset + UPPER_PRICE_LIMIT_OFFSET);
    }

    /**
     * Lower price limit
     *
     * @return the raw integer, the value times ten to the power of LOWER_PRICE_LIMIT_DECIMALS
     */
    public long lowerPriceLimit() {
        return Codec.getLongLE(buffer, offset + LOWER_PRICE_LIMIT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", upperPriceLimit=").append(upperPriceLimit());
        builder.append(", lowerPriceLimit=").append(lowerPriceLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
