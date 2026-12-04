package omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application;

import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Codec;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Flyweight;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Message;

/**
 * Represents the PlaceOrderResponseMessage message from the Trade protocol.
 *
 * <p>
 * PlaceOrderResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PlaceOrderResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Place Order Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #id()} starts, from the message's start.
     */
    public static final int ID_OFFSET = 0;

    /**
     * Where {@link #code()} starts, from the message's start.
     */
    public static final int CODE_OFFSET = 8;

    /**
     * Where {@link #subCode()} starts, from the message's start.
     */
    public static final int SUB_CODE_OFFSET = 12;

    /**
     * Where {@link #ordId()} starts, from the message's start.
     */
    public static final int ORD_ID_OFFSET = 16;

    /**
     * Where {@link #instIdCode()} starts, from the message's start.
     */
    public static final int INST_ID_CODE_OFFSET = 24;

    /**
     * Where {@link #tsOptional()} starts, from the message's start.
     */
    public static final int TS_OPTIONAL_OFFSET = 32;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 40;

    /**
     * Where {@link #tag()} starts, from the message's start.
     */
    public static final int TAG_OFFSET = 48;

    /**
     * Where {@link #inTime()} starts, from the message's start.
     */
    public static final int IN_TIME_OFFSET = 56;

    /**
     * Where {@link #outTime()} starts, from the message's start.
     */
    public static final int OUT_TIME_OFFSET = 64;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PlaceOrderResponseMessage() {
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
     * id
     *
     * @return the value
     */
    public long id() {
        return Codec.getLongLE(buffer, offset + ID_OFFSET);
    }

    /**
     * code
     *
     * @return the value
     */
    public int code() {
        return Codec.getIntLE(buffer, offset + CODE_OFFSET);
    }

    /**
     * subCode
     *
     * @return the value
     */
    public int subCode() {
        return Codec.getIntLE(buffer, offset + SUB_CODE_OFFSET);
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
    public long tsOptional() {
        return Codec.getLongLE(buffer, offset + TS_OPTIONAL_OFFSET);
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
     * tag
     *
     * @return the value
     */
    public long tag() {
        return Codec.getLongLE(buffer, offset + TAG_OFFSET);
    }

    /**
     * inTime
     *
     * @return the value
     */
    public long inTime() {
        return Codec.getLongLE(buffer, offset + IN_TIME_OFFSET);
    }

    /**
     * outTime
     *
     * @return the value
     */
    public long outTime() {
        return Codec.getLongLE(buffer, offset + OUT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("id=").append(id());
        builder.append(", code=").append(code());
        builder.append(", subCode=").append(subCode());
        builder.append(", ordId=").append(ordId());
        builder.append(", instIdCode=").append(instIdCode());
        builder.append(", tsOptional=").append(tsOptional());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", tag=").append(tag());
        builder.append(", inTime=").append(inTime());
        builder.append(", outTime=").append(outTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
