package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.messages.application;

import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.enums.InstrumentType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.enums.OrderSide;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.types.Codec;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.types.Message;

/**
 * Represents the ModifyOrderMessage message from the DepthOfMarketRetransmission protocol.
 *
 * <p>
 * Modify Order Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #sizeFlags()} starts, from the message's start.
     */
    public static final int SIZE_FLAGS_OFFSET = 28;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 32;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderMessage() {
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
     * Matching Engine time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Unique numeric ID assigned by MIAX Futures Onyx for a Simple instrument and is permanent for the life of a Simple instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching engine assigned Order ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Open order size after this modify
     *
     * @return the value
     */
    public long sizeFlags() {
        return Codec.getIntLE(buffer, offset + SIZE_FLAGS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of order
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * Side of order
     *
     * @return the value as it was sent
     */
    public char orderSideRaw() {
        return (char) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Instrument Type
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Instrument Type
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", sizeFlags=").append(sizeFlags());
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
