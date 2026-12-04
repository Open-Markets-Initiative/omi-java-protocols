package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.messages.application;

import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Codec;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Message;

/**
 * Represents the QuantityTickSizeMessage message from the TotalView protocol.
 *
 * <p>
 * Quantity tick table for one or more Orderbooks.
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
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #quantityTickSizeTableId()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_SIZE_TABLE_ID_OFFSET = 4;

    /**
     * Where {@link #quantityTickSize()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_SIZE_OFFSET = 8;

    /**
     * Where {@link #quantityStart()} starts, from the message's start.
     */
    public static final int QUANTITY_START_OFFSET = 16;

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
     * Nanoseconds since last Time Stamp seconds message (see section 5.1).
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the Tick Size Table id. Referenced by Orderbook Directory [R] messages.
     *
     * @return the value
     */
    public long quantityTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + QUANTITY_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Size of the Quantity Tick.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityTickSize() {
        return Codec.getLongBE(buffer, offset + QUANTITY_TICK_SIZE_OFFSET);
    }

    /**
     * Start of Quantity for this Tick Size (i.e. Tick Size applies at and above this Quantity).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityStart() {
        return Codec.getLongBE(buffer, offset + QUANTITY_START_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", quantityTickSizeTableId=").append(quantityTickSizeTableId());
        builder.append(", quantityTickSize=").append(Long.toUnsignedString(quantityTickSize()));
        builder.append(", quantityStart=").append(Long.toUnsignedString(quantityStart()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
