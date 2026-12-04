package omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.enums.Side;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the OrderCancel message from the ReplayFullDepth protocol.
 *
 * <p>
 * Order deleted
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancel extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #publicOrderId()} starts, from the message's start.
     */
    public static final int PUBLIC_ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancel() {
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
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order identifier (ID)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long publicOrderId() {
        return Codec.getLongLE(buffer, offset + PUBLIC_ORDER_ID_OFFSET);
    }

    /**
     * Side (buy or sell)
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side (buy or sell)
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", publicOrderId=").append(Long.toUnsignedString(publicOrderId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
