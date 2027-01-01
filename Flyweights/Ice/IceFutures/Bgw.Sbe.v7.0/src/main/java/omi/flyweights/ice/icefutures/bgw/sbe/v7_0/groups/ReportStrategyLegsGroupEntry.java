package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.LegSecurityType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.LegSide;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Report Strategy Legs Group.
 *
 * <p>
 * noLegs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ReportStrategyLegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #legSymbol()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #legSecurityType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_TYPE_OFFSET = 4;

    /**
     * Where {@link #legSecuritySubType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_SUB_TYPE_OFFSET = 5;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 7;

    /**
     * Where {@link #legPrice()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #legPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_DECIMALS = 9;

    /**
     * Where {@link #legOptionDelta()} starts, from the entry's start.
     */
    public static final int LEG_OPTION_DELTA_OFFSET = 16;

    /**
     * Where {@link #legRatioQtyDenominator()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_DENOMINATOR_OFFSET = 20;

    /**
     * Where {@link #legRatioQtyNumerator()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_NUMERATOR_OFFSET = 22;

    /**
     * Where {@link #legRatioPriceDenominator()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_PRICE_DENOMINATOR_OFFSET = 24;

    /**
     * Where {@link #legRatioPriceNumerator()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_PRICE_NUMERATOR_OFFSET = 26;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ReportStrategyLegsGroupEntry() {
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
     * legSymbol
     *
     * @return the value
     */
    public int legSymbol() {
        return Codec.getIntLE(buffer, offset + LEG_SYMBOL_OFFSET);
    }

    /**
     * legSecurityType
     *
     * @return the value, or null when the protocol declares none for {@link #legSecurityTypeRaw()}
     */
    public LegSecurityType legSecurityType() {
        return LegSecurityType.get(legSecurityTypeRaw());
    }

    /**
     * legSecurityType
     *
     * @return the value as it was sent
     */
    public short legSecurityTypeRaw() {
        return (short) (buffer.getByte(offset + LEG_SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * legSecuritySubType
     *
     * @return the value
     */
    public short legSecuritySubType() {
        return Codec.getShortLE(buffer, offset + LEG_SECURITY_SUB_TYPE_OFFSET);
    }

    /**
     * legSide
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * legSide
     *
     * @return the value as it was sent
     */
    public short legSideRaw() {
        return (short) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Required if legSecurityType is FUT
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_DECIMALS
     */
    public long legPrice() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OFFSET);
    }

    /**
     * Required if legSecurityType is FUT or CS
     *
     * @return the value
     */
    public int legOptionDelta() {
        return Codec.getIntLE(buffer, offset + LEG_OPTION_DELTA_OFFSET);
    }

    /**
     * legRatioQtyDenominator
     *
     * @return the value
     */
    public short legRatioQtyDenominator() {
        return Codec.getShortLE(buffer, offset + LEG_RATIO_QTY_DENOMINATOR_OFFSET);
    }

    /**
     * legRatioQtyNumerator
     *
     * @return the value
     */
    public short legRatioQtyNumerator() {
        return Codec.getShortLE(buffer, offset + LEG_RATIO_QTY_NUMERATOR_OFFSET);
    }

    /**
     * legRatioPriceDenominator
     *
     * @return the value
     */
    public short legRatioPriceDenominator() {
        return Codec.getShortLE(buffer, offset + LEG_RATIO_PRICE_DENOMINATOR_OFFSET);
    }

    /**
     * legRatioPriceNumerator
     *
     * @return the value
     */
    public short legRatioPriceNumerator() {
        return Codec.getShortLE(buffer, offset + LEG_RATIO_PRICE_NUMERATOR_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSymbol=").append(legSymbol());
        LegSecurityType legSecurityType = legSecurityType();
        if (legSecurityType == null) {
            builder.append(", legSecurityType=").append(legSecurityTypeRaw());
        }
        else {
            builder.append(", legSecurityType=").append(legSecurityType.name());
        }
        builder.append(", legSecuritySubType=").append(legSecuritySubType());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", legPrice=").append(legPrice());
        builder.append(", legOptionDelta=").append(legOptionDelta());
        builder.append(", legRatioQtyDenominator=").append(legRatioQtyDenominator());
        builder.append(", legRatioQtyNumerator=").append(legRatioQtyNumerator());
        builder.append(", legRatioPriceDenominator=").append(legRatioPriceDenominator());
        builder.append(", legRatioPriceNumerator=").append(legRatioPriceNumerator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
