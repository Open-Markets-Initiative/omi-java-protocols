package omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.TextView;

/**
 * Represents the InvestorActivitiesPerAnIndustryMessage message from the StockCommon protocol.
 *
 * <p>
 * Investor Activities per an Industry.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InvestorActivitiesPerAnIndustryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Investor Activities Per An Industry Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * Where {@link #calculationTime()} starts, from the message's start.
     */
    public static final int CALCULATION_TIME_OFFSET = 0;

    /**
     * Where {@link #investorCode()} starts, from the message's start.
     */
    public static final int INVESTOR_CODE_OFFSET = 6;

    /**
     * Where {@link #interfaceIndexId()} starts, from the message's start.
     */
    public static final int INTERFACE_INDEX_ID_OFFSET = 10;

    /**
     * Where {@link #indexIsinCode()} starts, from the message's start.
     */
    public static final int INDEX_ISIN_CODE_OFFSET = 16;

    /**
     * Where {@link #accumulatedAskTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_ASK_TRADING_VOLUME_OFFSET = 28;

    /**
     * Where {@link #accumulatedAskTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_ASK_TRADING_VALUE_OFFSET = 40;

    /**
     * The decimal places of {@link #accumulatedAskTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_ASK_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #accumulatedBidTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_BID_TRADING_VOLUME_OFFSET = 62;

    /**
     * Where {@link #accumulatedBidTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_BID_TRADING_VALUE_OFFSET = 74;

    /**
     * The decimal places of {@link #accumulatedBidTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_BID_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 99;

    private final TextView investorCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView interfaceIndexIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView indexIsinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InvestorActivitiesPerAnIndustryMessage() {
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
     * Time for statistical calcultation.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long calculationTime() {
        return Codec.getClock(buffer, offset + CALCULATION_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Investor code 1000: Financial Investment 2000: Insurance 3000: Investment Trust 3100: Private Placement 4000: Bank 5000: Other Finance 6000: Pension Fund 7000: Unclassified 7100: Other Corporation 800.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorCode() {
        return investorCodeView.wrap(buffer, offset + INVESTOR_CODE_OFFSET);
    }

    /**
     * Investor code 1000: Financial Investment 2000: Insurance 3000: Investment Trust 3100: Private Placement 4000: Bank 5000: Other Finance 6000: Pension Fund 7000: Unclassified 7100: Other Corporation 800.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long investorCodeRaw() {
        return (Codec.getIntBE(buffer, offset + INVESTOR_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Interface Index ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView interfaceIndexId() {
        return interfaceIndexIdView.wrap(buffer, offset + INTERFACE_INDEX_ID_OFFSET);
    }

    /**
     * Interface Index ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long interfaceIndexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INTERFACE_INDEX_ID_OFFSET);
    }

    /**
     * Index ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexIsinCode() {
        return indexIsinCodeView.wrap(buffer, offset + INDEX_ISIN_CODE_OFFSET);
    }

    /**
     * Accumulated Ask Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedAskTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_ASK_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Accumulated Ask Trading Value.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_ASK_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedAskTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_ASK_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Accumulated Bid Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedBidTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_BID_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Accumulated Bid Trading Value.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_BID_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedBidTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_BID_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the character
     */
    public char endKeyword() {
        return (char) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("calculationTime=");
        Codec.appendText(builder, buffer, offset + CALCULATION_TIME_OFFSET, 6);
        builder.append(", investorCode=").append(investorCode());
        builder.append(", interfaceIndexId=").append(interfaceIndexId());
        builder.append(", indexIsinCode=").append(indexIsinCode());
        builder.append(", accumulatedAskTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_ASK_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedAskTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_ASK_TRADING_VALUE_OFFSET, 22);
        builder.append(", accumulatedBidTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_BID_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedBidTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_BID_TRADING_VALUE_OFFSET, 22);
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
