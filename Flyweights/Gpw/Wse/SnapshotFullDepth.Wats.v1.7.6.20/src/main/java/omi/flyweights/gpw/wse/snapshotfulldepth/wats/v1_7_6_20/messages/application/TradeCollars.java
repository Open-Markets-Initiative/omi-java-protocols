package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.CollarType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the TradeCollars message from the SnapshotFullDepth protocol.
 *
 * <p>
 * New trade price collars
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCollars extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Collars";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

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
     * Where {@link #lower()} starts, from the message's start.
     */
    public static final int LOWER_OFFSET = 13;

    /**
     * The decimal places of {@link #lower()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_DECIMALS = 8;

    /**
     * Where {@link #upper()} starts, from the message's start.
     */
    public static final int UPPER_OFFSET = 21;

    /**
     * The decimal places of {@link #upper()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCollars() {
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
     * Value of the lower Price collar
     *
     * @return the raw integer, the value times ten to the power of LOWER_DECIMALS
     */
    public long lower() {
        return Codec.getLongLE(buffer, offset + LOWER_OFFSET);
    }

    /**
     * Value of the upper Price collar
     *
     * @return the raw integer, the value times ten to the power of UPPER_DECIMALS
     */
    public long upper() {
        return Codec.getLongLE(buffer, offset + UPPER_OFFSET);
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
        builder.append(", lower=").append(lower());
        builder.append(", upper=").append(upper());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
