package omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.groups;

import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.enums.MdEntryType;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.enums.MdUpdateAction;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.Codec;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.Flyweight;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Btec Group.
 *
 * <p>
 * Number of data blocks
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshBtecGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 0;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 1;

    /**
     * Where {@link #mdEntryPxMantissa()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_MANTISSA_OFFSET = 2;

    /**
     * Where {@link #mdEntryPxExponent()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_EXPONENT_OFFSET = 10;

    /**
     * Where {@link #mdEntrySize()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 11;

    /**
     * Where {@link #mdPriceLevel()} starts, from the entry's start.
     */
    public static final int MD_PRICE_LEVEL_OFFSET = 15;

    /**
     * Where {@link #tradeVolume()} starts, from the entry's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 16;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 20;

    /**
     * Where {@link #maturityDate()} starts, from the entry's start.
     */
    public static final int MATURITY_DATE_OFFSET = 40;

    /**
     * Where {@link #securityAltId()} starts, from the entry's start.
     */
    public static final int SECURITY_ALT_ID_OFFSET = 42;

    /**
     * Where {@link #securityAltIdSource()} starts, from the entry's start.
     */
    public static final int SECURITY_ALT_ID_SOURCE_OFFSET = 54;

    /**
     * Where {@link #couponRateMantissa()} starts, from the entry's start.
     */
    public static final int COUPON_RATE_MANTISSA_OFFSET = 55;

    /**
     * Where {@link #couponRateExponent()} starts, from the entry's start.
     */
    public static final int COUPON_RATE_EXPONENT_OFFSET = 59;

    /**
     * Where {@link #tradeCondition()} starts, from the entry's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 60;

    /**
     * Where {@link #priceType()} starts, from the entry's start.
     */
    public static final int PRICE_TYPE_OFFSET = 61;

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityAltIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshBtecGroupEntry() {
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
     * Indicates the type of Market Data update action
     *
     * @return the value, or null when the protocol declares none for {@link #mdUpdateActionRaw()}
     */
    public MdUpdateAction mdUpdateAction() {
        return MdUpdateAction.get(mdUpdateActionRaw());
    }

    /**
     * Indicates the type of Market Data update action
     *
     * @return the value as it was sent
     */
    public short mdUpdateActionRaw() {
        return (short) (buffer.getByte(offset + MD_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Indicates the type of Market Data entry
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * Indicates the type of Market Data entry
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long mdEntryPxMantissa() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte mdEntryPxExponent() {
        return buffer.getByte(offset + MD_ENTRY_PX_EXPONENT_OFFSET);
    }

    /**
     * Quantity or volume represented by the Market Data Entry
     *
     * @return the value
     */
    public long mdEntrySize() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price level in the book
     *
     * @return the value
     */
    public short mdPriceLevel() {
        return (short) (buffer.getByte(offset + MD_PRICE_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Total traded volume since the beginning of the session. If this tag is not present, then there is no volume
     *
     * @return the value
     */
    public long tradeVolume() {
        return Codec.getIntLE(buffer, offset + TRADE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contract symbol, name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument Maturity Date
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getShortLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * CUSIP
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityAltId() {
        return securityAltIdView.wrap(buffer, offset + SECURITY_ALT_ID_OFFSET);
    }

    /**
     * Identifies class or source of the SecurityAltID (455) value
     *
     * @return the character
     */
    public char securityAltIdSource() {
        return (char) (buffer.getByte(offset + SECURITY_ALT_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public int couponRateMantissa() {
        return Codec.getIntLE(buffer, offset + COUPON_RATE_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte couponRateExponent() {
        return buffer.getByte(offset + COUPON_RATE_EXPONENT_OFFSET);
    }

    /**
     * List of conditions describing a trade. H= Hit, T=Take
     *
     * @return the character
     */
    public char tradeCondition() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Price type condition. 9=Yield
     *
     * @return the value
     */
    public short priceType() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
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
        MdEntryType mdEntryType = mdEntryType();
        if (mdEntryType == null) {
            builder.append(", mdEntryType=").append(mdEntryTypeRaw());
        }
        else {
            builder.append(", mdEntryType=").append(mdEntryType.name());
        }
        builder.append(", mdEntryPxMantissa=").append(mdEntryPxMantissa());
        builder.append(", mdEntryPxExponent=").append(mdEntryPxExponent());
        builder.append(", mdEntrySize=").append(mdEntrySize());
        builder.append(", mdPriceLevel=").append(mdPriceLevel());
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", symbol=").append(symbol());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", securityAltId=").append(securityAltId());
        builder.append(", securityAltIdSource=").append(securityAltIdSource());
        builder.append(", couponRateMantissa=").append(couponRateMantissa());
        builder.append(", couponRateExponent=").append(couponRateExponent());
        builder.append(", tradeCondition=").append(tradeCondition());
        builder.append(", priceType=").append(priceType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
