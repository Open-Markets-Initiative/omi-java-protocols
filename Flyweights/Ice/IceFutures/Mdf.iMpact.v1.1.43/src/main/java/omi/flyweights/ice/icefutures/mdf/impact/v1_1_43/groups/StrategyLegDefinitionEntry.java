package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.groups;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.LegSide;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Strategy Leg Definition.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class StrategyLegDefinitionEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #legBodyLength()} starts, from the entry's start.
     */
    public static final int LEG_BODY_LENGTH_OFFSET = 0;

    /**
     * Where {@link #legMarketId()} starts, from the entry's start.
     */
    public static final int LEG_MARKET_ID_OFFSET = 1;

    /**
     * Where {@link #legUnderlyingMarketId()} starts, from the entry's start.
     */
    public static final int LEG_UNDERLYING_MARKET_ID_OFFSET = 5;

    /**
     * Where {@link #legRatioObsolete()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OBSOLETE_OFFSET = 9;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 11;

    /**
     * Where {@link #legStrategyCode()} starts, from the entry's start.
     */
    public static final int LEG_STRATEGY_CODE_OFFSET = 12;

    /**
     * Where {@link #legRatioQtyNumerator()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_NUMERATOR_OFFSET = 14;

    /**
     * Where {@link #legRatioQtyDenominator()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_DENOMINATOR_OFFSET = 18;

    /**
     * Where {@link #legRatioPriceNumerator()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_PRICE_NUMERATOR_OFFSET = 22;

    /**
     * Where {@link #legRatioPriceDenominator()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_PRICE_DENOMINATOR_OFFSET = 26;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public StrategyLegDefinitionEntry() {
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
     * Message length, including this field, for a leg
     *
     * @return the value
     */
    public byte legBodyLength() {
        return buffer.getByte(offset + LEG_BODY_LENGTH_OFFSET);
    }

    /**
     * Market Id of the futures leg
     *
     * @return the value
     */
    public int legMarketId() {
        return Codec.getIntBE(buffer, offset + LEG_MARKET_ID_OFFSET);
    }

    /**
     * Futures market id of the underlying futures market
     *
     * @return the value
     */
    public int legUnderlyingMarketId() {
        return Codec.getIntBE(buffer, offset + LEG_UNDERLYING_MARKET_ID_OFFSET);
    }

    /**
     * Number of futures contracts per increment quantity.
     *
     * @return the value
     */
    public short legRatioObsolete() {
        return Codec.getShortBE(buffer, offset + LEG_RATIO_OBSOLETE_OFFSET);
    }

    /**
     * Number of futures contracts per increment quantity.
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Number of futures contracts per increment quantity.
     *
     * @return the value as it was sent
     */
    public char legSideRaw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg Strategy Code
     *
     * @return the value
     */
    public short legStrategyCode() {
        return Codec.getShortBE(buffer, offset + LEG_STRATEGY_CODE_OFFSET);
    }

    /**
     * Leg Ratio Qty Numerator
     *
     * @return the value
     */
    public int legRatioQtyNumerator() {
        return Codec.getIntBE(buffer, offset + LEG_RATIO_QTY_NUMERATOR_OFFSET);
    }

    /**
     * Leg Ratio Qty Denominator
     *
     * @return the value
     */
    public int legRatioQtyDenominator() {
        return Codec.getIntBE(buffer, offset + LEG_RATIO_QTY_DENOMINATOR_OFFSET);
    }

    /**
     * Leg Ratio Price Numerator
     *
     * @return the value
     */
    public int legRatioPriceNumerator() {
        return Codec.getIntBE(buffer, offset + LEG_RATIO_PRICE_NUMERATOR_OFFSET);
    }

    /**
     * Leg Ratio Price Denominator
     *
     * @return the value
     */
    public int legRatioPriceDenominator() {
        return Codec.getIntBE(buffer, offset + LEG_RATIO_PRICE_DENOMINATOR_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legBodyLength=").append(legBodyLength());
        builder.append(", legMarketId=").append(legMarketId());
        builder.append(", legUnderlyingMarketId=").append(legUnderlyingMarketId());
        builder.append(", legRatioObsolete=").append(legRatioObsolete());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", legStrategyCode=").append(legStrategyCode());
        builder.append(", legRatioQtyNumerator=").append(legRatioQtyNumerator());
        builder.append(", legRatioQtyDenominator=").append(legRatioQtyDenominator());
        builder.append(", legRatioPriceNumerator=").append(legRatioPriceNumerator());
        builder.append(", legRatioPriceDenominator=").append(legRatioPriceDenominator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
