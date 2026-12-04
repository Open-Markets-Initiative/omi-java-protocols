package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Category;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.Type;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;

/**
 * Represents the PriceLimitsMessage message from the Mdf protocol.
 *
 * <p>
 * Provides an update to the price limits or circuit breaker limits for an order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceLimitsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Limits Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #upperLimit()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_OFFSET = 8;

    /**
     * The decimal places of {@link #upperLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_LIMIT_DECIMALS = 4;

    /**
     * Where {@link #lowerLimit()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_OFFSET = 16;

    /**
     * The decimal places of {@link #lowerLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_LIMIT_DECIMALS = 4;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 24;

    /**
     * Where {@link #category()} starts, from the message's start.
     */
    public static final int CATEGORY_OFFSET = 25;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceLimitsMessage() {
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
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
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
     * The Upper Price Limit. Min Long Value means limit is removed/no limits
     *
     * @return the raw integer, the value times ten to the power of UPPER_LIMIT_DECIMALS
     */
    public long upperLimit() {
        return Codec.getLongBE(buffer, offset + UPPER_LIMIT_OFFSET);
    }

    /**
     * The Lower Price Limit. Min Long Value means limit is removed/no limits
     *
     * @return the raw integer, the value times ten to the power of LOWER_LIMIT_DECIMALS
     */
    public long lowerLimit() {
        return Codec.getLongBE(buffer, offset + LOWER_LIMIT_OFFSET);
    }

    /**
     * Limit type
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * Limit type
     *
     * @return the value as it was sent
     */
    public short typeRaw() {
        return (short) (buffer.getByte(offset + TYPE_OFFSET) & 0xFF);
    }

    /**
     * Limit category
     *
     * @return the value, or null when the protocol declares none for {@link #categoryRaw()}
     */
    public Category category() {
        return Category.get(categoryRaw());
    }

    /**
     * Limit category
     *
     * @return the value as it was sent
     */
    public short categoryRaw() {
        return (short) (buffer.getByte(offset + CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * The reference price used for the calculated static or dynamic Price limits
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongBE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", upperLimit=").append(upperLimit());
        builder.append(", lowerLimit=").append(lowerLimit());
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        Category category = category();
        if (category == null) {
            builder.append(", category=").append(categoryRaw());
        }
        else {
            builder.append(", category=").append(category.name());
        }
        builder.append(", referencePrice=").append(referencePrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
