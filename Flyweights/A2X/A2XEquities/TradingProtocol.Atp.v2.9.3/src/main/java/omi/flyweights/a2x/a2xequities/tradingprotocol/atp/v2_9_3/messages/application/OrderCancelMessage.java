package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_3.messages.application;

import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_3.types.Codec;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_3.types.Flyweight;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_3.types.Message;

/**
 * Represents the OrderCancelMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Order Cancel message is sent when a user wishes to cancel an open order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 0;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelMessage() {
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
     * Order reference number
     *
     * @return the value
     */
    public long orderRef() {
        return Codec.getIntLE(buffer, offset + ORDER_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long userTag() {
        return Codec.getLongLE(buffer, offset + USER_TAG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderRef=").append(orderRef());
        builder.append(", userTag=").append(Long.toUnsignedString(userTag()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
