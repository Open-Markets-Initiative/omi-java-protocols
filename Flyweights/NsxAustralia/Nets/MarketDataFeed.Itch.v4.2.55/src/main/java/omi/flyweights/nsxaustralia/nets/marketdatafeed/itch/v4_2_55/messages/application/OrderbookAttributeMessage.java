package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.AttributeType;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.Reason;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;

/**
 * Represents the OrderbookAttributeMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message provides dynamic reference values for an orderbook.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookAttributeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Attribute Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #attributeValue()} starts, from the message's start.
     */
    public static final int ATTRIBUTE_VALUE_OFFSET = 8;

    /**
     * Where {@link #attributeType()} starts, from the message's start.
     */
    public static final int ATTRIBUTE_TYPE_OFFSET = 16;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 17;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookAttributeMessage() {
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
     * Nanoseconds since last ITCH Timestamp "T" message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the Orderbook for which this event applies. Set to 0 if not at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The value that has been set, according to the AttributeType. Decode using the Price Decimals for the orderbook, unless otherwise specified.
     *
     * @return the value
     */
    public long attributeValue() {
        return Codec.getLongBE(buffer, offset + ATTRIBUTE_VALUE_OFFSET);
    }

    /**
     * Identifies the attribute type being referenced.
     *
     * @return the value, or null when the protocol declares none for {@link #attributeTypeRaw()}
     */
    public AttributeType attributeType() {
        return AttributeType.get(attributeTypeRaw());
    }

    /**
     * Identifies the attribute type being referenced.
     *
     * @return the value as it was sent
     */
    public char attributeTypeRaw() {
        return (char) (buffer.getByte(offset + ATTRIBUTE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trading state reason. Blank if not applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * Trading state reason. Blank if not applicable.
     *
     * @return the value as it was sent
     */
    public char reasonRaw() {
        return (char) (buffer.getByte(offset + REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", attributeValue=").append(attributeValue());
        AttributeType attributeType = attributeType();
        if (attributeType == null) {
            builder.append(", attributeType=").append(attributeTypeRaw());
        }
        else {
            builder.append(", attributeType=").append(attributeType.name());
        }
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
