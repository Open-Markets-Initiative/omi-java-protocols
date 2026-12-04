package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application;

import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Codec;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Flyweight;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Message;

/**
 * Represents the QuantityTickSizeMessage message from the Snapshot protocol.
 *
 * <p>
 * Shows the Quantity Tick (Category) of a Security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuantityTickSizeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quantity Tick Size Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #quantityTickTableId()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_TABLE_ID_OFFSET = 4;

    /**
     * Where {@link #quantityTickSize()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_SIZE_OFFSET = 8;

    /**
     * Where {@link #quantityStart()} starts, from the message's start.
     */
    public static final int QUANTITY_START_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuantityTickSizeMessage() {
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
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the Tick Size Table Id
     *
     * @return the value
     */
    public long quantityTickTableId() {
        return Codec.getIntBE(buffer, offset + QUANTITY_TICK_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity Tick Size
     *
     * @return the value
     */
    public long quantityTickSize() {
        return Codec.getIntBE(buffer, offset + QUANTITY_TICK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Start of Quantity for this Tick Size
     *
     * @return the value
     */
    public long quantityStart() {
        return Codec.getIntBE(buffer, offset + QUANTITY_START_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", quantityTickTableId=").append(quantityTickTableId());
        builder.append(", quantityTickSize=").append(quantityTickSize());
        builder.append(", quantityStart=").append(quantityStart());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
