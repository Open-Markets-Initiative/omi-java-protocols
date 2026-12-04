package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.CollarExpression;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.CollarMode;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the CollarTableEntry message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Collar table definition
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CollarTableEntry extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Collar Table Entry";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #collarTableId()} starts, from the message's start.
     */
    public static final int COLLAR_TABLE_ID_OFFSET = 0;

    /**
     * Where {@link #collarMode()} starts, from the message's start.
     */
    public static final int COLLAR_MODE_OFFSET = 4;

    /**
     * Where {@link #collarExpression()} starts, from the message's start.
     */
    public static final int COLLAR_EXPRESSION_OFFSET = 5;

    /**
     * Where {@link #collarLowerBound()} starts, from the message's start.
     */
    public static final int COLLAR_LOWER_BOUND_OFFSET = 6;

    /**
     * The decimal places of {@link #collarLowerBound()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_LOWER_BOUND_DECIMALS = 8;

    /**
     * Where {@link #collarValue()} starts, from the message's start.
     */
    public static final int COLLAR_VALUE_OFFSET = 14;

    /**
     * The decimal places of {@link #collarValue()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_VALUE_DECIMALS = 8;

    /**
     * Where {@link #collarLowerBid()} starts, from the message's start.
     */
    public static final int COLLAR_LOWER_BID_OFFSET = 22;

    /**
     * The decimal places of {@link #collarLowerBid()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_LOWER_BID_DECIMALS = 8;

    /**
     * Where {@link #collarUpperBid()} starts, from the message's start.
     */
    public static final int COLLAR_UPPER_BID_OFFSET = 30;

    /**
     * The decimal places of {@link #collarUpperBid()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_UPPER_BID_DECIMALS = 8;

    /**
     * Where {@link #collarUpperAsk()} starts, from the message's start.
     */
    public static final int COLLAR_UPPER_ASK_OFFSET = 38;

    /**
     * The decimal places of {@link #collarUpperAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_UPPER_ASK_DECIMALS = 8;

    /**
     * Where {@link #collarLowerAsk()} starts, from the message's start.
     */
    public static final int COLLAR_LOWER_ASK_OFFSET = 46;

    /**
     * The decimal places of {@link #collarLowerAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_LOWER_ASK_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CollarTableEntry() {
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
     * Collar table ID
     *
     * @return the value
     */
    public long collarTableId() {
        return Codec.getIntLE(buffer, offset + COLLAR_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Collar mode (trade price collar or order price collar)
     *
     * @return the value, or null when the protocol declares none for {@link #collarModeRaw()}
     */
    public CollarMode collarMode() {
        return CollarMode.get(collarModeRaw());
    }

    /**
     * Collar mode (trade price collar or order price collar)
     *
     * @return the value as it was sent
     */
    public short collarModeRaw() {
        return (short) (buffer.getByte(offset + COLLAR_MODE_OFFSET) & 0xFF);
    }

    /**
     * Collar expression (percentage or absolute value in reference price)
     *
     * @return the value, or null when the protocol declares none for {@link #collarExpressionRaw()}
     */
    public CollarExpression collarExpression() {
        return CollarExpression.get(collarExpressionRaw());
    }

    /**
     * Collar expression (percentage or absolute value in reference price)
     *
     * @return the value as it was sent
     */
    public short collarExpressionRaw() {
        return (short) (buffer.getByte(offset + COLLAR_EXPRESSION_OFFSET) & 0xFF);
    }

    /**
     * Collar lower bound
     *
     * @return the raw integer, the value times ten to the power of COLLAR_LOWER_BOUND_DECIMALS
     */
    public long collarLowerBound() {
        return Codec.getLongLE(buffer, offset + COLLAR_LOWER_BOUND_OFFSET);
    }

    /**
     * Collar value
     *
     * @return the raw integer, the value times ten to the power of COLLAR_VALUE_DECIMALS
     */
    public long collarValue() {
        return Codec.getLongLE(buffer, offset + COLLAR_VALUE_OFFSET);
    }

    /**
     * Lower bid collar
     *
     * @return the raw integer, the value times ten to the power of COLLAR_LOWER_BID_DECIMALS
     */
    public long collarLowerBid() {
        return Codec.getLongLE(buffer, offset + COLLAR_LOWER_BID_OFFSET);
    }

    /**
     * Upper bid collar
     *
     * @return the raw integer, the value times ten to the power of COLLAR_UPPER_BID_DECIMALS
     */
    public long collarUpperBid() {
        return Codec.getLongLE(buffer, offset + COLLAR_UPPER_BID_OFFSET);
    }

    /**
     * Upper ask collar
     *
     * @return the raw integer, the value times ten to the power of COLLAR_UPPER_ASK_DECIMALS
     */
    public long collarUpperAsk() {
        return Codec.getLongLE(buffer, offset + COLLAR_UPPER_ASK_OFFSET);
    }

    /**
     * Lower ask collar
     *
     * @return the raw integer, the value times ten to the power of COLLAR_LOWER_ASK_DECIMALS
     */
    public long collarLowerAsk() {
        return Codec.getLongLE(buffer, offset + COLLAR_LOWER_ASK_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("collarTableId=").append(collarTableId());
        CollarMode collarMode = collarMode();
        if (collarMode == null) {
            builder.append(", collarMode=").append(collarModeRaw());
        }
        else {
            builder.append(", collarMode=").append(collarMode.name());
        }
        CollarExpression collarExpression = collarExpression();
        if (collarExpression == null) {
            builder.append(", collarExpression=").append(collarExpressionRaw());
        }
        else {
            builder.append(", collarExpression=").append(collarExpression.name());
        }
        builder.append(", collarLowerBound=").append(collarLowerBound());
        builder.append(", collarValue=").append(collarValue());
        builder.append(", collarLowerBid=").append(collarLowerBid());
        builder.append(", collarUpperBid=").append(collarUpperBid());
        builder.append(", collarUpperAsk=").append(collarUpperAsk());
        builder.append(", collarLowerAsk=").append(collarLowerAsk());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
