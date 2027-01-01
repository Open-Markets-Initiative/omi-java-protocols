package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.FuturesOptionsTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the DerivativesInvestorActivitiesMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Investor Activities per Derivatives. Aggregated bid/ask volumes and values by investor category per derivatives product.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativesInvestorActivitiesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivatives Investor Activities Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 161;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 0;

    /**
     * Where {@link #calculationTimeActivities()} starts, from the message's start.
     */
    public static final int CALCULATION_TIME_ACTIVITIES_OFFSET = 8;

    /**
     * Where {@link #transactionStatusTypeCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_STATUS_TYPE_CODE_OFFSET = 14;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 16;

    /**
     * Where {@link #futuresOptionsTypeCode()} starts, from the message's start.
     */
    public static final int FUTURES_OPTIONS_TYPE_CODE_OFFSET = 27;

    /**
     * Where {@link #investorCode()} starts, from the message's start.
     */
    public static final int INVESTOR_CODE_OFFSET = 28;

    /**
     * Where {@link #bidTradingVolume()} starts, from the message's start.
     */
    public static final int BID_TRADING_VOLUME_OFFSET = 32;

    /**
     * Where {@link #askTradingVolume()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VOLUME_OFFSET = 42;

    /**
     * Where {@link #bidTradingValue()} starts, from the message's start.
     */
    public static final int BID_TRADING_VALUE_OFFSET = 52;

    /**
     * The decimal places of {@link #bidTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #askTradingValue()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VALUE_OFFSET = 74;

    /**
     * The decimal places of {@link #askTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #spreadBidTradingVolume()} starts, from the message's start.
     */
    public static final int SPREAD_BID_TRADING_VOLUME_OFFSET = 96;

    /**
     * Where {@link #spreadAskTradingVolume()} starts, from the message's start.
     */
    public static final int SPREAD_ASK_TRADING_VOLUME_OFFSET = 106;

    /**
     * Where {@link #spreadBidTradingValue()} starts, from the message's start.
     */
    public static final int SPREAD_BID_TRADING_VALUE_OFFSET = 116;

    /**
     * The decimal places of {@link #spreadBidTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_BID_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #spreadAskTradingValue()} starts, from the message's start.
     */
    public static final int SPREAD_ASK_TRADING_VALUE_OFFSET = 138;

    /**
     * The decimal places of {@link #spreadAskTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_ASK_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 160;

    private final TextView transactionStatusTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView productIdView = new TextView(11, (byte) ' ', false, true);

    private final TextView investorCodeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativesInvestorActivitiesMessage() {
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
     * A date of creation of data.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long date() {
        return Codec.getClock(buffer, offset + DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Calculation Time (HHMMSS).
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long calculationTimeActivities() {
        return Codec.getClock(buffer, offset + CALCULATION_TIME_ACTIVITIES_OFFSET, 6, "hhiiss");
    }

    /**
     * Transaction Status Type Code 00: Data occurred on the previous day 01: Data occurred during the regular session 02: Confirmed Data E1: Transmission completed regular session data E2: Transmission comp.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionStatusTypeCode() {
        return transactionStatusTypeCodeView.wrap(buffer, offset + TRANSACTION_STATUS_TYPE_CODE_OFFSET);
    }

    /**
     * Transaction Status Type Code 00: Data occurred on the previous day 01: Data occurred during the regular session 02: Confirmed Data E1: Transmission completed regular session data E2: Transmission comp.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long transactionStatusTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + TRANSACTION_STATUS_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Product ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productId() {
        return productIdView.wrap(buffer, offset + PRODUCT_ID_OFFSET);
    }

    /**
     * 0: N/A C: Call Options F: Futures P: Put Options.
     *
     * @return the value, or null when the protocol declares none for {@link #futuresOptionsTypeCodeRaw()}
     */
    public FuturesOptionsTypeCode futuresOptionsTypeCode() {
        return FuturesOptionsTypeCode.get(futuresOptionsTypeCodeRaw());
    }

    /**
     * 0: N/A C: Call Options F: Futures P: Put Options.
     *
     * @return the value as it was sent
     */
    public char futuresOptionsTypeCodeRaw() {
        return (char) (buffer.getByte(offset + FUTURES_OPTIONS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorCode() {
        return investorCodeView.wrap(buffer, offset + INVESTOR_CODE_OFFSET);
    }

    /**
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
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
     * Bid Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTradingVolume() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Ask Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTradingVolume() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Bid Trading Value(trading price*trading volume).
     *
     * @return the raw integer, the value times ten to the power of BID_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidTradingValue() {
        return Codec.getTextDecimal(buffer, offset + BID_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Ask Trading Value(Trading price*trading volume).
     *
     * @return the raw integer, the value times ten to the power of ASK_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ASK_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Spread_Bid Trading volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long spreadBidTradingVolume() {
        return Codec.getDigits(buffer, offset + SPREAD_BID_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Spread_Ask Trading volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long spreadAskTradingVolume() {
        return Codec.getDigits(buffer, offset + SPREAD_ASK_TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Spread_Bid Trading value.
     *
     * @return the raw integer, the value times ten to the power of SPREAD_BID_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long spreadBidTradingValue() {
        return Codec.getTextDecimal(buffer, offset + SPREAD_BID_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Spread_Ask Trading value.
     *
     * @return the raw integer, the value times ten to the power of SPREAD_ASK_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long spreadAskTradingValue() {
        return Codec.getTextDecimal(buffer, offset + SPREAD_ASK_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("date=");
        Codec.appendText(builder, buffer, offset + DATE_OFFSET, 8);
        builder.append(", calculationTimeActivities=");
        Codec.appendText(builder, buffer, offset + CALCULATION_TIME_ACTIVITIES_OFFSET, 6);
        builder.append(", transactionStatusTypeCode=").append(transactionStatusTypeCode());
        builder.append(", productId=").append(productId());
        FuturesOptionsTypeCode futuresOptionsTypeCode = futuresOptionsTypeCode();
        if (futuresOptionsTypeCode == null) {
            builder.append(", futuresOptionsTypeCode=").append(futuresOptionsTypeCodeRaw());
        }
        else {
            builder.append(", futuresOptionsTypeCode=").append(futuresOptionsTypeCode.name());
        }
        builder.append(", investorCode=").append(investorCode());
        builder.append(", bidTradingVolume=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VOLUME_OFFSET, 10);
        builder.append(", askTradingVolume=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VOLUME_OFFSET, 10);
        builder.append(", bidTradingValue=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VALUE_OFFSET, 22);
        builder.append(", askTradingValue=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VALUE_OFFSET, 22);
        builder.append(", spreadBidTradingVolume=");
        Codec.appendText(builder, buffer, offset + SPREAD_BID_TRADING_VOLUME_OFFSET, 10);
        builder.append(", spreadAskTradingVolume=");
        Codec.appendText(builder, buffer, offset + SPREAD_ASK_TRADING_VOLUME_OFFSET, 10);
        builder.append(", spreadBidTradingValue=");
        Codec.appendText(builder, buffer, offset + SPREAD_BID_TRADING_VALUE_OFFSET, 22);
        builder.append(", spreadAskTradingValue=");
        Codec.appendText(builder, buffer, offset + SPREAD_ASK_TRADING_VALUE_OFFSET, 22);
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
