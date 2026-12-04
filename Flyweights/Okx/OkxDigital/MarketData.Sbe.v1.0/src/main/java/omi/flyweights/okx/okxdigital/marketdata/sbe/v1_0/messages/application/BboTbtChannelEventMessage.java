package omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.messages.application;

import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.types.Codec;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.types.Flyweight;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.types.Message;

/**
 * Represents the BboTbtChannelEventMessage message from the MarketData protocol.
 *
 * <p>
 * BboTbtChannelEventMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BboTbtChannelEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bbo Tbt Channel Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #instIdCode()} starts, from the message's start.
     */
    public static final int INST_ID_CODE_OFFSET = 0;

    /**
     * Where {@link #tsUs()} starts, from the message's start.
     */
    public static final int TS_US_OFFSET = 8;

    /**
     * Where {@link #outTime()} starts, from the message's start.
     */
    public static final int OUT_TIME_OFFSET = 16;

    /**
     * Where {@link #seqId()} starts, from the message's start.
     */
    public static final int SEQ_ID_OFFSET = 24;

    /**
     * Where {@link #askPxMantissa()} starts, from the message's start.
     */
    public static final int ASK_PX_MANTISSA_OFFSET = 32;

    /**
     * Where {@link #askSzMantissa()} starts, from the message's start.
     */
    public static final int ASK_SZ_MANTISSA_OFFSET = 40;

    /**
     * Where {@link #bidPxMantissa()} starts, from the message's start.
     */
    public static final int BID_PX_MANTISSA_OFFSET = 48;

    /**
     * Where {@link #bidSzMantissa()} starts, from the message's start.
     */
    public static final int BID_SZ_MANTISSA_OFFSET = 56;

    /**
     * Where {@link #askOrdCount()} starts, from the message's start.
     */
    public static final int ASK_ORD_COUNT_OFFSET = 64;

    /**
     * Where {@link #bidOrdCount()} starts, from the message's start.
     */
    public static final int BID_ORD_COUNT_OFFSET = 68;

    /**
     * Where {@link #pxExponent()} starts, from the message's start.
     */
    public static final int PX_EXPONENT_OFFSET = 72;

    /**
     * Where {@link #szExponent()} starts, from the message's start.
     */
    public static final int SZ_EXPONENT_OFFSET = 73;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BboTbtChannelEventMessage() {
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
     * tsUs
     *
     * @return the value
     */
    public long tsUs() {
        return Codec.getLongLE(buffer, offset + TS_US_OFFSET);
    }

    /**
     * outTime
     *
     * @return the value
     */
    public long outTime() {
        return Codec.getLongLE(buffer, offset + OUT_TIME_OFFSET);
    }

    /**
     * seqId
     *
     * @return the value
     */
    public long seqId() {
        return Codec.getLongLE(buffer, offset + SEQ_ID_OFFSET);
    }

    /**
     * askPxMantissa
     *
     * @return the value
     */
    public long askPxMantissa() {
        return Codec.getLongLE(buffer, offset + ASK_PX_MANTISSA_OFFSET);
    }

    /**
     * askSzMantissa
     *
     * @return the value
     */
    public long askSzMantissa() {
        return Codec.getLongLE(buffer, offset + ASK_SZ_MANTISSA_OFFSET);
    }

    /**
     * bidPxMantissa
     *
     * @return the value
     */
    public long bidPxMantissa() {
        return Codec.getLongLE(buffer, offset + BID_PX_MANTISSA_OFFSET);
    }

    /**
     * bidSzMantissa
     *
     * @return the value
     */
    public long bidSzMantissa() {
        return Codec.getLongLE(buffer, offset + BID_SZ_MANTISSA_OFFSET);
    }

    /**
     * askOrdCount
     *
     * @return the value
     */
    public int askOrdCount() {
        return Codec.getIntLE(buffer, offset + ASK_ORD_COUNT_OFFSET);
    }

    /**
     * bidOrdCount
     *
     * @return the value
     */
    public int bidOrdCount() {
        return Codec.getIntLE(buffer, offset + BID_ORD_COUNT_OFFSET);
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
     * szExponent
     *
     * @return the value
     */
    public byte szExponent() {
        return buffer.getByte(offset + SZ_EXPONENT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instIdCode=").append(instIdCode());
        builder.append(", tsUs=").append(tsUs());
        builder.append(", outTime=").append(outTime());
        builder.append(", seqId=").append(seqId());
        builder.append(", askPxMantissa=").append(askPxMantissa());
        builder.append(", askSzMantissa=").append(askSzMantissa());
        builder.append(", bidPxMantissa=").append(bidPxMantissa());
        builder.append(", bidSzMantissa=").append(bidSzMantissa());
        builder.append(", askOrdCount=").append(askOrdCount());
        builder.append(", bidOrdCount=").append(bidOrdCount());
        builder.append(", pxExponent=").append(pxExponent());
        builder.append(", szExponent=").append(szExponent());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
