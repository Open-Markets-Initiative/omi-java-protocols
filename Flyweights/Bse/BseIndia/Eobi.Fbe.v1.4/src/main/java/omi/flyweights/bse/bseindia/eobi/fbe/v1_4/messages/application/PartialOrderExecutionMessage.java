package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application;

import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.Side;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Codec;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Flyweight;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Message;

/**
 * Represents the PartialOrderExecutionMessage message from the Eobi protocol.
 *
 * <p>
 * Published whenever a visible order is partially executed at its displayed price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PartialOrderExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Partial Order Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #trdRegTsTimePriority()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_PRIORITY_OFFSET = 16;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 32;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 40;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 48;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PartialOrderExecutionMessage() {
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
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Priority timestamp.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimePriority() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_PRIORITY_OFFSET);
    }

    /**
     * Unique instrument identifier.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Unique identifier for each price level of a match event.
     *
     * @return the value
     */
    public long trdMatchId() {
        return Codec.getIntLE(buffer, offset + TRD_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The potential matchable quantity for the auction.
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Indicating the potential Auction price for a crossed order book.
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Side side = side();
        if (side == null) {
            builder.append("side=").append(sideRaw());
        }
        else {
            builder.append("side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", trdRegTsTimePriority=").append(trdRegTsTimePriority());
        builder.append(", securityId=").append(securityId());
        builder.append(", trdMatchId=").append(trdMatchId());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", lastPx=").append(lastPx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
