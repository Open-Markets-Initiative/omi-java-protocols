package omi.flyweights.cme.globex.settlements.sbe.v7_0.groups;

import omi.flyweights.cme.globex.settlements.sbe.v7_0.enums.HighPxInd;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.enums.LowPxInd;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.enums.PutOrCall;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Codec;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Flyweight;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh High Low Group.
 *
 * <p>
 * Number of data blocks
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshHighLowGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 142;

    /**
     * Where {@link #productGuid()} starts, from the entry's start.
     */
    public static final int PRODUCT_GUID_OFFSET = 0;

    /**
     * Where {@link #clearingProductCode()} starts, from the entry's start.
     */
    public static final int CLEARING_PRODUCT_CODE_OFFSET = 8;

    /**
     * Where {@link #securityType()} starts, from the entry's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 20;

    /**
     * Where {@link #securityExchange()} starts, from the entry's start.
     */
    public static final int SECURITY_EXCHANGE_OFFSET = 26;

    /**
     * Where {@link #maturityMonthYearYear()} starts, from the entry's start.
     */
    public static final int MATURITY_MONTH_YEAR_YEAR_OFFSET = 34;

    /**
     * Where {@link #maturityMonthYearMonth()} starts, from the entry's start.
     */
    public static final int MATURITY_MONTH_YEAR_MONTH_OFFSET = 36;

    /**
     * Where {@link #maturityMonthYearDay()} starts, from the entry's start.
     */
    public static final int MATURITY_MONTH_YEAR_DAY_OFFSET = 37;

    /**
     * Where {@link #maturityMonthYearWeek()} starts, from the entry's start.
     */
    public static final int MATURITY_MONTH_YEAR_WEEK_OFFSET = 38;

    /**
     * Where {@link #putOrCall()} starts, from the entry's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 39;

    /**
     * Where {@link #strikePriceMantissa()} starts, from the entry's start.
     */
    public static final int STRIKE_PRICE_MANTISSA_OFFSET = 40;

    /**
     * Where {@link #strikePriceExponent()} starts, from the entry's start.
     */
    public static final int STRIKE_PRICE_EXPONENT_OFFSET = 48;

    /**
     * Where {@link #underlyingProductGuid()} starts, from the entry's start.
     */
    public static final int UNDERLYING_PRODUCT_GUID_OFFSET = 49;

    /**
     * Where {@link #underlyingClearingProductCode()} starts, from the entry's start.
     */
    public static final int UNDERLYING_CLEARING_PRODUCT_CODE_OFFSET = 57;

    /**
     * Where {@link #underlyingSecurityType()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_TYPE_OFFSET = 69;

    /**
     * Where {@link #underlyingSecurityExchange()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_EXCHANGE_OFFSET = 75;

    /**
     * Where {@link #underlyingMaturityMonthYearYear()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_MONTH_YEAR_YEAR_OFFSET = 83;

    /**
     * Where {@link #underlyingMaturityMonthYearMonth()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_MONTH_YEAR_MONTH_OFFSET = 85;

    /**
     * Where {@link #underlyingMaturityMonthYearDay()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_MONTH_YEAR_DAY_OFFSET = 86;

    /**
     * Where {@link #underlyingMaturityMonthYearWeek()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_MONTH_YEAR_WEEK_OFFSET = 87;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 88;

    /**
     * Where {@link #instrumentGuid()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_GUID_OFFSET = 108;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 116;

    /**
     * Where {@link #lowPxMantissa()} starts, from the entry's start.
     */
    public static final int LOW_PX_MANTISSA_OFFSET = 120;

    /**
     * Where {@link #lowPxExponent()} starts, from the entry's start.
     */
    public static final int LOW_PX_EXPONENT_OFFSET = 128;

    /**
     * Where {@link #lowPxInd()} starts, from the entry's start.
     */
    public static final int LOW_PX_IND_OFFSET = 129;

    /**
     * Where {@link #highPxMantissa()} starts, from the entry's start.
     */
    public static final int HIGH_PX_MANTISSA_OFFSET = 130;

    /**
     * Where {@link #highPxExponent()} starts, from the entry's start.
     */
    public static final int HIGH_PX_EXPONENT_OFFSET = 138;

    /**
     * Where {@link #highPxInd()} starts, from the entry's start.
     */
    public static final int HIGH_PX_IND_OFFSET = 139;

    /**
     * Where {@link #tradingReferenceDate()} starts, from the entry's start.
     */
    public static final int TRADING_REFERENCE_DATE_OFFSET = 140;

    private final TextView clearingProductCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView securityExchangeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView underlyingClearingProductCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView underlyingSecurityTypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView underlyingSecurityExchangeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshHighLowGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Product GUID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long productGuid() {
        return Codec.getLongLE(buffer, offset + PRODUCT_GUID_OFFSET);
    }

    /**
     * Clearing Product Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingProductCode() {
        return clearingProductCodeView.wrap(buffer, offset + CLEARING_PRODUCT_CODE_OFFSET);
    }

    /**
     * Security Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Security Type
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
     * Security Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityExchange() {
        return securityExchangeView.wrap(buffer, offset + SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * Security Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityExchangeRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * YYYY
     *
     * @return the value
     */
    public int maturityMonthYearYear() {
        return Codec.getShortLE(buffer, offset + MATURITY_MONTH_YEAR_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * MM
     *
     * @return the value
     */
    public short maturityMonthYearMonth() {
        return (short) (buffer.getByte(offset + MATURITY_MONTH_YEAR_MONTH_OFFSET) & 0xFF);
    }

    /**
     * DD
     *
     * @return the value
     */
    public short maturityMonthYearDay() {
        return (short) (buffer.getByte(offset + MATURITY_MONTH_YEAR_DAY_OFFSET) & 0xFF);
    }

    /**
     * WW
     *
     * @return the value
     */
    public short maturityMonthYearWeek() {
        return (short) (buffer.getByte(offset + MATURITY_MONTH_YEAR_WEEK_OFFSET) & 0xFF);
    }

    /**
     * Put or call indicator
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put or call indicator
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long strikePriceMantissa() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte strikePriceExponent() {
        return buffer.getByte(offset + STRIKE_PRICE_EXPONENT_OFFSET);
    }

    /**
     * Underlying Product GUID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long underlyingProductGuid() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PRODUCT_GUID_OFFSET);
    }

    /**
     * Underlying Clearing Product Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingClearingProductCode() {
        return underlyingClearingProductCodeView.wrap(buffer, offset + UNDERLYING_CLEARING_PRODUCT_CODE_OFFSET);
    }

    /**
     * Underlying Security Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityType() {
        return underlyingSecurityTypeView.wrap(buffer, offset + UNDERLYING_SECURITY_TYPE_OFFSET);
    }

    /**
     * Underlying Security Type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingSecurityTypeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLYING_SECURITY_TYPE_OFFSET);
    }

    /**
     * Underlying Security Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityExchange() {
        return underlyingSecurityExchangeView.wrap(buffer, offset + UNDERLYING_SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * Underlying Security Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingSecurityExchangeRaw() {
        return Codec.getLongBE(buffer, offset + UNDERLYING_SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * YYYY
     *
     * @return the value
     */
    public int underlyingMaturityMonthYearYear() {
        return Codec.getShortLE(buffer, offset + UNDERLYING_MATURITY_MONTH_YEAR_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * MM
     *
     * @return the value
     */
    public short underlyingMaturityMonthYearMonth() {
        return (short) (buffer.getByte(offset + UNDERLYING_MATURITY_MONTH_YEAR_MONTH_OFFSET) & 0xFF);
    }

    /**
     * DD
     *
     * @return the value
     */
    public short underlyingMaturityMonthYearDay() {
        return (short) (buffer.getByte(offset + UNDERLYING_MATURITY_MONTH_YEAR_DAY_OFFSET) & 0xFF);
    }

    /**
     * WW
     *
     * @return the value
     */
    public short underlyingMaturityMonthYearWeek() {
        return (short) (buffer.getByte(offset + UNDERLYING_MATURITY_MONTH_YEAR_WEEK_OFFSET) & 0xFF);
    }

    /**
     * Contract name, symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * External unique instrument ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentGuid() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_GUID_OFFSET);
    }

    /**
     * Security ID
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long lowPxMantissa() {
        return Codec.getLongLE(buffer, offset + LOW_PX_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte lowPxExponent() {
        return buffer.getByte(offset + LOW_PX_EXPONENT_OFFSET);
    }

    /**
     * Low price origin indicator
     *
     * @return the value, or null when the protocol declares none for {@link #lowPxIndRaw()}
     */
    public LowPxInd lowPxInd() {
        return LowPxInd.get(lowPxIndRaw());
    }

    /**
     * Low price origin indicator
     *
     * @return the value as it was sent
     */
    public char lowPxIndRaw() {
        return (char) (buffer.getByte(offset + LOW_PX_IND_OFFSET) & 0xFF);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long highPxMantissa() {
        return Codec.getLongLE(buffer, offset + HIGH_PX_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte highPxExponent() {
        return buffer.getByte(offset + HIGH_PX_EXPONENT_OFFSET);
    }

    /**
     * High price origin indicator
     *
     * @return the value, or null when the protocol declares none for {@link #highPxIndRaw()}
     */
    public HighPxInd highPxInd() {
        return HighPxInd.get(highPxIndRaw());
    }

    /**
     * High price origin indicator
     *
     * @return the value as it was sent
     */
    public char highPxIndRaw() {
        return (char) (buffer.getByte(offset + HIGH_PX_IND_OFFSET) & 0xFF);
    }

    /**
     * Business date corresponding to a statistic entry
     *
     * @return the value
     */
    public int tradingReferenceDate() {
        return Codec.getShortLE(buffer, offset + TRADING_REFERENCE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("productGuid=").append(Long.toUnsignedString(productGuid()));
        builder.append(", clearingProductCode=").append(clearingProductCode());
        builder.append(", securityType=").append(securityType());
        builder.append(", securityExchange=").append(securityExchange());
        builder.append(", maturityMonthYearYear=").append(maturityMonthYearYear());
        builder.append(", maturityMonthYearMonth=").append(maturityMonthYearMonth());
        builder.append(", maturityMonthYearDay=").append(maturityMonthYearDay());
        builder.append(", maturityMonthYearWeek=").append(maturityMonthYearWeek());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", strikePriceMantissa=").append(strikePriceMantissa());
        builder.append(", strikePriceExponent=").append(strikePriceExponent());
        builder.append(", underlyingProductGuid=").append(Long.toUnsignedString(underlyingProductGuid()));
        builder.append(", underlyingClearingProductCode=").append(underlyingClearingProductCode());
        builder.append(", underlyingSecurityType=").append(underlyingSecurityType());
        builder.append(", underlyingSecurityExchange=").append(underlyingSecurityExchange());
        builder.append(", underlyingMaturityMonthYearYear=").append(underlyingMaturityMonthYearYear());
        builder.append(", underlyingMaturityMonthYearMonth=").append(underlyingMaturityMonthYearMonth());
        builder.append(", underlyingMaturityMonthYearDay=").append(underlyingMaturityMonthYearDay());
        builder.append(", underlyingMaturityMonthYearWeek=").append(underlyingMaturityMonthYearWeek());
        builder.append(", symbol=").append(symbol());
        builder.append(", instrumentGuid=").append(Long.toUnsignedString(instrumentGuid()));
        builder.append(", securityId=").append(securityId());
        builder.append(", lowPxMantissa=").append(lowPxMantissa());
        builder.append(", lowPxExponent=").append(lowPxExponent());
        LowPxInd lowPxInd = lowPxInd();
        if (lowPxInd == null) {
            builder.append(", lowPxInd=").append(lowPxIndRaw());
        }
        else {
            builder.append(", lowPxInd=").append(lowPxInd.name());
        }
        builder.append(", highPxMantissa=").append(highPxMantissa());
        builder.append(", highPxExponent=").append(highPxExponent());
        HighPxInd highPxInd = highPxInd();
        if (highPxInd == null) {
            builder.append(", highPxInd=").append(highPxIndRaw());
        }
        else {
            builder.append(", highPxInd=").append(highPxInd.name());
        }
        builder.append(", tradingReferenceDate=").append(tradingReferenceDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
