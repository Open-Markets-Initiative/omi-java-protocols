package omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application;

import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Message;
import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.TextView;

/**
 * Represents the KrxUsTreasuryBond10YIndexMessage message from the IndexProduct2 protocol.
 *
 * <p>
 * KRX U.S. Treasury Bond 10Y Index, end of day. Batch data sent at 19:00:00.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KrxUsTreasuryBond10YIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Krx Us Treasury Bond 10 Y Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 151;

    /**
     * Where {@link #messageSequenceNumberTreasury()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_TREASURY_OFFSET = 0;

    /**
     * Where {@link #calculatingDate()} starts, from the message's start.
     */
    public static final int CALCULATING_DATE_OFFSET = 8;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 16;

    /**
     * Where {@link #totalEarningsIndex()} starts, from the message's start.
     */
    public static final int TOTAL_EARNINGS_INDEX_OFFSET = 22;

    /**
     * The decimal places of {@link #totalEarningsIndex()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_EARNINGS_INDEX_DECIMALS = 6;

    /**
     * Where {@link #cleanPriceIndex()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_INDEX_OFFSET = 38;

    /**
     * The decimal places of {@link #cleanPriceIndex()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLEAN_PRICE_INDEX_DECIMALS = 6;

    /**
     * Where {@link #marketPriceIndex()} starts, from the message's start.
     */
    public static final int MARKET_PRICE_INDEX_OFFSET = 54;

    /**
     * The decimal places of {@link #marketPriceIndex()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PRICE_INDEX_DECIMALS = 6;

    /**
     * Where {@link #averageDuration()} starts, from the message's start.
     */
    public static final int AVERAGE_DURATION_OFFSET = 70;

    /**
     * The decimal places of {@link #averageDuration()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_DURATION_DECIMALS = 6;

    /**
     * Where {@link #averageConvexity()} starts, from the message's start.
     */
    public static final int AVERAGE_CONVEXITY_OFFSET = 86;

    /**
     * The decimal places of {@link #averageConvexity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_CONVEXITY_DECIMALS = 6;

    /**
     * Where {@link #averageYld()} starts, from the message's start.
     */
    public static final int AVERAGE_YLD_OFFSET = 102;

    /**
     * The decimal places of {@link #averageYld()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_YLD_DECIMALS = 6;

    /**
     * Where {@link #averageCouponPrice()} starts, from the message's start.
     */
    public static final int AVERAGE_COUPON_PRICE_OFFSET = 118;

    /**
     * The decimal places of {@link #averageCouponPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_COUPON_PRICE_DECIMALS = 6;

    /**
     * Where {@link #averageRemainingMaturityPrice()} starts, from the message's start.
     */
    public static final int AVERAGE_REMAINING_MATURITY_PRICE_OFFSET = 134;

    /**
     * The decimal places of {@link #averageRemainingMaturityPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_REMAINING_MATURITY_PRICE_DECIMALS = 6;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 150;

    private final TextView messageSequenceNumberTreasuryView = new TextView(8, (byte) ' ', false, true);

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KrxUsTreasuryBond10YIndexMessage() {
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
     * Message Sequence Number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView messageSequenceNumberTreasury() {
        return messageSequenceNumberTreasuryView.wrap(buffer, offset + MESSAGE_SEQUENCE_NUMBER_TREASURY_OFFSET);
    }

    /**
     * Message Sequence Number.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long messageSequenceNumberTreasuryRaw() {
        return Codec.getLongBE(buffer, offset + MESSAGE_SEQUENCE_NUMBER_TREASURY_OFFSET);
    }

    /**
     * Calculating Date. YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long calculatingDate() {
        return Codec.getClock(buffer, offset + CALCULATING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Total Earnings Index.
     *
     * @return the raw integer, the value times ten to the power of TOTAL_EARNINGS_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalEarningsIndex() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_EARNINGS_INDEX_OFFSET, 16, 6, true);
    }

    /**
     * Clean Price Index.
     *
     * @return the raw integer, the value times ten to the power of CLEAN_PRICE_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long cleanPriceIndex() {
        return Codec.getTextDecimal(buffer, offset + CLEAN_PRICE_INDEX_OFFSET, 16, 6, true);
    }

    /**
     * Market Price Index.
     *
     * @return the raw integer, the value times ten to the power of MARKET_PRICE_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long marketPriceIndex() {
        return Codec.getTextDecimal(buffer, offset + MARKET_PRICE_INDEX_OFFSET, 16, 6, true);
    }

    /**
     * Average Duration.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_DURATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageDuration() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_DURATION_OFFSET, 16, 6, true);
    }

    /**
     * Average Convexity.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_CONVEXITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageConvexity() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_CONVEXITY_OFFSET, 16, 6, true);
    }

    /**
     * Average YLD. Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_YLD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageYld() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_YLD_OFFSET, 16, 6, true);
    }

    /**
     * Average Coupon Price. Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_COUPON_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageCouponPrice() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_COUPON_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Average Remaining Maturity Price. Unit: year.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_REMAINING_MATURITY_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageRemainingMaturityPrice() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_REMAINING_MATURITY_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumberTreasury=").append(messageSequenceNumberTreasury());
        builder.append(", calculatingDate=");
        Codec.appendText(builder, buffer, offset + CALCULATING_DATE_OFFSET, 8);
        builder.append(", indexId=").append(indexId());
        builder.append(", totalEarningsIndex=");
        Codec.appendText(builder, buffer, offset + TOTAL_EARNINGS_INDEX_OFFSET, 16);
        builder.append(", cleanPriceIndex=");
        Codec.appendText(builder, buffer, offset + CLEAN_PRICE_INDEX_OFFSET, 16);
        builder.append(", marketPriceIndex=");
        Codec.appendText(builder, buffer, offset + MARKET_PRICE_INDEX_OFFSET, 16);
        builder.append(", averageDuration=");
        Codec.appendText(builder, buffer, offset + AVERAGE_DURATION_OFFSET, 16);
        builder.append(", averageConvexity=");
        Codec.appendText(builder, buffer, offset + AVERAGE_CONVEXITY_OFFSET, 16);
        builder.append(", averageYld=");
        Codec.appendText(builder, buffer, offset + AVERAGE_YLD_OFFSET, 16);
        builder.append(", averageCouponPrice=");
        Codec.appendText(builder, buffer, offset + AVERAGE_COUPON_PRICE_OFFSET, 16);
        builder.append(", averageRemainingMaturityPrice=");
        Codec.appendText(builder, buffer, offset + AVERAGE_REMAINING_MATURITY_PRICE_OFFSET, 16);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
