package omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application;

import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Codec;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Message;

/**
 * Represents the IndexValueMessage message from the Basic protocol.
 *
 * <p>
 * The value of an Index has been updated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Value Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexValueMessage() {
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
     * Used to identify if the event applies to a single orderbook within the Group. Set to 0 if the event does not apply at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Index Value (see section 2.2).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long value() {
        return Codec.getLongBE(buffer, offset + VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", value=").append(Long.toUnsignedString(value()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
