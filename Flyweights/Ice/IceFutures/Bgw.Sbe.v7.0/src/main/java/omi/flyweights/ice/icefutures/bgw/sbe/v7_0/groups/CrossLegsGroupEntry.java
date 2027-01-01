package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.LegSecurityType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Cross Legs Group.
 *
 * <p>
 * noLegs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CrossLegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 113;

    /**
     * Where {@link #legSymbolOptional()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #legSecurityIdSource()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_SOURCE_OFFSET = 4;

    /**
     * Where {@link #legOptAttribute()} starts, from the entry's start.
     */
    public static final int LEG_OPT_ATTRIBUTE_OFFSET = 5;

    /**
     * Where {@link #legQty()} starts, from the entry's start.
     */
    public static final int LEG_QTY_OFFSET = 9;

    /**
     * The decimal places of {@link #legQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_QTY_DECIMALS = 9;

    /**
     * Where {@link #legPrice()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #legPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_DECIMALS = 9;

    /**
     * Where {@link #legSecurityType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_TYPE_OFFSET = 25;

    /**
     * Where {@link #legMemoField()} starts, from the entry's start.
     */
    public static final int LEG_MEMO_FIELD_OFFSET = 26;

    /**
     * Where {@link #legSecurityId()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_OFFSET = 38;

    private final TextView legMemoFieldView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView legSecurityIdView = new TextView(75, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CrossLegsGroupEntry() {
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
    public int legSymbolOptional() {
        return Codec.getIntLE(buffer, offset + LEG_SYMBOL_OPTIONAL_OFFSET);
    }

    /**
     * legSecurityIDSource
     *
     * @return the value
     */
    public byte legSecurityIdSource() {
        return buffer.getByte(offset + LEG_SECURITY_ID_SOURCE_OFFSET);
    }

    /**
     * legOptAttribute
     *
     * @return the value
     */
    public int legOptAttribute() {
        return Codec.getIntLE(buffer, offset + LEG_OPT_ATTRIBUTE_OFFSET);
    }

    /**
     * legQty
     *
     * @return the raw integer, the value times ten to the power of LEG_QTY_DECIMALS
     */
    public long legQty() {
        return Codec.getLongLE(buffer, offset + LEG_QTY_OFFSET);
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
     * legMemoField
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legMemoField() {
        return legMemoFieldView.wrap(buffer, offset + LEG_MEMO_FIELD_OFFSET);
    }

    /**
     * legSecurityID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSecurityId() {
        return legSecurityIdView.wrap(buffer, offset + LEG_SECURITY_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSymbolOptional=").append(legSymbolOptional());
        builder.append(", legSecurityIdSource=").append(legSecurityIdSource());
        builder.append(", legOptAttribute=").append(legOptAttribute());
        builder.append(", legQty=").append(legQty());
        builder.append(", legPrice=").append(legPrice());
        LegSecurityType legSecurityType = legSecurityType();
        if (legSecurityType == null) {
            builder.append(", legSecurityType=").append(legSecurityTypeRaw());
        }
        else {
            builder.append(", legSecurityType=").append(legSecurityType.name());
        }
        builder.append(", legMemoField=").append(legMemoField());
        builder.append(", legSecurityId=").append(legSecurityId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
