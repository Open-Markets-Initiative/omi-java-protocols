package omi.flyweights.cme.globex.settlements.sbe.v7_0.groups;

import omi.flyweights.cme.globex.settlements.sbe.v7_0.enums.MdUpdateAction;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.enums.PutOrCall;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Codec;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Flyweight;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Settle Group.
 *
 * <p>
 * Number of data blocks
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshSettleGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 182;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 0;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 1;

    /**
     * Where {@link #productGuid()} starts, from the entry's start.
     */
    public static final int PRODUCT_GUID_OFFSET = 2;

    /**
     * Where {@link #clearingProductCode()} starts, from the entry's start.
     */
    public static final int CLEARING_PRODUCT_CODE_OFFSET = 10;

    /**
     * Where {@link #securityType()} starts, from the entry's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 22;

    /**
     * Where {@link #securityExchange()} starts, from the entry's start.
     */
    public static final int SECURITY_EXCHANGE_OFFSET = 28;

    /**
     * Where {@link #maturityMonthYearYear()} starts, from the entry's start.
     */
    public static final int MATURITY_MONTH_YEAR_YEAR_OFFSET = 36;

    /**
     * Where {@link #maturityMonthYearMonth()} starts, from the entry's start.
     */
    public static final int MATURITY_MONTH_YEAR_MONTH_OFFSET = 38;

    /**
     * Where {@link #maturityMonthYearDay()} starts, from the entry's start.
     */
    public static final int MATURITY_MONTH_YEAR_DAY_OFFSET = 39;

    /**
     * Where {@link #maturityMonthYearWeek()} starts, from the entry's start.
     */
    public static final int MATURITY_MONTH_YEAR_WEEK_OFFSET = 40;

    /**
     * Where {@link #putOrCall()} starts, from the entry's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 41;

    /**
     * Where {@link #strikePriceMantissa()} starts, from the entry's start.
     */
    public static final int STRIKE_PRICE_MANTISSA_OFFSET = 42;

    /**
     * Where {@link #strikePriceExponent()} starts, from the entry's start.
     */
    public static final int STRIKE_PRICE_EXPONENT_OFFSET = 50;

    /**
     * Where {@link #underlyingProductGuid()} starts, from the entry's start.
     */
    public static final int UNDERLYING_PRODUCT_GUID_OFFSET = 51;

    /**
     * Where {@link #underlyingClearingProductCode()} starts, from the entry's start.
     */
    public static final int UNDERLYING_CLEARING_PRODUCT_CODE_OFFSET = 59;

    /**
     * Where {@link #underlyingSecurityType()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_TYPE_OFFSET = 71;

    /**
     * Where {@link #underlyingSecurityExchange()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_EXCHANGE_OFFSET = 77;

    /**
     * Where {@link #underlyingMaturityMonthYearYear()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_MONTH_YEAR_YEAR_OFFSET = 85;

    /**
     * Where {@link #underlyingMaturityMonthYearMonth()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_MONTH_YEAR_MONTH_OFFSET = 87;

    /**
     * Where {@link #underlyingMaturityMonthYearDay()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_MONTH_YEAR_DAY_OFFSET = 88;

    /**
     * Where {@link #underlyingMaturityMonthYearWeek()} starts, from the entry's start.
     */
    public static final int UNDERLYING_MATURITY_MONTH_YEAR_WEEK_OFFSET = 89;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 90;

    /**
     * Where {@link #instrumentGuid()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_GUID_OFFSET = 110;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 118;

    /**
     * Where {@link #formattedLastPxMantissa()} starts, from the entry's start.
     */
    public static final int FORMATTED_LAST_PX_MANTISSA_OFFSET = 122;

    /**
     * Where {@link #formattedLastPxExponent()} starts, from the entry's start.
     */
    public static final int FORMATTED_LAST_PX_EXPONENT_OFFSET = 130;

    /**
     * Where {@link #mdEntryPx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OFFSET = 131;

    /**
     * The decimal places of {@link #mdEntryPx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_DECIMALS = 9;

    /**
     * Where {@link #settlPriceType()} starts, from the entry's start.
     */
    public static final int SETTL_PRICE_TYPE_OFFSET = 139;

    /**
     * Where {@link #tradingReferenceDate()} starts, from the entry's start.
     */
    public static final int TRADING_REFERENCE_DATE_OFFSET = 140;

    /**
     * Where {@link #mdStatisticDesc()} starts, from the entry's start.
     */
    public static final int MD_STATISTIC_DESC_OFFSET = 142;

    private final TextView clearingProductCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView securityExchangeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView underlyingClearingProductCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView underlyingSecurityTypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView underlyingSecurityExchangeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mdStatisticDescView = new TextView(40, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshSettleGroupEntry() {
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
     * Market Data update action
     *
     * @return the value, or null when the protocol declares none for {@link #mdUpdateActionRaw()}
     */
    public MdUpdateAction mdUpdateAction() {
        return MdUpdateAction.get(mdUpdateActionRaw());
    }

    /**
     * Market Data update action
     *
     * @return the value as it was sent
     */
    public short mdUpdateActionRaw() {
        return (short) (buffer.getByte(offset + MD_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Indicates the type of price
     *
     * @return the character
     */
    public char mdEntryType() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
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
    public long formattedLastPxMantissa() {
        return Codec.getLongLE(buffer, offset + FORMATTED_LAST_PX_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte formattedLastPxExponent() {
        return buffer.getByte(offset + FORMATTED_LAST_PX_EXPONENT_OFFSET);
    }

    /**
     * Price in Globex decimal format. Sent only for the instruments listed on Globex
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_DECIMALS
     */
    public long mdEntryPx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OFFSET);
    }

    /**
     * SettlPriceType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte settlPriceType() {
        return buffer.getByte(offset + SETTL_PRICE_TYPE_OFFSET);
    }

    /**
     * FinalDaily
     *
     * @return bit 0 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeFinalDaily() {
        return (settlPriceType() & 1L) != 0L;
    }

    /**
     * Actual
     *
     * @return bit 1 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeActual() {
        return ((settlPriceType() >>> 1) & 1L) != 0L;
    }

    /**
     * Rounded
     *
     * @return bit 2 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeRounded() {
        return ((settlPriceType() >>> 2) & 1L) != 0L;
    }

    /**
     * Intraday
     *
     * @return bit 3 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeIntraday() {
        return ((settlPriceType() >>> 3) & 1L) != 0L;
    }

    /**
     * Cabinet
     *
     * @return bit 4 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeCabinet() {
        return ((settlPriceType() >>> 4) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 5 through 6 of {@link #settlPriceType()}
     */
    public int settlPriceTypeReserved6To() {
        return (int) ((settlPriceType() >>> 5) & 0x3L);
    }

    /**
     * NullValue
     *
     * @return bit 7 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeNullValue() {
        return ((settlPriceType() >>> 7) & 1L) != 0L;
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
     * An optional textual description for a statistic
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdStatisticDesc() {
        return mdStatisticDescView.wrap(buffer, offset + MD_STATISTIC_DESC_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append("mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append("mdUpdateAction=").append(mdUpdateAction.name());
        }
        builder.append(", mdEntryType=").append(mdEntryType());
        builder.append(", productGuid=").append(Long.toUnsignedString(productGuid()));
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
        builder.append(", formattedLastPxMantissa=").append(formattedLastPxMantissa());
        builder.append(", formattedLastPxExponent=").append(formattedLastPxExponent());
        builder.append(", mdEntryPx=").append(mdEntryPx());
        builder.append(", settlPriceType=").append(settlPriceType());
        builder.append(", tradingReferenceDate=").append(tradingReferenceDate());
        builder.append(", mdStatisticDesc=").append(mdStatisticDesc());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
