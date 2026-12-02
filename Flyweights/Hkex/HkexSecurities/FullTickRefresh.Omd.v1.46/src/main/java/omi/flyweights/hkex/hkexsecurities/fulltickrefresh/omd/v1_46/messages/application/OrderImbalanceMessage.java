package omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_46.messages.application;

import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_46.enums.OrderImbalanceDirection;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_46.types.Codec;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_46.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_46.types.Message;

/**
 * Represents the OrderImbalanceMessage message from the FullTickRefresh protocol.
 *
 * <p>
 * The Order Imbalance message provides order imbalance information at the Indicative Equilibrium Price (IEP) during the Pre-Opening Session (POS) and Closing Auction Session (CAS).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #orderImbalanceDirection()} starts, from the message's start.
     */
    public static final int ORDER_IMBALANCE_DIRECTION_OFFSET = 4;

    /**
     * Where {@link #orderImbalanceQuantity()} starts, from the message's start.
     */
    public static final int ORDER_IMBALANCE_QUANTITY_OFFSET = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderImbalanceMessage() {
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
     * Uniquely identifies a security available for trading. 5 digit security codes with possible values 1 to 99999.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the imbalance direction when the matchable buy quantity and sell quantity at IEP are not equal.
     *
     * @return the value, or null when the protocol declares none for {@link #orderImbalanceDirectionRaw()}
     */
    public OrderImbalanceDirection orderImbalanceDirection() {
        return OrderImbalanceDirection.get(orderImbalanceDirectionRaw());
    }

    /**
     * Indicates the imbalance direction when the matchable buy quantity and sell quantity at IEP are not equal.
     *
     * @return the value as it was sent
     */
    public char orderImbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + ORDER_IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * The absolute difference between the matchable buy quantity and sell quantity at IEP. Value should be ignored if Order Imbalance Direction is space.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderImbalanceQuantity() {
        return Codec.getLongLE(buffer, offset + ORDER_IMBALANCE_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        OrderImbalanceDirection orderImbalanceDirection = orderImbalanceDirection();
        if (orderImbalanceDirection == null) {
            builder.append(", orderImbalanceDirection=").append(orderImbalanceDirectionRaw());
        }
        else {
            builder.append(", orderImbalanceDirection=").append(orderImbalanceDirection.name());
        }
        builder.append(", orderImbalanceQuantity=").append(Long.toUnsignedString(orderImbalanceQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
