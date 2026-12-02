package omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application;

import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.enums.LegSide;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.Codec;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.Flyweight;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.Message;

/**
 * Represents the CombinationOrderBookLeg message from the MarketData protocol.
 *
 * <p>
 * Combination Order book Directory Message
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
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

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
     * Where {@link #legPriceFuture()} starts, from the message's start.
     */
    public static final int LEG_PRICE_FUTURE_OFFSET = 17;

    /**
     * Where {@link #legDelta()} starts, from the message's start.
     */
    public static final int LEG_DELTA_OFFSET = 21;

    /**
     * Where {@link #legQuantityFuture()} starts, from the message's start.
     */
    public static final int LEG_QUANTITY_FUTURE_OFFSET = 25;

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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long combinationOrderBookId() {
        return Codec.getIntBE(buffer, offset + COMBINATION_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order book ID of Leg instrument
     *
     * @return the value
     */
    public long legOrderBookId() {
        return Codec.getIntBE(buffer, offset + LEG_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Values: B = As Defined C = Opposite
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Values: B = As Defined C = Opposite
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

    /**
     * The price of the Future leg as specified in the TMC for Covered Options
     *
     * @return the value
     */
    public long legPriceFuture() {
        return Codec.getIntBE(buffer, offset + LEG_PRICE_FUTURE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The leg delta as specified in the TMC for Covered Options
     *
     * @return the value
     */
    public long legDelta() {
        return Codec.getIntBE(buffer, offset + LEG_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The quantity multiple of the Future leg in the TMC for Covered Options, as calculated by the system
     *
     * @return the value
     */
    public long legQuantityFuture() {
        return Codec.getIntBE(buffer, offset + LEG_QUANTITY_FUTURE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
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
        builder.append(", legPriceFuture=").append(legPriceFuture());
        builder.append(", legDelta=").append(legDelta());
        builder.append(", legQuantityFuture=").append(legQuantityFuture());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
