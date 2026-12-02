package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.StatisticsType;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the ConsolidatedStatisticsMessage message from the RealTime protocol.
 *
 * <p>
 * Sent to disseminate the volume, turnover and trades of a market, sector or instrument type.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #statisticsType()} starts, from the message's start.
     */
    public static final int STATISTICS_TYPE_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 5;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 17;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 21;

    /**
     * The decimal places of {@link #turnover()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_DECIMALS = 8;

    /**
     * Where {@link #trades()} starts, from the message's start.
     */
    public static final int TRADES_OFFSET = 29;

    /**
     * Where {@link #dailyForeignBuyValue()} starts, from the message's start.
     */
    public static final int DAILY_FOREIGN_BUY_VALUE_OFFSET = 33;

    /**
     * The decimal places of {@link #dailyForeignBuyValue()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_FOREIGN_BUY_VALUE_DECIMALS = 8;

    /**
     * Where {@link #dailyForeignSellValue()} starts, from the message's start.
     */
    public static final int DAILY_FOREIGN_SELL_VALUE_OFFSET = 41;

    /**
     * The decimal places of {@link #dailyForeignSellValue()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_FOREIGN_SELL_VALUE_DECIMALS = 8;

    /**
     * Where {@link #marketCapitalization()} starts, from the message's start.
     */
    public static final int MARKET_CAPITALIZATION_OFFSET = 49;

    /**
     * The decimal places of {@link #marketCapitalization()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_CAPITALIZATION_DECIMALS = 8;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedStatisticsMessage() {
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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Level the statistics relate to.
     *
     * @return the value, or null when the protocol declares none for {@link #statisticsTypeRaw()}
     */
    public StatisticsType statisticsType() {
        return StatisticsType.get(statisticsTypeRaw());
    }

    /**
     * Level the statistics relate to.
     *
     * @return the value as it was sent
     */
    public short statisticsTypeRaw() {
        return (short) (buffer.getByte(offset + STATISTICS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Volume for the sub book. Will be set to a negative value if the value is not set or withdrawn. The document types the field as an unsigned integer.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Turnover for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_DECIMALS
     */
    public long turnover() {
        return Codec.getLongLE(buffer, offset + TURNOVER_OFFSET);
    }

    /**
     * Number of trades for the sub book. Will be set to a negative value if the value is not set or withdrawn. The document types the field as an unsigned integer.
     *
     * @return the value
     */
    public long trades() {
        return Codec.getIntLE(buffer, offset + TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total foreign buy trade value for the day for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of DAILY_FOREIGN_BUY_VALUE_DECIMALS
     */
    public long dailyForeignBuyValue() {
        return Codec.getLongLE(buffer, offset + DAILY_FOREIGN_BUY_VALUE_OFFSET);
    }

    /**
     * Total foreign sell trade value for the day for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of DAILY_FOREIGN_SELL_VALUE_DECIMALS
     */
    public long dailyForeignSellValue() {
        return Codec.getLongLE(buffer, offset + DAILY_FOREIGN_SELL_VALUE_OFFSET);
    }

    /**
     * Market Capitalization of the instrument. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of MARKET_CAPITALIZATION_DECIMALS
     */
    public long marketCapitalization() {
        return Codec.getLongLE(buffer, offset + MARKET_CAPITALIZATION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        StatisticsType statisticsType = statisticsType();
        if (statisticsType == null) {
            builder.append(", statisticsType=").append(statisticsTypeRaw());
        }
        else {
            builder.append(", statisticsType=").append(statisticsType.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", volume=").append(volume());
        builder.append(", turnover=").append(turnover());
        builder.append(", trades=").append(trades());
        builder.append(", dailyForeignBuyValue=").append(dailyForeignBuyValue());
        builder.append(", dailyForeignSellValue=").append(dailyForeignSellValue());
        builder.append(", marketCapitalization=").append(marketCapitalization());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
