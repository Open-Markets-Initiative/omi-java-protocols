package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.enums.LegSide;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Message;

/**
 * Represents the CombinationDefinition message from the StandardRefresh protocol.
 *
 * <p>
 * Describes the composition of a combination instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CombinationDefinition extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Combination Definition";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #comboOrderbookId()} starts, from the message's start.
     */
    public static final int COMBO_ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #legOrderbookId()} starts, from the message's start.
     */
    public static final int LEG_ORDERBOOK_ID_OFFSET = 4;

    /**
     * Where {@link #legSide()} starts, from the message's start.
     */
    public static final int LEG_SIDE_OFFSET = 11;

    /**
     * Where {@link #legRatio()} starts, from the message's start.
     */
    public static final int LEG_RATIO_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CombinationDefinition() {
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
     * Uniquely identifies a combination instrument
     *
     * @return the value
     */
    public long comboOrderbookId() {
        return Codec.getIntLE(buffer, offset + COMBO_ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Uniquely identifies a leg instrument
     *
     * @return the value
     */
    public long legOrderbookId() {
        return Codec.getIntLE(buffer, offset + LEG_ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the leg side within the combination
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Identifies the leg side within the combination
     *
     * @return the value as it was sent
     */
    public short legSideRaw() {
        return (short) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Relative numbers of bid and ask contracts between legs
     *
     * @return the value
     */
    public int legRatio() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("comboOrderbookId=").append(comboOrderbookId());
        builder.append(", legOrderbookId=").append(legOrderbookId());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", legRatio=").append(legRatio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
