package omi.flyweights.lseg.lse24.level2mbprecovery.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.level2mbprecovery.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.level2mbprecovery.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2mbprecovery.gtp.v1_0.types.Message;

/**
 * Represents the AddOrderShortMbpMessage message from the Level2MbpRecovery protocol.
 *
 * <p>
 * Used to indicate individual price points of an MBP snapshot.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderShortMbpMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Short Mbp Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 0;

    /**
     * The decimal places of {@link #size()}: its raw integer is the value times ten to this power.
     */
    public static final int SIZE_DECIMALS = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #splits()} starts, from the message's start.
     */
    public static final int SPLITS_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderShortMbpMessage() {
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
     * Displayed size of the order.
     *
     * @return the raw integer, the value times ten to the power of SIZE_DECIMALS
     */
    public long size() {
        return Codec.getLongLE(buffer, offset + SIZE_OFFSET);
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getSignMagnitudeLE(buffer, offset + PRICE_OFFSET, 8);
    }

    /**
     * Number of orders at this price point.
     *
     * @return the value
     */
    public int splits() {
        return Codec.getShortLE(buffer, offset + SPLITS_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("size=").append(Long.toUnsignedString(size()));
        builder.append(", price=").append(price());
        builder.append(", splits=").append(splits());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
