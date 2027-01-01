package omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application;

import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Codec;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Flyweight;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.TextView;

/**
 * Represents the StatisticsMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * Only used on the Cboe European platform. The Statistics Message is used to disseminate the statistics prices: opening, closing, high, low.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 0;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 6;

    /**
     * Where {@link #statisticType()} starts, from the message's start.
     */
    public static final int STATISTIC_TYPE_OFFSET = 27;

    /**
     * Where {@link #priceDetermination()} starts, from the message's start.
     */
    public static final int PRICE_DETERMINATION_OFFSET = 28;

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsMessage() {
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
     * Symbol, right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol, right padded with spaces.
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
     * Order price (long format).
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceLong() {
        return Codec.getTextDecimal(buffer, offset + PRICE_LONG_OFFSET, 19, 6, false);
    }

    /**
     * "C" = Closing Price "H" = High Price "L" = Low Price "O" = Opening Price "P" = Previous Closing Price
     *
     * @return the character
     */
    public char statisticType() {
        return (char) (buffer.getByte(offset + STATISTIC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * "0" = Normal "1" = Manual (Price override by Market Supervision)
     *
     * @return the character
     */
    public char priceDetermination() {
        return (char) (buffer.getByte(offset + PRICE_DETERMINATION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolLong=").append(symbolLong());
        builder.append(", priceLong=");
        Codec.appendText(builder, buffer, offset + PRICE_LONG_OFFSET, 19);
        builder.append(", statisticType=").append(statisticType());
        builder.append(", priceDetermination=").append(priceDetermination());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
