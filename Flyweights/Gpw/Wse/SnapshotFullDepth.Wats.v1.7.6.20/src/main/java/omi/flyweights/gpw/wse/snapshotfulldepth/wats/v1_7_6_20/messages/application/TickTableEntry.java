package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the TickTableEntry message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Tick size definition
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TickTableEntry extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tick Table Entry";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 0;

    /**
     * The decimal places of {@link #tickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_SIZE_DECIMALS = 8;

    /**
     * Where {@link #lowerBound()} starts, from the message's start.
     */
    public static final int LOWER_BOUND_OFFSET = 8;

    /**
     * The decimal places of {@link #lowerBound()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_BOUND_DECIMALS = 8;

    /**
     * Where {@link #tickTableId()} starts, from the message's start.
     */
    public static final int TICK_TABLE_ID_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TickTableEntry() {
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
     * Size of the tick
     *
     * @return the raw integer, the value times ten to the power of TICK_SIZE_DECIMALS
     */
    public long tickSize() {
        return Codec.getLongLE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * Tick size lower bound
     *
     * @return the raw integer, the value times ten to the power of LOWER_BOUND_DECIMALS
     */
    public long lowerBound() {
        return Codec.getLongLE(buffer, offset + LOWER_BOUND_OFFSET);
    }

    /**
     * Tick table ID
     *
     * @return the value
     */
    public long tickTableId() {
        return Codec.getIntLE(buffer, offset + TICK_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tickSize=").append(tickSize());
        builder.append(", lowerBound=").append(lowerBound());
        builder.append(", tickTableId=").append(tickTableId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
