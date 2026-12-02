package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.enums.AuctionType;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.enums.OrderCapacity;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.enums.SideImbalanceDirection;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.types.Message;

/**
 * Represents the NetOrderImbalanceMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is used to announce opening and re-opening auctions only.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NetOrderImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Net Order Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 14;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 18;

    /**
     * Where {@link #pairedQuantity()} starts, from the message's start.
     */
    public static final int PAIRED_QUANTITY_OFFSET = 19;

    /**
     * Where {@link #sideImbalanceDirection()} starts, from the message's start.
     */
    public static final int SIDE_IMBALANCE_DIRECTION_OFFSET = 23;

    /**
     * Where {@link #priceImbalancePrice()} starts, from the message's start.
     */
    public static final int PRICE_IMBALANCE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #priceImbalancePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_IMBALANCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 28;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NetOrderImbalanceMessage() {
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
     * Internal system tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Integer ID of the option, as defined in the Options Directory Message.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Uniquely identifies the Auction for the trading day.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Auction Type
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction Type
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The total amount that are eligible to be matched at the Current Reference Price.
     *
     * @return the value
     */
    public long pairedQuantity() {
        return Codec.getIntBE(buffer, offset + PAIRED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the market side of the imbalance in case of Opening or the direction of the auction in case of Auction
     *
     * @return the value, or null when the protocol declares none for {@link #sideImbalanceDirectionRaw()}
     */
    public SideImbalanceDirection sideImbalanceDirection() {
        return SideImbalanceDirection.get(sideImbalanceDirectionRaw());
    }

    /**
     * Indicates the market side of the imbalance in case of Opening or the direction of the auction in case of Auction
     *
     * @return the value as it was sent
     */
    public char sideImbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + SIDE_IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Price in fixed point format with 6 whole number places followed by 4 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of PRICE_IMBALANCE_PRICE_DECIMALS
     */
    public int priceImbalancePrice() {
        return Codec.getIntBE(buffer, offset + PRICE_IMBALANCE_PRICE_OFFSET);
    }

    /**
     * Imbalance volume for opening auction. Will be 0 for other auctions
     *
     * @return the value
     */
    public long imbalanceVolume() {
        return Codec.getIntBE(buffer, offset + IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Order Capacity
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", auctionId=").append(auctionId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", pairedQuantity=").append(pairedQuantity());
        SideImbalanceDirection sideImbalanceDirection = sideImbalanceDirection();
        if (sideImbalanceDirection == null) {
            builder.append(", sideImbalanceDirection=").append(sideImbalanceDirectionRaw());
        }
        else {
            builder.append(", sideImbalanceDirection=").append(sideImbalanceDirection.name());
        }
        builder.append(", priceImbalancePrice=").append(priceImbalancePrice());
        builder.append(", imbalanceVolume=").append(imbalanceVolume());
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
