package omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application;

import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.enums.RpiTakerAccess;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Codec;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Flyweight;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Message;

/**
 * Represents the AmendOrderMessage message from the Trade protocol.
 *
 * <p>
 * AmendOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AmendOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Amend Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #id()} starts, from the message's start.
     */
    public static final int ID_OFFSET = 0;

    /**
     * Where {@link #instIdCode()} starts, from the message's start.
     */
    public static final int INST_ID_CODE_OFFSET = 8;

    /**
     * Where {@link #ordId()} starts, from the message's start.
     */
    public static final int ORD_ID_OFFSET = 16;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 24;

    /**
     * Where {@link #newSzExponent()} starts, from the message's start.
     */
    public static final int NEW_SZ_EXPONENT_OFFSET = 32;

    /**
     * Where {@link #newSzMantissa()} starts, from the message's start.
     */
    public static final int NEW_SZ_MANTISSA_OFFSET = 33;

    /**
     * Where {@link #newPxExponent()} starts, from the message's start.
     */
    public static final int NEW_PX_EXPONENT_OFFSET = 41;

    /**
     * Where {@link #newPxMantissa()} starts, from the message's start.
     */
    public static final int NEW_PX_MANTISSA_OFFSET = 42;

    /**
     * Where {@link #reqId()} starts, from the message's start.
     */
    public static final int REQ_ID_OFFSET = 50;

    /**
     * Where {@link #expTime()} starts, from the message's start.
     */
    public static final int EXP_TIME_OFFSET = 58;

    /**
     * Where {@link #rpiTakerAccess()} starts, from the message's start.
     */
    public static final int RPI_TAKER_ACCESS_OFFSET = 66;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AmendOrderMessage() {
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
     * instIdCode
     *
     * @return the value
     */
    public long instIdCode() {
        return Codec.getLongLE(buffer, offset + INST_ID_CODE_OFFSET);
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
     * newSzExponent
     *
     * @return the value
     */
    public byte newSzExponent() {
        return buffer.getByte(offset + NEW_SZ_EXPONENT_OFFSET);
    }

    /**
     * newSzMantissa
     *
     * @return the value
     */
    public long newSzMantissa() {
        return Codec.getLongLE(buffer, offset + NEW_SZ_MANTISSA_OFFSET);
    }

    /**
     * newPxExponent
     *
     * @return the value
     */
    public byte newPxExponent() {
        return buffer.getByte(offset + NEW_PX_EXPONENT_OFFSET);
    }

    /**
     * newPxMantissa
     *
     * @return the value
     */
    public long newPxMantissa() {
        return Codec.getLongLE(buffer, offset + NEW_PX_MANTISSA_OFFSET);
    }

    /**
     * reqId
     *
     * @return the value
     */
    public long reqId() {
        return Codec.getLongLE(buffer, offset + REQ_ID_OFFSET);
    }

    /**
     * expTime
     *
     * @return the value
     */
    public long expTime() {
        return Codec.getLongLE(buffer, offset + EXP_TIME_OFFSET);
    }

    /**
     * rpiTakerAccess
     *
     * @return the value, or null when the protocol declares none for {@link #rpiTakerAccessRaw()}
     */
    public RpiTakerAccess rpiTakerAccess() {
        return RpiTakerAccess.get(rpiTakerAccessRaw());
    }

    /**
     * rpiTakerAccess
     *
     * @return the value as it was sent
     */
    public byte rpiTakerAccessRaw() {
        return buffer.getByte(offset + RPI_TAKER_ACCESS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("id=").append(id());
        builder.append(", instIdCode=").append(instIdCode());
        builder.append(", ordId=").append(ordId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", newSzExponent=").append(newSzExponent());
        builder.append(", newSzMantissa=").append(newSzMantissa());
        builder.append(", newPxExponent=").append(newPxExponent());
        builder.append(", newPxMantissa=").append(newPxMantissa());
        builder.append(", reqId=").append(reqId());
        builder.append(", expTime=").append(expTime());
        RpiTakerAccess rpiTakerAccess = rpiTakerAccess();
        if (rpiTakerAccess == null) {
            builder.append(", rpiTakerAccess=").append(rpiTakerAccessRaw());
        }
        else {
            builder.append(", rpiTakerAccess=").append(rpiTakerAccess.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
