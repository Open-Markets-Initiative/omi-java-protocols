package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums.UpdateType;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.TextView;

/**
 * Represents the IndexMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent to disseminate the value of an index.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #indexValue()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_OFFSET = 16;

    /**
     * The decimal places of {@link #indexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_VALUE_DECIMALS = 4;

    /**
     * Where {@link #updateType()} starts, from the message's start.
     */
    public static final int UPDATE_TYPE_OFFSET = 20;

    /**
     * Where {@link #perctgDiffFromClosing()} starts, from the message's start.
     */
    public static final int PERCTG_DIFF_FROM_CLOSING_OFFSET = 21;

    /**
     * The decimal places of {@link #perctgDiffFromClosing()}: its raw integer is the value times ten to this power.
     */
    public static final int PERCTG_DIFF_FROM_CLOSING_DECIMALS = 4;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexMessage() {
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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Index value.
     *
     * @return the raw integer, the value times ten to the power of INDEX_VALUE_DECIMALS
     */
    public int indexValue() {
        return Codec.getIntLE(buffer, offset + INDEX_VALUE_OFFSET);
    }

    /**
     * Type of index value.
     *
     * @return the value, or null when the protocol declares none for {@link #updateTypeRaw()}
     */
    public UpdateType updateType() {
        return UpdateType.get(updateTypeRaw());
    }

    /**
     * Type of index value.
     *
     * @return the value as it was sent
     */
    public short updateTypeRaw() {
        return (short) (buffer.getByte(offset + UPDATE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Percentage difference of the current Index value compared to the Previous Closing index value. This will be set to 0 when the Index Type is Previous Close (2); the document means Update Type.
     *
     * @return the raw integer, the value times ten to the power of PERCTG_DIFF_FROM_CLOSING_DECIMALS
     */
    public int perctgDiffFromClosing() {
        return Codec.getIntLE(buffer, offset + PERCTG_DIFF_FROM_CLOSING_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", symbol=").append(symbol());
        builder.append(", indexValue=").append(indexValue());
        UpdateType updateType = updateType();
        if (updateType == null) {
            builder.append(", updateType=").append(updateTypeRaw());
        }
        else {
            builder.append(", updateType=").append(updateType.name());
        }
        builder.append(", perctgDiffFromClosing=").append(perctgDiffFromClosing());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
