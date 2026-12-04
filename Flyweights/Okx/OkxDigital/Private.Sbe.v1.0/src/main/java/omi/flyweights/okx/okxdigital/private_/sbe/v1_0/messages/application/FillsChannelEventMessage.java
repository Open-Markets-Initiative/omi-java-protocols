package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.messages.application;

import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.ExecType;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.Side;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.types.Codec;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.types.Flyweight;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.types.Message;

/**
 * Represents the FillsChannelEventMessage message from the Private protocol.
 *
 * <p>
 * FillsChannelEventMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FillsChannelEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fills Channel Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #instIdCode()} starts, from the message's start.
     */
    public static final int INST_ID_CODE_OFFSET = 0;

    /**
     * Where {@link #ts()} starts, from the message's start.
     */
    public static final int TS_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #ordId()} starts, from the message's start.
     */
    public static final int ORD_ID_OFFSET = 24;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 32;

    /**
     * Where {@link #fillPxMantissa()} starts, from the message's start.
     */
    public static final int FILL_PX_MANTISSA_OFFSET = 40;

    /**
     * Where {@link #fillSzMantissa()} starts, from the message's start.
     */
    public static final int FILL_SZ_MANTISSA_OFFSET = 48;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 56;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 58;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 59;

    /**
     * Where {@link #fillPxExponent()} starts, from the message's start.
     */
    public static final int FILL_PX_EXPONENT_OFFSET = 60;

    /**
     * Where {@link #fillSzExponent()} starts, from the message's start.
     */
    public static final int FILL_SZ_EXPONENT_OFFSET = 61;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FillsChannelEventMessage() {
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
     * instIdCode
     *
     * @return the value
     */
    public long instIdCode() {
        return Codec.getLongLE(buffer, offset + INST_ID_CODE_OFFSET);
    }

    /**
     * ts
     *
     * @return the value
     */
    public long ts() {
        return Codec.getLongLE(buffer, offset + TS_OFFSET);
    }

    /**
     * tradeId
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * ordId
     *
     * @return the value
     */
    public long ordId() {
        return Codec.getLongLE(buffer, offset + ORD_ID_OFFSET);
    }

    /**
     * clOrdId
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * fillPxMantissa
     *
     * @return the value
     */
    public long fillPxMantissa() {
        return Codec.getLongLE(buffer, offset + FILL_PX_MANTISSA_OFFSET);
    }

    /**
     * fillSzMantissa
     *
     * @return the value
     */
    public long fillSzMantissa() {
        return Codec.getLongLE(buffer, offset + FILL_SZ_MANTISSA_OFFSET);
    }

    /**
     * count
     *
     * @return the value
     */
    public short count() {
        return Codec.getShortLE(buffer, offset + COUNT_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * execType
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * execType
     *
     * @return the value as it was sent
     */
    public byte execTypeRaw() {
        return buffer.getByte(offset + EXEC_TYPE_OFFSET);
    }

    /**
     * fillPxExponent
     *
     * @return the value
     */
    public byte fillPxExponent() {
        return buffer.getByte(offset + FILL_PX_EXPONENT_OFFSET);
    }

    /**
     * fillSzExponent
     *
     * @return the value
     */
    public byte fillSzExponent() {
        return buffer.getByte(offset + FILL_SZ_EXPONENT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instIdCode=").append(instIdCode());
        builder.append(", ts=").append(ts());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", ordId=").append(ordId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", fillPxMantissa=").append(fillPxMantissa());
        builder.append(", fillSzMantissa=").append(fillSzMantissa());
        builder.append(", count=").append(count());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", fillPxExponent=").append(fillPxExponent());
        builder.append(", fillSzExponent=").append(fillSzExponent());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
