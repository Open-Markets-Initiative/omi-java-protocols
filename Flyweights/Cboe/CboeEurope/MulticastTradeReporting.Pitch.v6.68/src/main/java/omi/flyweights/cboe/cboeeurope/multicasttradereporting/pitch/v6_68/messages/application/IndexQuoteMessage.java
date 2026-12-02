package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application;

import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums.IndexStatus;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.Codec;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.Flyweight;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.Message;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.TextView;

/**
 * Represents the IndexQuoteMessage message from the MulticastTradeReporting protocol.
 *
 * <p>
 * Index Quote Messages are sent every second
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #indexTimestamp()} starts, from the message's start.
     */
    public static final int INDEX_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #indexTicker()} starts, from the message's start.
     */
    public static final int INDEX_TICKER_OFFSET = 8;

    /**
     * Where {@link #indexPrice()} starts, from the message's start.
     */
    public static final int INDEX_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #indexPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_PRICE_DECIMALS = 4;

    /**
     * Where {@link #indexStatus()} starts, from the message's start.
     */
    public static final int INDEX_STATUS_OFFSET = 26;

    private final TextView indexTickerView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexQuoteMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long indexTimestamp() {
        return Codec.getLongLE(buffer, offset + INDEX_TIMESTAMP_OFFSET);
    }

    /**
     * Index ticker code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexTicker() {
        return indexTickerView.wrap(buffer, offset + INDEX_TICKER_OFFSET);
    }

    /**
     * Price of the index
     *
     * @return the raw integer, the value times ten to the power of INDEX_PRICE_DECIMALS
     */
    public long indexPrice() {
        return Codec.getLongLE(buffer, offset + INDEX_PRICE_OFFSET);
    }

    /**
     * Index Status
     *
     * @return the value, or null when the protocol declares none for {@link #indexStatusRaw()}
     */
    public IndexStatus indexStatus() {
        return IndexStatus.get(indexStatusRaw());
    }

    /**
     * Index Status
     *
     * @return the value as it was sent
     */
    public char indexStatusRaw() {
        return (char) (buffer.getByte(offset + INDEX_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indexTimestamp=").append(Long.toUnsignedString(indexTimestamp()));
        builder.append(", indexTicker=").append(indexTicker());
        builder.append(", indexPrice=").append(Long.toUnsignedString(indexPrice()));
        IndexStatus indexStatus = indexStatus();
        if (indexStatus == null) {
            builder.append(", indexStatus=").append(indexStatusRaw());
        }
        else {
            builder.append(", indexStatus=").append(indexStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
