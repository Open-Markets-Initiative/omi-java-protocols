package omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.messages.application;

import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.ShortSaleRestriction;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Codec;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Flyweight;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Message;

/**
 * Represents the ShortSellStatusMessage message from the GeniumInet protocol.
 *
 * <p>
 * A Short Sell Status Message indicates the short sell rules of an order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ShortSellStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Short Sell Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #shortSaleRestriction()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ShortSellStatusMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specify Short Sell status and what Short Sell validation rule that should be used.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionRaw()}
     */
    public ShortSaleRestriction shortSaleRestriction() {
        return ShortSaleRestriction.get(shortSaleRestrictionRaw());
    }

    /**
     * Specify Short Sell status and what Short Sell validation rule that should be used.
     *
     * @return the value as it was sent
     */
    public short shortSaleRestrictionRaw() {
        return (short) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        ShortSaleRestriction shortSaleRestriction = shortSaleRestriction();
        if (shortSaleRestriction == null) {
            builder.append(", shortSaleRestriction=").append(shortSaleRestrictionRaw());
        }
        else {
            builder.append(", shortSaleRestriction=").append(shortSaleRestriction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
