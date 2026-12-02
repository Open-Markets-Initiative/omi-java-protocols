package omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.enums.OrderBookEventType;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the OrderBookEvent message from the StreamFullDepth protocol.
 *
 * <p>
 * Order book event for given instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookEvent extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Event";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #orderBookEventType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_EVENT_TYPE_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookEvent() {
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
     * Type/Kind of book event
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookEventTypeRaw()}
     */
    public OrderBookEventType orderBookEventType() {
        return OrderBookEventType.get(orderBookEventTypeRaw());
    }

    /**
     * Type/Kind of book event
     *
     * @return the value as it was sent
     */
    public short orderBookEventTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_EVENT_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        OrderBookEventType orderBookEventType = orderBookEventType();
        if (orderBookEventType == null) {
            builder.append(", orderBookEventType=").append(orderBookEventTypeRaw());
        }
        else {
            builder.append(", orderBookEventType=").append(orderBookEventType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
