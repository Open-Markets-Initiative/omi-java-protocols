package omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.messages.application;

import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Codec;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Flyweight;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Message;

/**
 * Represents the QuantityTickSizeMessage message from the TotalView protocol.
 *
 * <p>
 * Orderbook quantity tick table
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
     * Where {@link #tickSizeTableId()} starts, from the message's start.
     */
    public static final int TICK_SIZE_TABLE_ID_OFFSET = 4;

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
     * Nanoseconds since last Time Stamp seconds message
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the Tick Size Table id
     *
     * @return the value
     */
    public long tickSizeTableId() {
        return Codec.getIntBE(buffer, offset + TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity tick size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityTickSize() {
        return Codec.getLongBE(buffer, offset + QUANTITY_TICK_SIZE_OFFSET);
    }

    /**
     * Start of quantity for this tick size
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
        builder.append(", tickSizeTableId=").append(tickSizeTableId());
        builder.append(", quantityTickSize=").append(Long.toUnsignedString(quantityTickSize()));
        builder.append(", quantityStart=").append(Long.toUnsignedString(quantityStart()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
