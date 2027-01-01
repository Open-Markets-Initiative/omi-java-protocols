package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application;

import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums.SessionIndicator;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Codec;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Flyweight;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;

/**
 * Represents the MarketStatisticsInformationMessage message from the MtbtNdal protocol.
 *
 * <p>
 * End of session market statistics (Bhavcopy), sent on Stream Id no. 99.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatisticsInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Statistics Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 8;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 12;

    /**
     * Where {@link #tradeHighPrice()} starts, from the message's start.
     */
    public static final int TRADE_HIGH_PRICE_OFFSET = 20;

    /**
     * Where {@link #tradeLowPrice()} starts, from the message's start.
     */
    public static final int TRADE_LOW_PRICE_OFFSET = 28;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 36;

    /**
     * Where {@link #lastTradedPrice()} starts, from the message's start.
     */
    public static final int LAST_TRADED_PRICE_OFFSET = 44;

    /**
     * Where {@link #previousClosePrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSE_PRICE_OFFSET = 52;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 60;

    /**
     * Where {@link #totalTradedQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_TRADED_QUANTITY_OFFSET = 68;

    /**
     * Where {@link #totalTradedValue()} starts, from the message's start.
     */
    public static final int TOTAL_TRADED_VALUE_OFFSET = 72;

    /**
     * Where {@link #statisticsOpenInterest()} starts, from the message's start.
     */
    public static final int STATISTICS_OPEN_INTEREST_OFFSET = 80;

    /**
     * Where {@link #changeInOpenInterest()} starts, from the message's start.
     */
    public static final int CHANGE_IN_OPEN_INTEREST_OFFSET = 84;

    /**
     * Where {@link #sessionIndicator()} starts, from the message's start.
     */
    public static final int SESSION_INDICATOR_OFFSET = 88;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatisticsInformationMessage() {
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
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Unique Contract Identifier
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntLE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Contract open price for the day
     *
     * @return the value
     */
    public double openingPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + OPENING_PRICE_OFFSET));
    }

    /**
     * Contract high price for the day
     *
     * @return the value
     */
    public double tradeHighPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + TRADE_HIGH_PRICE_OFFSET));
    }

    /**
     * Contract low price for the day
     *
     * @return the value
     */
    public double tradeLowPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + TRADE_LOW_PRICE_OFFSET));
    }

    /**
     * Contract close price for the day
     *
     * @return the value
     */
    public double closingPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + CLOSING_PRICE_OFFSET));
    }

    /**
     * Contract last traded price for the day
     *
     * @return the value
     */
    public double lastTradedPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + LAST_TRADED_PRICE_OFFSET));
    }

    /**
     * Contract previous day's close price
     *
     * @return the value
     */
    public double previousClosePrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PREVIOUS_CLOSE_PRICE_OFFSET));
    }

    /**
     * Contract settlement price for the day; zero for the USAIDR instrument
     *
     * @return the value
     */
    public double settlementPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + SETTLEMENT_PRICE_OFFSET));
    }

    /**
     * Volume traded today for the contract
     *
     * @return the value
     */
    public int totalTradedQuantity() {
        return Codec.getIntLE(buffer, offset + TOTAL_TRADED_QUANTITY_OFFSET);
    }

    /**
     * Total traded value for the contract; divided by 10000 to get the value in USD, and by 100000 to get it in lakhs of USD
     *
     * @return the whole number the double carries, or -1 when {@link #totalTradedValueRaw()} is no whole number from 0 to 2^53
     */
    public long totalTradedValue() {
        double carried = totalTradedValueRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Total traded value for the contract; divided by 10000 to get the value in USD, and by 100000 to get it in lakhs of USD
     *
     * @return the double as it was sent
     */
    public double totalTradedValueRaw() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + TOTAL_TRADED_VALUE_OFFSET));
    }

    /**
     * Contract open interest; zero for the USAIDR instrument
     *
     * @return the value
     */
    public int statisticsOpenInterest() {
        return Codec.getIntLE(buffer, offset + STATISTICS_OPEN_INTEREST_OFFSET);
    }

    /**
     * Contract change in open interest; zero for the USAIDR instrument
     *
     * @return the value
     */
    public int changeInOpenInterest() {
        return Codec.getIntLE(buffer, offset + CHANGE_IN_OPEN_INTEREST_OFFSET);
    }

    /**
     * Trading session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIndicatorRaw()}
     */
    public SessionIndicator sessionIndicator() {
        return SessionIndicator.get(sessionIndicatorRaw());
    }

    /**
     * Trading session
     *
     * @return the value as it was sent
     */
    public short sessionIndicatorRaw() {
        return Codec.getShortLE(buffer, offset + SESSION_INDICATOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", token=").append(token());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", tradeHighPrice=").append(tradeHighPrice());
        builder.append(", tradeLowPrice=").append(tradeLowPrice());
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", lastTradedPrice=").append(lastTradedPrice());
        builder.append(", previousClosePrice=").append(previousClosePrice());
        builder.append(", settlementPrice=").append(settlementPrice());
        builder.append(", totalTradedQuantity=").append(totalTradedQuantity());
        long totalTradedValue = totalTradedValue();
        if (totalTradedValue < 0) {
            builder.append(", totalTradedValue=").append(totalTradedValueRaw());
        }
        else {
            builder.append(", totalTradedValue=").append(totalTradedValue);
        }
        builder.append(", statisticsOpenInterest=").append(statisticsOpenInterest());
        builder.append(", changeInOpenInterest=").append(changeInOpenInterest());
        SessionIndicator sessionIndicator = sessionIndicator();
        if (sessionIndicator == null) {
            builder.append(", sessionIndicator=").append(sessionIndicatorRaw());
        }
        else {
            builder.append(", sessionIndicator=").append(sessionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
