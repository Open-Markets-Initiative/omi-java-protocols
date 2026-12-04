package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.CrossRequestType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.InputSource;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.Side;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Message;

/**
 * Represents the CrossRequest message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 16;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 24;

    /**
     * Where {@link #crossRequestType()} starts, from the message's start.
     */
    public static final int CROSS_REQUEST_TYPE_OFFSET = 25;

    /**
     * Where {@link #inputSource()} starts, from the message's start.
     */
    public static final int INPUT_SOURCE_OFFSET = 26;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossRequest() {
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
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Total executed matched quantity of this match event
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Cross Request Type
     *
     * @return the value, or null when the protocol declares none for {@link #crossRequestTypeRaw()}
     */
    public CrossRequestType crossRequestType() {
        return CrossRequestType.get(crossRequestTypeRaw());
    }

    /**
     * Cross Request Type
     *
     * @return the value as it was sent
     */
    public short crossRequestTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Input Source
     *
     * @return the value, or null when the protocol declares none for {@link #inputSourceRaw()}
     */
    public InputSource inputSource() {
        return InputSource.get(inputSourceRaw());
    }

    /**
     * Input Source
     *
     * @return the value as it was sent
     */
    public short inputSourceRaw() {
        return (short) (buffer.getByte(offset + INPUT_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Matching-engine transaction time in nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        CrossRequestType crossRequestType = crossRequestType();
        if (crossRequestType == null) {
            builder.append(", crossRequestType=").append(crossRequestTypeRaw());
        }
        else {
            builder.append(", crossRequestType=").append(crossRequestType.name());
        }
        InputSource inputSource = inputSource();
        if (inputSource == null) {
            builder.append(", inputSource=").append(inputSourceRaw());
        }
        else {
            builder.append(", inputSource=").append(inputSource.name());
        }
        builder.append(", transactTime=").append(transactTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
