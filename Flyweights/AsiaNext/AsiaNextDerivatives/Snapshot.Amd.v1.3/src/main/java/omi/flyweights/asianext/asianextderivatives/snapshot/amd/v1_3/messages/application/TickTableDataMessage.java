package omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.messages.application;

import omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.types.Codec;
import omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.types.Message;
import omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.types.TextView;

/**
 * Represents the TickTableDataMessage message from the Snapshot protocol.
 *
 * <p>
 * A series of Tick Table Data messages are published to specify the dynamic tick tables and static ticks that apply to the securities traded on AsiaNext.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TickTableDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tick Table Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #tickTableId()} starts, from the message's start.
     */
    public static final int TICK_TABLE_ID_OFFSET = 0;

    /**
     * Where {@link #nameField()} starts, from the message's start.
     */
    public static final int NAME_OFFSET = 1;

    /**
     * Where {@link #threshold()} starts, from the message's start.
     */
    public static final int THRESHOLD_OFFSET = 11;

    /**
     * The decimal places of {@link #threshold()}: its raw integer is the value times ten to this power.
     */
    public static final int THRESHOLD_DECIMALS = 5;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 19;

    /**
     * The decimal places of {@link #tickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_SIZE_DECIMALS = 5;

    private final TextView nameFieldView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TickTableDataMessage() {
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
     * Numeric identifier for this tick table or static tick
     *
     * @return the value
     */
    public short tickTableId() {
        return (short) (buffer.getByte(offset + TICK_TABLE_ID_OFFSET) & 0xFF);
    }

    /**
     * Short name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameField() {
        return nameFieldView.wrap(buffer, offset + NAME_OFFSET);
    }

    /**
     * The price threshold at which this tick data applies
     *
     * @return the raw integer, the value times ten to the power of THRESHOLD_DECIMALS
     */
    public long threshold() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_OFFSET);
    }

    /**
     * The tick size (price increment)
     *
     * @return the raw integer, the value times ten to the power of TICK_SIZE_DECIMALS
     */
    public long tickSize() {
        return Codec.getLongLE(buffer, offset + TICK_SIZE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tickTableId=").append(tickTableId());
        builder.append(", nameField=").append(nameField());
        builder.append(", threshold=").append(Long.toUnsignedString(threshold()));
        builder.append(", tickSize=").append(Long.toUnsignedString(tickSize()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
