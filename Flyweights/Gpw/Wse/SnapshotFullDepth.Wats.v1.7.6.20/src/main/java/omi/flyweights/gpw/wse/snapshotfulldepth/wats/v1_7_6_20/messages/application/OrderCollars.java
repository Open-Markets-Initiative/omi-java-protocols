package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.CollarType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the OrderCollars message from the SnapshotFullDepth protocol.
 *
 * <p>
 * New order price collars
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCollars extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Collars";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #collarType()} starts, from the message's start.
     */
    public static final int COLLAR_TYPE_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 5;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #lowerBid()} starts, from the message's start.
     */
    public static final int LOWER_BID_OFFSET = 13;

    /**
     * The decimal places of {@link #lowerBid()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_BID_DECIMALS = 8;

    /**
     * Where {@link #upperBid()} starts, from the message's start.
     */
    public static final int UPPER_BID_OFFSET = 21;

    /**
     * The decimal places of {@link #upperBid()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_BID_DECIMALS = 8;

    /**
     * Where {@link #lowerAsk()} starts, from the message's start.
     */
    public static final int LOWER_ASK_OFFSET = 29;

    /**
     * The decimal places of {@link #lowerAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_ASK_DECIMALS = 8;

    /**
     * Where {@link #upperAsk()} starts, from the message's start.
     */
    public static final int UPPER_ASK_OFFSET = 37;

    /**
     * The decimal places of {@link #upperAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_ASK_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCollars() {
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
     * Collars type
     *
     * @return the value, or null when the protocol declares none for {@link #collarTypeRaw()}
     */
    public CollarType collarType() {
        return CollarType.get(collarTypeRaw());
    }

    /**
     * Collars type
     *
     * @return the value as it was sent
     */
    public short collarTypeRaw() {
        return (short) (buffer.getByte(offset + COLLAR_TYPE_OFFSET) & 0xFF);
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
     * Value of the lower bid Price collar
     *
     * @return the raw integer, the value times ten to the power of LOWER_BID_DECIMALS
     */
    public long lowerBid() {
        return Codec.getLongLE(buffer, offset + LOWER_BID_OFFSET);
    }

    /**
     * Value of the upper bid Price collar
     *
     * @return the raw integer, the value times ten to the power of UPPER_BID_DECIMALS
     */
    public long upperBid() {
        return Codec.getLongLE(buffer, offset + UPPER_BID_OFFSET);
    }

    /**
     * Value of the lower ask Price collar
     *
     * @return the raw integer, the value times ten to the power of LOWER_ASK_DECIMALS
     */
    public long lowerAsk() {
        return Codec.getLongLE(buffer, offset + LOWER_ASK_OFFSET);
    }

    /**
     * Value of the upper ask Price collar
     *
     * @return the raw integer, the value times ten to the power of UPPER_ASK_DECIMALS
     */
    public long upperAsk() {
        return Codec.getLongLE(buffer, offset + UPPER_ASK_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        CollarType collarType = collarType();
        if (collarType == null) {
            builder.append(", collarType=").append(collarTypeRaw());
        }
        else {
            builder.append(", collarType=").append(collarType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", lowerBid=").append(lowerBid());
        builder.append(", upperBid=").append(upperBid());
        builder.append(", lowerAsk=").append(lowerAsk());
        builder.append(", upperAsk=").append(upperAsk());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
