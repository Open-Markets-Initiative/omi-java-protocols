package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Codec;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Flyweight;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;

/**
 * Represents the OpenHighLowLastTradeAdjustmentMessage message from the Ntp protocol.
 *
 * <p>
 * Market trade price adjustments are sent resulting from modifications of Open, High, Low, Last and volume statistics due to market operations, prior to the instrument moving to the next session within the trade date, or at the close of instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenHighLowLastTradeAdjustmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open High Low Last Trade Adjustment Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #tradeableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADEABLE_INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #openingTrade()} starts, from the message's start.
     */
    public static final int OPENING_TRADE_OFFSET = 10;

    /**
     * The decimal places of {@link #openingTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_TRADE_DECIMALS = 2;

    /**
     * Where {@link #highestTrade()} starts, from the message's start.
     */
    public static final int HIGHEST_TRADE_OFFSET = 18;

    /**
     * The decimal places of {@link #highestTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGHEST_TRADE_DECIMALS = 2;

    /**
     * Where {@link #lowestTrade()} starts, from the message's start.
     */
    public static final int LOWEST_TRADE_OFFSET = 26;

    /**
     * The decimal places of {@link #lowestTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWEST_TRADE_DECIMALS = 2;

    /**
     * Where {@link #lastTrade()} starts, from the message's start.
     */
    public static final int LAST_TRADE_OFFSET = 34;

    /**
     * The decimal places of {@link #lastTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_DECIMALS = 2;

    /**
     * Where {@link #lastVolume()} starts, from the message's start.
     */
    public static final int LAST_VOLUME_OFFSET = 42;

    /**
     * Where {@link #totalTradedVolume()} starts, from the message's start.
     */
    public static final int TOTAL_TRADED_VOLUME_OFFSET = 46;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenHighLowLastTradeAdjustmentMessage() {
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
     * Nanoseconds portion of the Nanoseconds, accurate to 1,000 nanoseconds.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date. Represented as number of days since 1 January 1970.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the Order Book.
     *
     * @return the value
     */
    public long tradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Opening Traded Price.
     *
     * @return the raw integer, the value times ten to the power of OPENING_TRADE_DECIMALS
     */
    public long openingTrade() {
        return Codec.getLongBE(buffer, offset + OPENING_TRADE_OFFSET);
    }

    /**
     * Highest Traded Price.
     *
     * @return the raw integer, the value times ten to the power of HIGHEST_TRADE_DECIMALS
     */
    public long highestTrade() {
        return Codec.getLongBE(buffer, offset + HIGHEST_TRADE_OFFSET);
    }

    /**
     * Lowest Traded Price.
     *
     * @return the raw integer, the value times ten to the power of LOWEST_TRADE_DECIMALS
     */
    public long lowestTrade() {
        return Codec.getLongBE(buffer, offset + LOWEST_TRADE_OFFSET);
    }

    /**
     * Last Traded Price.
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_DECIMALS
     */
    public long lastTrade() {
        return Codec.getLongBE(buffer, offset + LAST_TRADE_OFFSET);
    }

    /**
     * Last Traded Volume.
     *
     * @return the value
     */
    public long lastVolume() {
        return Codec.getIntBE(buffer, offset + LAST_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Traded Volume.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalTradedVolume() {
        return Codec.getLongBE(buffer, offset + TOTAL_TRADED_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeableInstrumentId=").append(tradeableInstrumentId());
        builder.append(", openingTrade=").append(openingTrade());
        builder.append(", highestTrade=").append(highestTrade());
        builder.append(", lowestTrade=").append(lowestTrade());
        builder.append(", lastTrade=").append(lastTrade());
        builder.append(", lastVolume=").append(lastVolume());
        builder.append(", totalTradedVolume=").append(Long.toUnsignedString(totalTradedVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
