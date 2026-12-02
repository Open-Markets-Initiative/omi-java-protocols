package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums.Side;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Message;

/**
 * Represents the ExecutionNoticeMessage message from the GeniumInet protocol.
 *
 * <p>
 * Provides an execution notice. The Order ID of the order which is already in the order book is set.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionNoticeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Notice Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 17;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 25;

    /**
     * Where {@link #comboGroupId()} starts, from the message's start.
     */
    public static final int COMBO_GROUP_ID_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionNoticeMessage() {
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
     * A timestamp is set in nanoseconds
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * An order number is set, unique for each order book and sell/buy side
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * A series ID is set
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell or Buy is set
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Sell or Buy is set
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * An executed quantity is set
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * An ExecutionEventNumber is set
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchId() {
        return Codec.getLongBE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * In the case of a combination series execution a combo group ID is set, otherwise 0 is set
     *
     * @return the value
     */
    public long comboGroupId() {
        return Codec.getIntBE(buffer, offset + COMBO_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", executedQuantity=").append(Long.toUnsignedString(executedQuantity()));
        builder.append(", matchId=").append(Long.toUnsignedString(matchId()));
        builder.append(", comboGroupId=").append(comboGroupId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
