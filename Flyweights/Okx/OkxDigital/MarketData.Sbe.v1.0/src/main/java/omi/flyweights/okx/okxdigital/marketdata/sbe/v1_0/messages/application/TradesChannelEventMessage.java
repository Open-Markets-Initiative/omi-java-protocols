package omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.messages.application;

import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.enums.Side;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.enums.Source;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.types.Codec;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.types.Flyweight;
import omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0.types.Message;

/**
 * Represents the TradesChannelEventMessage message from the MarketData protocol.
 *
 * <p>
 * TradesChannelEventMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradesChannelEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trades Channel Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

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
     * Where {@link #pxMantissa()} starts, from the message's start.
     */
    public static final int PX_MANTISSA_OFFSET = 32;

    /**
     * Where {@link #szMantissa()} starts, from the message's start.
     */
    public static final int SZ_MANTISSA_OFFSET = 40;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 48;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 56;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 58;

    /**
     * Where {@link #pxExponent()} starts, from the message's start.
     */
    public static final int PX_EXPONENT_OFFSET = 59;

    /**
     * Where {@link #szExponent()} starts, from the message's start.
     */
    public static final int SZ_EXPONENT_OFFSET = 60;

    /**
     * Where {@link #source()} starts, from the message's start.
     */
    public static final int SOURCE_OFFSET = 61;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradesChannelEventMessage() {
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
     * pxMantissa
     *
     * @return the value
     */
    public long pxMantissa() {
        return Codec.getLongLE(buffer, offset + PX_MANTISSA_OFFSET);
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
     * tradeId
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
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

    /**
     * source
     *
     * @return the value, or null when the protocol declares none for {@link #sourceRaw()}
     */
    public Source source() {
        return Source.get(sourceRaw());
    }

    /**
     * source
     *
     * @return the value as it was sent
     */
    public byte sourceRaw() {
        return buffer.getByte(offset + SOURCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instIdCode=").append(instIdCode());
        builder.append(", tsUs=").append(tsUs());
        builder.append(", outTime=").append(outTime());
        builder.append(", seqId=").append(seqId());
        builder.append(", pxMantissa=").append(pxMantissa());
        builder.append(", szMantissa=").append(szMantissa());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", count=").append(count());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", pxExponent=").append(pxExponent());
        builder.append(", szExponent=").append(szExponent());
        Source source = source();
        if (source == null) {
            builder.append(", source=").append(sourceRaw());
        }
        else {
            builder.append(", source=").append(source.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
