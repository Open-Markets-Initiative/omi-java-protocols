package omi.flyweights.eurex.t7.eobi.fbe.v6_0.messages.application;

import omi.flyweights.eurex.t7.eobi.fbe.v6_0.enums.Side;
import omi.flyweights.eurex.t7.eobi.fbe.v6_0.types.Codec;
import omi.flyweights.eurex.t7.eobi.fbe.v6_0.types.Flyweight;
import omi.flyweights.eurex.t7.eobi.fbe.v6_0.types.Message;

/**
 * Represents the QuoteRequest message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 8;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequest() {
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
     * Total executed matched quantity of this match event
     *
     * @return the value
     */
    public int lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET);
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
        builder.append(", lastQty=").append(lastQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", transactTime=").append(transactTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
