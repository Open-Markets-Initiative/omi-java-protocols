package omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application;

import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.enums.OrdType;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.enums.RpiTakerAccess;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.enums.Side;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.enums.TdMode;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Codec;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Flyweight;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Message;

/**
 * Represents the PlaceOrderMessage message from the Trade protocol.
 *
 * <p>
 * PlaceOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PlaceOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Place Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #id()} starts, from the message's start.
     */
    public static final int ID_OFFSET = 0;

    /**
     * Where {@link #instIdCode()} starts, from the message's start.
     */
    public static final int INST_ID_CODE_OFFSET = 8;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 17;

    /**
     * Where {@link #tdMode()} starts, from the message's start.
     */
    public static final int TD_MODE_OFFSET = 18;

    /**
     * Where {@link #szExponent()} starts, from the message's start.
     */
    public static final int SZ_EXPONENT_OFFSET = 19;

    /**
     * Where {@link #szMantissa()} starts, from the message's start.
     */
    public static final int SZ_MANTISSA_OFFSET = 20;

    /**
     * Where {@link #pxExponent()} starts, from the message's start.
     */
    public static final int PX_EXPONENT_OFFSET = 28;

    /**
     * Where {@link #pxMantissa()} starts, from the message's start.
     */
    public static final int PX_MANTISSA_OFFSET = 29;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 37;

    /**
     * Where {@link #expTime()} starts, from the message's start.
     */
    public static final int EXP_TIME_OFFSET = 45;

    /**
     * Where {@link #tag()} starts, from the message's start.
     */
    public static final int TAG_OFFSET = 53;

    /**
     * Where {@link #rpiTakerAccess()} starts, from the message's start.
     */
    public static final int RPI_TAKER_ACCESS_OFFSET = 61;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PlaceOrderMessage() {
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
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public byte ordTypeRaw() {
        return buffer.getByte(offset + ORD_TYPE_OFFSET);
    }

    /**
     * tdMode
     *
     * @return the value, or null when the protocol declares none for {@link #tdModeRaw()}
     */
    public TdMode tdMode() {
        return TdMode.get(tdModeRaw());
    }

    /**
     * tdMode
     *
     * @return the value as it was sent
     */
    public byte tdModeRaw() {
        return buffer.getByte(offset + TD_MODE_OFFSET);
    }

    /**
     * szExponent
     *
     * @return the value
     */
    public byte szExponent() {
        return buffer.getByte(offset + SZ_EXPONENT_OFFSET);
    }

    /**
     * szMantissa
     *
     * @return the value
     */
    public long szMantissa() {
        return Codec.getLongLE(buffer, offset + SZ_MANTISSA_OFFSET);
    }

    /**
     * pxExponent
     *
     * @return the value
     */
    public byte pxExponent() {
        return buffer.getByte(offset + PX_EXPONENT_OFFSET);
    }

    /**
     * pxMantissa
     *
     * @return the value
     */
    public long pxMantissa() {
        return Codec.getLongLE(buffer, offset + PX_MANTISSA_OFFSET);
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
     * expTime
     *
     * @return the value
     */
    public long expTime() {
        return Codec.getLongLE(buffer, offset + EXP_TIME_OFFSET);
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
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        TdMode tdMode = tdMode();
        if (tdMode == null) {
            builder.append(", tdMode=").append(tdModeRaw());
        }
        else {
            builder.append(", tdMode=").append(tdMode.name());
        }
        builder.append(", szExponent=").append(szExponent());
        builder.append(", szMantissa=").append(szMantissa());
        builder.append(", pxExponent=").append(pxExponent());
        builder.append(", pxMantissa=").append(pxMantissa());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", expTime=").append(expTime());
        builder.append(", tag=").append(tag());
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
