package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.messages.application;

import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Codec;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Message;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.TextView;

/**
 * Represents the TradingTierStatusMessage message from the Level1 protocol.
 *
 * <p>
 * Statistical information on the number of symbols and stock groups for the current trading day, sent at the beginning of each trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingTierStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Tier Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #totalNumberOfSymbols()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_SYMBOLS_OFFSET = 3;

    /**
     * Where {@link #totalNumberOfStockGroups()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_STOCK_GROUPS_OFFSET = 8;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 11;

    /**
     * Where {@link #tradingTierId()} starts, from the message's start.
     */
    public static final int TRADING_TIER_ID_OFFSET = 34;

    private final TextView exchangeIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView tradingTierIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingTierStatusMessage() {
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
     * Identifies the exchange from which the message originated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeId() {
        return exchangeIdView.wrap(buffer, offset + EXCHANGE_ID_OFFSET);
    }

    /**
     * Identifies the exchange from which the message originated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + EXCHANGE_ID_OFFSET);
    }

    /**
     * The total number of stocks per trading tier and Exchange ID.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfSymbols() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_SYMBOLS_OFFSET, 5);
    }

    /**
     * Total number of stock groups per trading tier and exchange ID.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfStockGroups() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_STOCK_GROUPS_OFFSET, 3);
    }

    /**
     * The time at which the business action occurred.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingSystemTimeStamp() {
        return Codec.getClock(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23, "yyyyooddhhiissfffffffff");
    }

    /**
     * A Trading Engine identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingTierId() {
        return tradingTierIdView.wrap(buffer, offset + TRADING_TIER_ID_OFFSET);
    }

    /**
     * A Trading Engine identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingTierIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + TRADING_TIER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", totalNumberOfSymbols=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_SYMBOLS_OFFSET, 5);
        builder.append(", totalNumberOfStockGroups=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_STOCK_GROUPS_OFFSET, 3);
        builder.append(", tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        builder.append(", tradingTierId=").append(tradingTierId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
