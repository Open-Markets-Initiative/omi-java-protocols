package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.Side;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;

/**
 * Represents the DeletePriceLevelMessage message from the Mdf protocol.
 *
 * <p>
 * Upon receipt of this message, client should remove the price level at the specified position in its book for the given market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeletePriceLevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Price Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #priceLevelPosition()} starts, from the message's start.
     */
    public static final int PRICE_LEVEL_POSITION_OFFSET = 5;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeletePriceLevelMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * 1 = Bid, 2 = Offer
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 = Bid, 2 = Offer
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Position of the price level
     *
     * @return the value
     */
    public byte priceLevelPosition() {
        return buffer.getByte(offset + PRICE_LEVEL_POSITION_OFFSET);
    }

    /**
     * Timestamp of last update used to derive the price level message
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priceLevelPosition=").append(priceLevelPosition());
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
