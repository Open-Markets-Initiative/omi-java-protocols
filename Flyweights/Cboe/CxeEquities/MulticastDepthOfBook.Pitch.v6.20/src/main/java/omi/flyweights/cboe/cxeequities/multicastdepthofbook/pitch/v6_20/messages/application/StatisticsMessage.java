package omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_20.messages.application;

import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_20.enums.PriceDetermination;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_20.enums.StatisticType;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_20.types.Codec;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_20.types.Flyweight;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_20.types.Message;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_20.types.TextView;

/**
 * Represents the StatisticsMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Statistics Message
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
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 4;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 12;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #statisticType()} starts, from the message's start.
     */
    public static final int STATISTIC_TYPE_OFFSET = 20;

    /**
     * Where {@link #priceDetermination()} starts, from the message's start.
     */
    public static final int PRICE_DETERMINATION_OFFSET = 21;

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
     * Nanosecond offset from last unit timestamp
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
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * C = Closing Price H = High Price L = Low Price O = Opening Price P = Previous Closing Price
     *
     * @return the value, or null when the protocol declares none for {@link #statisticTypeRaw()}
     */
    public StatisticType statisticType() {
        return StatisticType.get(statisticTypeRaw());
    }

    /**
     * C = Closing Price H = High Price L = Low Price O = Opening Price P = Previous Closing Price
     *
     * @return the value as it was sent
     */
    public char statisticTypeRaw() {
        return (char) (buffer.getByte(offset + STATISTIC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * 0 = Normal 1 = Manual (Price override by Market Supervision)
     *
     * @return the value, or null when the protocol declares none for {@link #priceDeterminationRaw()}
     */
    public PriceDetermination priceDetermination() {
        return PriceDetermination.get(priceDeterminationRaw());
    }

    /**
     * 0 = Normal 1 = Manual (Price override by Market Supervision)
     *
     * @return the value as it was sent
     */
    public char priceDeterminationRaw() {
        return (char) (buffer.getByte(offset + PRICE_DETERMINATION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", priceLong=").append(Long.toUnsignedString(priceLong()));
        StatisticType statisticType = statisticType();
        if (statisticType == null) {
            builder.append(", statisticType=").append(statisticTypeRaw());
        }
        else {
            builder.append(", statisticType=").append(statisticType.name());
        }
        PriceDetermination priceDetermination = priceDetermination();
        if (priceDetermination == null) {
            builder.append(", priceDetermination=").append(priceDeterminationRaw());
        }
        else {
            builder.append(", priceDetermination=").append(priceDetermination.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
