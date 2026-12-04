package omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.enums.Side;
import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.groups.PriceLevelEntry;
import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.groups.PriceLevelList;
import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.types.DecodeException;
import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.types.Message;

/**
 * Represents the DepthMessage message from the Product16 protocol.
 *
 * <p>
 * Market depth: up to 20 best buy or sale price levels (10 on the derivatives groups 7, 8 and 19), as many as Purchase or sale levels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DepthMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Depth Message";

    /**
     * The least length of the message in bytes, with no Price Level entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 6;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #purchaseOrSaleLevels()} starts, from the message's start.
     */
    public static final int PURCHASE_OR_SALE_LEVELS_OFFSET = 5;

    /**
     * Where {@link #priceLevel()} starts, from the message's start.
     */
    public static final int PRICE_LEVEL_OFFSET = 6;

    private final PriceLevelList priceLevelList = new PriceLevelList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DepthMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Price Level entries as {@link #purchaseOrSaleLevels()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is negative
     */
    @Override
    public int byteLength() {
        long length = PRICE_LEVEL_OFFSET + (long) priceLevelCount() * PriceLevelEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private byte priceLevelCount() {
        byte count = purchaseOrSaleLevels();
        if (count < 0) {
            throw new DecodeException("Depth Message counts " + count + " Price Level entries");
        }
        return count;
    }

    /**
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * O - Buy, 1 - Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * O - Buy, 1 - Sell
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * Number of buy or sale levels to be sent
     *
     * @return the value
     */
    public byte purchaseOrSaleLevels() {
        return buffer.getByte(offset + PURCHASE_OR_SALE_LEVELS_OFFSET);
    }

    /**
     * One price level of the Depth message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #purchaseOrSaleLevels()} counts
     */
    public PriceLevelList priceLevel() {
        return priceLevelList.wrap(buffer, offset + PRICE_LEVEL_OFFSET, (int) priceLevelCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", purchaseOrSaleLevels=").append(purchaseOrSaleLevels());
        builder.append(", priceLevel=[");
        PriceLevelList entries = priceLevel();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
