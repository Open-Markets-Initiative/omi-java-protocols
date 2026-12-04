package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the AuctionUpdate message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Updates IMP/IMV and BBO during an auction
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionUpdate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Update";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #indicativeMatchingPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_MATCHING_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #indicativeMatchingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_MATCHING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #indicativeMatchingVolume()} starts, from the message's start.
     */
    public static final int INDICATIVE_MATCHING_VOLUME_OFFSET = 12;

    /**
     * Where {@link #totalSellQuantityAtImp()} starts, from the message's start.
     */
    public static final int TOTAL_SELL_QUANTITY_AT_IMP_OFFSET = 20;

    /**
     * Where {@link #totalBuyQuantityAtImp()} starts, from the message's start.
     */
    public static final int TOTAL_BUY_QUANTITY_AT_IMP_OFFSET = 28;

    /**
     * Where {@link #bestSellLevel()} starts, from the message's start.
     */
    public static final int BEST_SELL_LEVEL_OFFSET = 36;

    /**
     * The decimal places of {@link #bestSellLevel()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_SELL_LEVEL_DECIMALS = 8;

    /**
     * Where {@link #bestSellLevelQuantity()} starts, from the message's start.
     */
    public static final int BEST_SELL_LEVEL_QUANTITY_OFFSET = 44;

    /**
     * Where {@link #bestBuyLevel()} starts, from the message's start.
     */
    public static final int BEST_BUY_LEVEL_OFFSET = 52;

    /**
     * The decimal places of {@link #bestBuyLevel()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BUY_LEVEL_DECIMALS = 8;

    /**
     * Where {@link #bestBuyLevelQuantity()} starts, from the message's start.
     */
    public static final int BEST_BUY_LEVEL_QUANTITY_OFFSET = 60;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionUpdate() {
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
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicative Matching Price (IMP)
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_MATCHING_PRICE_DECIMALS
     */
    public long indicativeMatchingPrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_MATCHING_PRICE_OFFSET);
    }

    /**
     * Indicative Matching Volume (IMV)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long indicativeMatchingVolume() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_MATCHING_VOLUME_OFFSET);
    }

    /**
     * Total sell quantity at IMP
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalSellQuantityAtImp() {
        return Codec.getLongLE(buffer, offset + TOTAL_SELL_QUANTITY_AT_IMP_OFFSET);
    }

    /**
     * Total buy quantity at IMP
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalBuyQuantityAtImp() {
        return Codec.getLongLE(buffer, offset + TOTAL_BUY_QUANTITY_AT_IMP_OFFSET);
    }

    /**
     * Best sell price level (1st BBO level)
     *
     * @return the raw integer, the value times ten to the power of BEST_SELL_LEVEL_DECIMALS
     */
    public long bestSellLevel() {
        return Codec.getLongLE(buffer, offset + BEST_SELL_LEVEL_OFFSET);
    }

    /**
     * Quantity at the best sell price level
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestSellLevelQuantity() {
        return Codec.getLongLE(buffer, offset + BEST_SELL_LEVEL_QUANTITY_OFFSET);
    }

    /**
     * Best buy price level (1st BBO level)
     *
     * @return the raw integer, the value times ten to the power of BEST_BUY_LEVEL_DECIMALS
     */
    public long bestBuyLevel() {
        return Codec.getLongLE(buffer, offset + BEST_BUY_LEVEL_OFFSET);
    }

    /**
     * Quantity at the best buy price level
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestBuyLevelQuantity() {
        return Codec.getLongLE(buffer, offset + BEST_BUY_LEVEL_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", indicativeMatchingPrice=").append(indicativeMatchingPrice());
        builder.append(", indicativeMatchingVolume=").append(Long.toUnsignedString(indicativeMatchingVolume()));
        builder.append(", totalSellQuantityAtImp=").append(Long.toUnsignedString(totalSellQuantityAtImp()));
        builder.append(", totalBuyQuantityAtImp=").append(Long.toUnsignedString(totalBuyQuantityAtImp()));
        builder.append(", bestSellLevel=").append(bestSellLevel());
        builder.append(", bestSellLevelQuantity=").append(Long.toUnsignedString(bestSellLevelQuantity()));
        builder.append(", bestBuyLevel=").append(bestBuyLevel());
        builder.append(", bestBuyLevelQuantity=").append(Long.toUnsignedString(bestBuyLevelQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
