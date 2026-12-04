package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.DataSource;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.TextView;

/**
 * Represents the ExpandedFractionalEndOfDaySummaryMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * The Expanded Fractional End of Day Summary message is identical to the Fractional End of Day Summary message described previously, except for the length of the Symbol field which is expanded from 8 to 14. Canada Only.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExpandedFractionalEndOfDaySummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Expanded Fractional End Of Day Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 8;

    /**
     * Where {@link #dataSource()} starts, from the message's start.
     */
    public static final int DATA_SOURCE_OFFSET = 22;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 31;

    /**
     * The decimal places of {@link #closingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 39;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 47;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nationalCumulativeVolume()} starts, from the message's start.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_OFFSET = 55;

    /**
     * The decimal places of {@link #nationalCumulativeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_DECIMALS = 6;

    private final TextView symbolLongView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExpandedFractionalEndOfDaySummaryMessage() {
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
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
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
        builder.append(", symbolLong=").append(symbolLong());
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
