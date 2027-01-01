package omi.flyweights.cboe.bzxequities.multicastdepthofbook.pitch.v2_20_4.messages.application;

import omi.flyweights.cboe.bzxequities.multicastdepthofbook.pitch.v2_20_4.enums.RetailPriceImprovement;
import omi.flyweights.cboe.bzxequities.multicastdepthofbook.pitch.v2_20_4.types.Codec;
import omi.flyweights.cboe.bzxequities.multicastdepthofbook.pitch.v2_20_4.types.Flyweight;
import omi.flyweights.cboe.bzxequities.multicastdepthofbook.pitch.v2_20_4.types.Message;
import omi.flyweights.cboe.bzxequities.multicastdepthofbook.pitch.v2_20_4.types.TextView;

/**
 * Represents the RetailPriceImprovementMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Retail Price Improvement message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetailPriceImprovementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retail Price Improvement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 4;

    /**
     * Where {@link #retailPriceImprovement()} starts, from the message's start.
     */
    public static final int RETAIL_PRICE_IMPROVEMENT_OFFSET = 12;

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetailPriceImprovementMessage() {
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
     * Nanosecond offset from last
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolLongRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * "B" = Buy Side RPI "S" = Sell Side RPI "A" = Buy &amp; Sell RPI
     *
     * @return the value, or null when the protocol declares none for {@link #retailPriceImprovementRaw()}
     */
    public RetailPriceImprovement retailPriceImprovement() {
        return RetailPriceImprovement.get(retailPriceImprovementRaw());
    }

    /**
     * "B" = Buy Side RPI "S" = Sell Side RPI "A" = Buy &amp; Sell RPI
     *
     * @return the value as it was sent
     */
    public char retailPriceImprovementRaw() {
        return (char) (buffer.getByte(offset + RETAIL_PRICE_IMPROVEMENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbolLong=").append(symbolLong());
        RetailPriceImprovement retailPriceImprovement = retailPriceImprovement();
        if (retailPriceImprovement == null) {
            builder.append(", retailPriceImprovement=").append(retailPriceImprovementRaw());
        }
        else {
            builder.append(", retailPriceImprovement=").append(retailPriceImprovement.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
