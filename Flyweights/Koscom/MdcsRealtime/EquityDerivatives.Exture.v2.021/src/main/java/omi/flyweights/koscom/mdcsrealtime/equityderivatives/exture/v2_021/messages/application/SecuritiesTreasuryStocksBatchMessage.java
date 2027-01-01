package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.TrearsuryStockTradingMethodTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.TreasuryStockAskBidTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesTreasuryStocksBatchMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Treasury Stocks Batch reference data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesTreasuryStocksBatchMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Treasury Stocks Batch Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 130;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #treasuryStockReportId()} starts, from the message's start.
     */
    public static final int TREASURY_STOCK_REPORT_ID_OFFSET = 20;

    /**
     * Where {@link #treasuryStockAskBidTypeCode()} starts, from the message's start.
     */
    public static final int TREASURY_STOCK_ASK_BID_TYPE_CODE_OFFSET = 25;

    /**
     * Where {@link #treasuryStockApplicationDate()} starts, from the message's start.
     */
    public static final int TREASURY_STOCK_APPLICATION_DATE_OFFSET = 26;

    /**
     * Where {@link #treasuryStockTradingStartDate()} starts, from the message's start.
     */
    public static final int TREASURY_STOCK_TRADING_START_DATE_OFFSET = 34;

    /**
     * Where {@link #treasuryStockTradingEndDate()} starts, from the message's start.
     */
    public static final int TREASURY_STOCK_TRADING_END_DATE_OFFSET = 42;

    /**
     * Where {@link #trearsuryStockTradingMethodTypeCode()} starts, from the message's start.
     */
    public static final int TREARSURY_STOCK_TRADING_METHOD_TYPE_CODE_OFFSET = 50;

    /**
     * Where {@link #marketParticipantNumber()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_NUMBER_OFFSET = 51;

    /**
     * Where {@link #buyingVolumeOpenSinglePriceSession()} starts, from the message's start.
     */
    public static final int BUYING_VOLUME_OPEN_SINGLE_PRICE_SESSION_OFFSET = 56;

    /**
     * Where {@link #buyingVolumeRegularSession()} starts, from the message's start.
     */
    public static final int BUYING_VOLUME_REGULAR_SESSION_OFFSET = 68;

    /**
     * Where {@link #buyingVolumeBlockTradingInOffHoursSession()} starts, from the message's start.
     */
    public static final int BUYING_VOLUME_BLOCK_TRADING_IN_OFF_HOURS_SESSION_OFFSET = 80;

    /**
     * Where {@link #accumulatedTradingQuantity()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_QUANTITY_OFFSET = 92;

    /**
     * Where {@link #accumulatedTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VALUE_OFFSET = 107;

    /**
     * The decimal places of {@link #accumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 129;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView treasuryStockReportIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView marketParticipantNumberView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesTreasuryStocksBatchMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView treasuryStockReportId() {
        return treasuryStockReportIdView.wrap(buffer, offset + TREASURY_STOCK_REPORT_ID_OFFSET);
    }

    /**
     * 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long treasuryStockReportIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TREASURY_STOCK_REPORT_ID_OFFSET);
    }

    /**
     * Ask/Bid_Type Code 1. Ask 2. Bid 3. Ask + Bid.
     *
     * @return the value, or null when the protocol declares none for {@link #treasuryStockAskBidTypeCodeRaw()}
     */
    public TreasuryStockAskBidTypeCode treasuryStockAskBidTypeCode() {
        return TreasuryStockAskBidTypeCode.get(treasuryStockAskBidTypeCodeRaw());
    }

    /**
     * Ask/Bid_Type Code 1. Ask 2. Bid 3. Ask + Bid.
     *
     * @return the value as it was sent
     */
    public char treasuryStockAskBidTypeCodeRaw() {
        return (char) (buffer.getByte(offset + TREASURY_STOCK_ASK_BID_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A date to submit a bid price for treasury stock.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long treasuryStockApplicationDate() {
        return Codec.getClock(buffer, offset + TREASURY_STOCK_APPLICATION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Start date of buying treasury stock.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long treasuryStockTradingStartDate() {
        return Codec.getClock(buffer, offset + TREASURY_STOCK_TRADING_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * End date of buying treasury stock.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long treasuryStockTradingEndDate() {
        return Codec.getClock(buffer, offset + TREASURY_STOCK_TRADING_END_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Trading Method Type Code 0: N/A 1: Treasury Stocks in General 2: Treasury Stocks including Bank of Korea 3.Treasury Stocks including Government *2,3: The trade is only available with block trading in .
     *
     * @return the value, or null when the protocol declares none for {@link #trearsuryStockTradingMethodTypeCodeRaw()}
     */
    public TrearsuryStockTradingMethodTypeCode trearsuryStockTradingMethodTypeCode() {
        return TrearsuryStockTradingMethodTypeCode.get(trearsuryStockTradingMethodTypeCodeRaw());
    }

    /**
     * Trading Method Type Code 0: N/A 1: Treasury Stocks in General 2: Treasury Stocks including Bank of Korea 3.Treasury Stocks including Government *2,3: The trade is only available with block trading in .
     *
     * @return the value as it was sent
     */
    public char trearsuryStockTradingMethodTypeCodeRaw() {
        return (char) (buffer.getByte(offset + TREARSURY_STOCK_TRADING_METHOD_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantNumber() {
        return marketParticipantNumberView.wrap(buffer, offset + MARKET_PARTICIPANT_NUMBER_OFFSET);
    }

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MARKET_PARTICIPANT_NUMBER_OFFSET);
    }

    /**
     * An amount of treasury stock that a company plans to buy during the opening single price session.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyingVolumeOpenSinglePriceSession() {
        return Codec.getDigits(buffer, offset + BUYING_VOLUME_OPEN_SINGLE_PRICE_SESSION_OFFSET, 12);
    }

    /**
     * An amount of treasury stock that a company plans to buy during the regular session.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyingVolumeRegularSession() {
        return Codec.getDigits(buffer, offset + BUYING_VOLUME_REGULAR_SESSION_OFFSET, 12);
    }

    /**
     * An amount of treasury stock that a company plans to buy during off-hours session.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyingVolumeBlockTradingInOffHoursSession() {
        return Codec.getDigits(buffer, offset + BUYING_VOLUME_BLOCK_TRADING_IN_OFF_HOURS_SESSION_OFFSET, 12);
    }

    /**
     * Accumulated trading quantity of treasury stock.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedTradingQuantity() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_TRADING_QUANTITY_OFFSET, 15);
    }

    /**
     * Accumulated trading value of treasury stock.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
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
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", treasuryStockReportId=").append(treasuryStockReportId());
        TreasuryStockAskBidTypeCode treasuryStockAskBidTypeCode = treasuryStockAskBidTypeCode();
        if (treasuryStockAskBidTypeCode == null) {
            builder.append(", treasuryStockAskBidTypeCode=").append(treasuryStockAskBidTypeCodeRaw());
        }
        else {
            builder.append(", treasuryStockAskBidTypeCode=").append(treasuryStockAskBidTypeCode.name());
        }
        builder.append(", treasuryStockApplicationDate=");
        Codec.appendText(builder, buffer, offset + TREASURY_STOCK_APPLICATION_DATE_OFFSET, 8);
        builder.append(", treasuryStockTradingStartDate=");
        Codec.appendText(builder, buffer, offset + TREASURY_STOCK_TRADING_START_DATE_OFFSET, 8);
        builder.append(", treasuryStockTradingEndDate=");
        Codec.appendText(builder, buffer, offset + TREASURY_STOCK_TRADING_END_DATE_OFFSET, 8);
        TrearsuryStockTradingMethodTypeCode trearsuryStockTradingMethodTypeCode = trearsuryStockTradingMethodTypeCode();
        if (trearsuryStockTradingMethodTypeCode == null) {
            builder.append(", trearsuryStockTradingMethodTypeCode=").append(trearsuryStockTradingMethodTypeCodeRaw());
        }
        else {
            builder.append(", trearsuryStockTradingMethodTypeCode=").append(trearsuryStockTradingMethodTypeCode.name());
        }
        builder.append(", marketParticipantNumber=").append(marketParticipantNumber());
        builder.append(", buyingVolumeOpenSinglePriceSession=");
        Codec.appendText(builder, buffer, offset + BUYING_VOLUME_OPEN_SINGLE_PRICE_SESSION_OFFSET, 12);
        builder.append(", buyingVolumeRegularSession=");
        Codec.appendText(builder, buffer, offset + BUYING_VOLUME_REGULAR_SESSION_OFFSET, 12);
        builder.append(", buyingVolumeBlockTradingInOffHoursSession=");
        Codec.appendText(builder, buffer, offset + BUYING_VOLUME_BLOCK_TRADING_IN_OFF_HOURS_SESSION_OFFSET, 12);
        builder.append(", accumulatedTradingQuantity=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_QUANTITY_OFFSET, 15);
        builder.append(", accumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 22);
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
