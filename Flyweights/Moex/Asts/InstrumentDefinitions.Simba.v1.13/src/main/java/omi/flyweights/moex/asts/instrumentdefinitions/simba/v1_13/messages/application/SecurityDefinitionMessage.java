package omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.messages.application;

import omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.enums.TradingSessionId;
import omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.enums.TradingSessionSubId;
import omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.types.Codec;
import omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.types.DecodeException;
import omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.types.Flyweight;
import omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.types.Message;
import omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.types.TextView;

/**
 * Represents the SecurityDefinitionMessage message from the InstrumentDefinitions protocol.
 *
 * <p>
 * SecurityDefinitionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 111;

    /**
     * Where {@link #totNumReports()} starts, from the message's start.
     */
    public static final int TOT_NUM_REPORTS_OFFSET = 0;

    /**
     * Where {@link #board()} starts, from the message's start.
     */
    public static final int BOARD_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 20;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 21;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 22;

    /**
     * Where {@link #roundLot()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFSET = 28;

    /**
     * Where {@link #lotDivider()} starts, from the message's start.
     */
    public static final int LOT_DIVIDER_OFFSET = 32;

    /**
     * Where {@link #pricePrecision()} starts, from the message's start.
     */
    public static final int PRICE_PRECISION_OFFSET = 34;

    /**
     * Where {@link #minPriceIncrement()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_OFFSET = 35;

    /**
     * The decimal places of {@link #minPriceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_DECIMALS = 9;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 43;

    /**
     * Where {@link #faceValue()} starts, from the message's start.
     */
    public static final int FACE_VALUE_OFFSET = 47;

    /**
     * The decimal places of {@link #faceValue()}: its raw integer is the value times ten to this power.
     */
    public static final int FACE_VALUE_DECIMALS = 9;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 55;

    /**
     * Where {@link #settlDate1Year()} starts, from the message's start.
     */
    public static final int SETTL_DATE_1_YEAR_OFFSET = 59;

    /**
     * Where {@link #settlDate1Month()} starts, from the message's start.
     */
    public static final int SETTL_DATE_1_MONTH_OFFSET = 61;

    /**
     * Where {@link #settlDate1Day()} starts, from the message's start.
     */
    public static final int SETTL_DATE_1_DAY_OFFSET = 62;

    /**
     * Where {@link #settlDate2Year()} starts, from the message's start.
     */
    public static final int SETTL_DATE_2_YEAR_OFFSET = 63;

    /**
     * Where {@link #settlDate2Month()} starts, from the message's start.
     */
    public static final int SETTL_DATE_2_MONTH_OFFSET = 65;

    /**
     * Where {@link #settlDate2Day()} starts, from the message's start.
     */
    public static final int SETTL_DATE_2_DAY_OFFSET = 66;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 67;

    /**
     * Where {@link #baseSwapPx()} starts, from the message's start.
     */
    public static final int BASE_SWAP_PX_OFFSET = 79;

    /**
     * The decimal places of {@link #baseSwapPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BASE_SWAP_PX_DECIMALS = 9;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 87;

    /**
     * Where {@link #lowLimitPx()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PX_OFFSET = 88;

    /**
     * The decimal places of {@link #lowLimitPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PX_DECIMALS = 9;

    /**
     * Where {@link #highLimitPx()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PX_OFFSET = 96;

    /**
     * The decimal places of {@link #highLimitPx()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PX_DECIMALS = 9;

    /**
     * Where {@link #secStatus()} starts, from the message's start.
     */
    public static final int SEC_STATUS_OFFSET = 104;

    /**
     * Where {@link #encodedSecurityDescEncodedSecurityDescLength()} starts, from the message's start.
     */
    public static final int ENCODED_SECURITY_DESC_ENCODED_SECURITY_DESC_LENGTH_OFFSET = 105;

    /**
     * Where {@link #encodedSecurityDescData()} starts, from the message's start.
     */
    public static final int ENCODED_SECURITY_DESC_DATA_OFFSET = 107;

    private final TextView boardView = new TextView(4, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView securityTypeView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(4, (byte) ' ', false, true);

    private final TextView settlCurrencyView = new TextView(4, (byte) ' ', false, true);

    private final TextView settlTypeView = new TextView(12, (byte) ' ', false, true);

    private final TextView encodedSecurityDescDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView securityDescDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView encodedShortSecurityDescDataView = new TextView(0, (byte) ' ', false, false);

    private int encodedSecurityDescDataStart;

    private int encodedSecurityDescDataEnd;

    private int securityDescDataStart;

    private int securityDescDataEnd;

    private int encodedShortSecurityDescDataStart;

    private int encodedShortSecurityDescDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = ENCODED_SECURITY_DESC_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = encodedSecurityDescEncodedSecurityDescLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Encoded Security Desc Data of " + count + " bytes");
        }
        encodedSecurityDescDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        encodedSecurityDescDataEnd = (int) at;

        at = encodedSecurityDescDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityDescSecurityDescLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Security Desc Data of " + count + " bytes");
        }
        securityDescDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityDescDataEnd = (int) at;

        at = securityDescDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = encodedShortSecurityDescEncodedShortSecurityDescLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Encoded Short Security Desc Data of " + count + " bytes");
        }
        encodedShortSecurityDescDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        encodedShortSecurityDescDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * TotNumReports
     *
     * @return the value
     */
    public long totNumReports() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_REPORTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Board
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView board() {
        return boardView.wrap(buffer, offset + BOARD_OFFSET);
    }

    /**
     * Board
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardRaw() {
        return (Codec.getIntBE(buffer, offset + BOARD_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * TradingSessionID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * TradingSessionID
     *
     * @return the value as it was sent
     */
    public char tradingSessionIdRaw() {
        return (char) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * TradingSessionSubID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * TradingSessionSubID
     *
     * @return the value as it was sent
     */
    public char tradingSessionSubIdRaw() {
        return (char) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * SecurityType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * SecurityType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * RoundLot
     *
     * @return the value
     */
    public long roundLot() {
        return Codec.getIntLE(buffer, offset + ROUND_LOT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * LotDivider
     *
     * @return the value
     */
    public int lotDivider() {
        return Codec.getShortLE(buffer, offset + LOT_DIVIDER_OFFSET) & 0xFFFF;
    }

    /**
     * PricePrecision
     *
     * @return the value
     */
    public short pricePrecision() {
        return (short) (buffer.getByte(offset + PRICE_PRECISION_OFFSET) & 0xFF);
    }

    /**
     * MinPriceIncrement
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_DECIMALS
     */
    public long minPriceIncrement() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_OFFSET);
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return (Codec.getIntBE(buffer, offset + CURRENCY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * FaceValue
     *
     * @return the raw integer, the value times ten to the power of FACE_VALUE_DECIMALS
     */
    public long faceValue() {
        return Codec.getLongLE(buffer, offset + FACE_VALUE_OFFSET);
    }

    /**
     * SettlCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlCurrency() {
        return settlCurrencyView.wrap(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * SettlCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlCurrencyRaw() {
        return (Codec.getIntBE(buffer, offset + SETTL_CURRENCY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * year
     *
     * @return the value
     */
    public int settlDate1Year() {
        return Codec.getShortLE(buffer, offset + SETTL_DATE_1_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * month
     *
     * @return the value
     */
    public short settlDate1Month() {
        return (short) (buffer.getByte(offset + SETTL_DATE_1_MONTH_OFFSET) & 0xFF);
    }

    /**
     * day
     *
     * @return the value
     */
    public short settlDate1Day() {
        return (short) (buffer.getByte(offset + SETTL_DATE_1_DAY_OFFSET) & 0xFF);
    }

    /**
     * year
     *
     * @return the value
     */
    public int settlDate2Year() {
        return Codec.getShortLE(buffer, offset + SETTL_DATE_2_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * month
     *
     * @return the value
     */
    public short settlDate2Month() {
        return (short) (buffer.getByte(offset + SETTL_DATE_2_MONTH_OFFSET) & 0xFF);
    }

    /**
     * day
     *
     * @return the value
     */
    public short settlDate2Day() {
        return (short) (buffer.getByte(offset + SETTL_DATE_2_DAY_OFFSET) & 0xFF);
    }

    /**
     * SettlType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlType() {
        return settlTypeView.wrap(buffer, offset + SETTL_TYPE_OFFSET);
    }

    /**
     * BaseSwapPx
     *
     * @return the raw integer, the value times ten to the power of BASE_SWAP_PX_DECIMALS
     */
    public long baseSwapPx() {
        return Codec.getLongLE(buffer, offset + BASE_SWAP_PX_OFFSET);
    }

    /**
     * MarketSegmentID
     *
     * @return the character
     */
    public char marketSegmentId() {
        return (char) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * LowLimitPx
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PX_DECIMALS
     */
    public long lowLimitPx() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PX_OFFSET);
    }

    /**
     * HighLimitPx
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PX_DECIMALS
     */
    public long highLimitPx() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PX_OFFSET);
    }

    /**
     * SecStatus
     *
     * @return the character
     */
    public char secStatus() {
        return (char) (buffer.getByte(offset + SEC_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Encoded Security Desc Length
     *
     * @return the value
     */
    public int encodedSecurityDescEncodedSecurityDescLength() {
        return Codec.getShortLE(buffer, offset + ENCODED_SECURITY_DESC_ENCODED_SECURITY_DESC_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Encoded Security Desc Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView encodedSecurityDescData() {
        return encodedSecurityDescDataView.wrap(buffer, offset + ENCODED_SECURITY_DESC_DATA_OFFSET, encodedSecurityDescDataEnd - encodedSecurityDescDataStart);
    }

    /**
     * Security Desc Length
     *
     * @return the value
     */
    public int securityDescSecurityDescLength() {
        return Codec.getShortLE(buffer, offset + offsetOfSecurityDescSecurityDescLength()) & 0xFFFF;
    }

    private int offsetOfSecurityDescSecurityDescLength() {
        return encodedSecurityDescDataEnd;
    }

    /**
     * Security Desc Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView securityDescData() {
        return securityDescDataView.wrap(buffer, offset + offsetOfSecurityDescData(), securityDescDataEnd - securityDescDataStart);
    }

    private int offsetOfSecurityDescData() {
        return encodedSecurityDescDataEnd + 2;
    }

    /**
     * Encoded Short Security Desc Length
     *
     * @return the value
     */
    public int encodedShortSecurityDescEncodedShortSecurityDescLength() {
        return Codec.getShortLE(buffer, offset + offsetOfEncodedShortSecurityDescEncodedShortSecurityDescLength()) & 0xFFFF;
    }

    private int offsetOfEncodedShortSecurityDescEncodedShortSecurityDescLength() {
        return securityDescDataEnd;
    }

    /**
     * Encoded Short Security Desc Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView encodedShortSecurityDescData() {
        return encodedShortSecurityDescDataView.wrap(buffer, offset + offsetOfEncodedShortSecurityDescData(), encodedShortSecurityDescDataEnd - encodedShortSecurityDescDataStart);
    }

    private int offsetOfEncodedShortSecurityDescData() {
        return securityDescDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("totNumReports=").append(totNumReports());
        builder.append(", board=").append(board());
        builder.append(", symbol=").append(symbol());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        builder.append(", securityType=").append(securityType());
        builder.append(", roundLot=").append(roundLot());
        builder.append(", lotDivider=").append(lotDivider());
        builder.append(", pricePrecision=").append(pricePrecision());
        builder.append(", minPriceIncrement=").append(minPriceIncrement());
        builder.append(", currency=").append(currency());
        builder.append(", faceValue=").append(faceValue());
        builder.append(", settlCurrency=").append(settlCurrency());
        builder.append(", settlDate1Year=").append(settlDate1Year());
        builder.append(", settlDate1Month=").append(settlDate1Month());
        builder.append(", settlDate1Day=").append(settlDate1Day());
        builder.append(", settlDate2Year=").append(settlDate2Year());
        builder.append(", settlDate2Month=").append(settlDate2Month());
        builder.append(", settlDate2Day=").append(settlDate2Day());
        builder.append(", settlType=").append(settlType());
        builder.append(", baseSwapPx=").append(baseSwapPx());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", lowLimitPx=").append(lowLimitPx());
        builder.append(", highLimitPx=").append(highLimitPx());
        builder.append(", secStatus=").append(secStatus());
        builder.append(", encodedSecurityDescEncodedSecurityDescLength=").append(encodedSecurityDescEncodedSecurityDescLength());
        builder.append(", encodedSecurityDescData=").append(encodedSecurityDescData());
        builder.append(", securityDescSecurityDescLength=").append(securityDescSecurityDescLength());
        builder.append(", securityDescData=").append(securityDescData());
        builder.append(", encodedShortSecurityDescEncodedShortSecurityDescLength=").append(encodedShortSecurityDescEncodedShortSecurityDescLength());
        builder.append(", encodedShortSecurityDescData=").append(encodedShortSecurityDescData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
