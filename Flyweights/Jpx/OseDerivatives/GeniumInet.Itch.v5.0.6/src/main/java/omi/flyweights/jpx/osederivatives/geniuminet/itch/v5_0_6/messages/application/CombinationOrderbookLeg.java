package omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.enums.LegSide;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Message;

/**
 * Represents the CombinationOrderbookLeg message from the GeniumInet protocol.
 *
 * <p>
 * Mapping between a combination orderbook and its leg orderbooks.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CombinationOrderbookLeg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Combination Orderbook Leg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #combinationOrderbookId()} starts, from the message's start.
     */
    public static final int COMBINATION_ORDERBOOK_ID_OFFSET = 4;

    /**
     * Where {@link #legOrderbookId()} starts, from the message's start.
     */
    public static final int LEG_ORDERBOOK_ID_OFFSET = 8;

    /**
     * Where {@link #legSide()} starts, from the message's start.
     */
    public static final int LEG_SIDE_OFFSET = 12;

    /**
     * Where {@link #legRatio()} starts, from the message's start.
     */
    public static final int LEG_RATIO_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CombinationOrderbookLeg() {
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
     * Nanoseconds portion
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of combo orderbook
     *
     * @return the value
     */
    public long combinationOrderbookId() {
        return Codec.getIntBE(buffer, offset + COMBINATION_ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Orderbook ID of Leg instrument
     *
     * @return the value
     */
    public long legOrderbookId() {
        return Codec.getIntBE(buffer, offset + LEG_ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg Side
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Leg Side
     *
     * @return the value as it was sent
     */
    public char legSideRaw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg Ratio
     *
     * @return the value
     */
    public long legRatio() {
        return Codec.getIntBE(buffer, offset + LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", combinationOrderbookId=").append(combinationOrderbookId());
        builder.append(", legOrderbookId=").append(legOrderbookId());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", legRatio=").append(legRatio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
