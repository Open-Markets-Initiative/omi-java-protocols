package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.PriceSource;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.PriceType;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Message;

/**
 * Represents the PriceMessage message from the MarketData protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 4;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 5;

    /**
     * Where {@link #pricePrice()} starts, from the message's start.
     */
    public static final int PRICE_PRICE_OFFSET = 9;

    /**
     * Where {@link #priceSource()} starts, from the message's start.
     */
    public static final int PRICE_SOURCE_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceMessage() {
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
     * Type of price published. Valid values: “S” = Settlement Price “I” = Indicative “M” = Margin Price
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Type of price published. Valid values: “S” = Settlement Price “I” = Indicative “M” = Margin Price
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * If set to MIN_INT (decimal -2147483648), it means that no price is available.
     *
     * @return the value
     */
    public int pricePrice() {
        return Codec.getIntBE(buffer, offset + PRICE_PRICE_OFFSET);
    }

    /**
     * “E” = Exchange “T” = Theoretical
     *
     * @return the value, or null when the protocol declares none for {@link #priceSourceRaw()}
     */
    public PriceSource priceSource() {
        return PriceSource.get(priceSourceRaw());
    }

    /**
     * “E” = Exchange “T” = Theoretical
     *
     * @return the value as it was sent
     */
    public char priceSourceRaw() {
        return (char) (buffer.getByte(offset + PRICE_SOURCE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", pricePrice=").append(pricePrice());
        PriceSource priceSource = priceSource();
        if (priceSource == null) {
            builder.append(", priceSource=").append(priceSourceRaw());
        }
        else {
            builder.append(", priceSource=").append(priceSource.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
