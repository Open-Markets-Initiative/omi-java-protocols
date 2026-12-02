package omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.LegSide;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Message;

/**
 * Represents the CombinationOrderBookLeg message from the GeniumInet protocol.
 *
 * <p>
 * Provides a mapping between a combination order book and one of the combination leg order books. One message is generated per leg that the combination consists of.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CombinationOrderBookLeg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Combination Order Book Leg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #combinationOrderBookId()} starts, from the message's start.
     */
    public static final int COMBINATION_ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #legOrderBookId()} starts, from the message's start.
     */
    public static final int LEG_ORDER_BOOK_ID_OFFSET = 8;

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
    public CombinationOrderBookLeg() {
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
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of the combination order book
     *
     * @return the value
     */
    public long combinationOrderBookId() {
        return Codec.getIntBE(buffer, offset + COMBINATION_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order book ID of the leg instrument
     *
     * @return the value
     */
    public long legOrderBookId() {
        return Codec.getIntBE(buffer, offset + LEG_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg side of the combination
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Leg side of the combination
     *
     * @return the value as it was sent
     */
    public char legSideRaw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg ratio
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
        builder.append(", combinationOrderBookId=").append(combinationOrderBookId());
        builder.append(", legOrderBookId=").append(legOrderBookId());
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
