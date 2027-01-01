package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.DataSource;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.TextView;

/**
 * Represents the FractionalEndOfDaySummaryMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * The Fractional End of Day Summary message is used to give a consolidated, high-level overview of a security for the day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalEndOfDaySummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional End Of Day Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 8;

    /**
     * Where {@link #dataSource()} starts, from the message's start.
     */
    public static final int DATA_SOURCE_OFFSET = 16;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #closingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nationalCumulativeVolume()} starts, from the message's start.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_OFFSET = 49;

    /**
     * The decimal places of {@link #nationalCumulativeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_DECIMALS = 6;

    private final TextView symbolShortView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalEndOfDaySummaryMessage() {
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
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Data source indicator
     *
     * @return the value, or null when the protocol declares none for {@link #dataSourceRaw()}
     */
    public DataSource dataSource() {
        return DataSource.get(dataSourceRaw());
    }

    /**
     * Data source indicator
     *
     * @return the value as it was sent
     */
    public char dataSourceRaw() {
        return (char) (buffer.getByte(offset + DATA_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Opening Price. 0 if the system has not received an opening price for the security.
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS
     */
    public long openingPrice() {
        return Codec.getLongLE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * Closing Price.
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_DECIMALS
     */
    public long closingPrice() {
        return Codec.getLongLE(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    /**
     * Highest trade price of the day.
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public long highPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Lowest trade price of the day.
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public long lowPrice() {
        return Codec.getLongLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * In the US, cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     *
     * @return the raw integer, the value times ten to the power of NATIONAL_CUMULATIVE_VOLUME_DECIMALS
     */
    public long nationalCumulativeVolume() {
        return Codec.getLongLE(buffer, offset + NATIONAL_CUMULATIVE_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", symbolShort=").append(symbolShort());
        DataSource dataSource = dataSource();
        if (dataSource == null) {
            builder.append(", dataSource=").append(dataSourceRaw());
        }
        else {
            builder.append(", dataSource=").append(dataSource.name());
        }
        builder.append(", openingPrice=").append(Long.toUnsignedString(openingPrice()));
        builder.append(", closingPrice=").append(Long.toUnsignedString(closingPrice()));
        builder.append(", highPrice=").append(Long.toUnsignedString(highPrice()));
        builder.append(", lowPrice=").append(Long.toUnsignedString(lowPrice()));
        builder.append(", nationalCumulativeVolume=").append(Long.toUnsignedString(nationalCumulativeVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
