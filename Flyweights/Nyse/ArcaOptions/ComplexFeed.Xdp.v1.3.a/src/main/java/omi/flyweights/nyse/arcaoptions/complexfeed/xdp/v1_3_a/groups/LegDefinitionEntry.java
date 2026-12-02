package omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.groups;

import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.enums.LegSecurityType;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.enums.Side;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Flyweight;

/**
 * One entry of Leg Definition.
 *
 * <p>
 * Leg definition
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegDefinitionEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the entry's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #legRatioQty()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 6;

    /**
     * Where {@link #legSecurityType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_TYPE_OFFSET = 7;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegDefinitionEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Series index if Security type is Option. Underlying index if Security type is Equity
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg ratio
     *
     * @return the value
     */
    public int legRatioQty() {
        return Codec.getShortLE(buffer, offset + LEG_RATIO_QTY_OFFSET) & 0xFFFF;
    }

    /**
     * Side of the RFQ
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the RFQ
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg Security Type
     *
     * @return the value, or null when the protocol declares none for {@link #legSecurityTypeRaw()}
     */
    public LegSecurityType legSecurityType() {
        return LegSecurityType.get(legSecurityTypeRaw());
    }

    /**
     * Leg Security Type
     *
     * @return the value as it was sent
     */
    public char legSecurityTypeRaw() {
        return (char) (buffer.getByte(offset + LEG_SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", legRatioQty=").append(legRatioQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        LegSecurityType legSecurityType = legSecurityType();
        if (legSecurityType == null) {
            builder.append(", legSecurityType=").append(legSecurityTypeRaw());
        }
        else {
            builder.append(", legSecurityType=").append(legSecurityType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
