package omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.enums.PriorityFlag;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.enums.Side;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the OrderModify message from the ReplayFullDepth protocol.
 *
 * <p>
 * Order modified
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModify extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #publicOrderId()} starts, from the message's start.
     */
    public static final int PUBLIC_ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 20;

    /**
     * Where {@link #priorityFlag()} starts, from the message's start.
     */
    public static final int PRIORITY_FLAG_OFFSET = 28;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModify() {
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
     * Order identifier (ID)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long publicOrderId() {
        return Codec.getLongLE(buffer, offset + PUBLIC_ORDER_ID_OFFSET);
    }

    /**
     * Auction price (final auction price)
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Auction quantity (final auction volume)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Priority loss flag
     *
     * @return the value, or null when the protocol declares none for {@link #priorityFlagRaw()}
     */
    public PriorityFlag priorityFlag() {
        return PriorityFlag.get(priorityFlagRaw());
    }

    /**
     * Priority loss flag
     *
     * @return the value as it was sent
     */
    public short priorityFlagRaw() {
        return (short) (buffer.getByte(offset + PRIORITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Side (buy or sell)
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side (buy or sell)
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", publicOrderId=").append(Long.toUnsignedString(publicOrderId()));
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        PriorityFlag priorityFlag = priorityFlag();
        if (priorityFlag == null) {
            builder.append(", priorityFlag=").append(priorityFlagRaw());
        }
        else {
            builder.append(", priorityFlag=").append(priorityFlag.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
