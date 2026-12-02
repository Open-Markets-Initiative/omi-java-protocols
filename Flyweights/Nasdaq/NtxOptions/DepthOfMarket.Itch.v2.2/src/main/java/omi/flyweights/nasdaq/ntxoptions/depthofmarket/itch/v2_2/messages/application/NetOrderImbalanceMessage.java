package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application;

import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.enums.AuctionType;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.enums.ImbalanceDirection;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.types.Message;

/**
 * Represents the NetOrderImbalanceMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is used to announce opening and re-opening auctions.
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
    public static final int BYTE_LENGTH = 49;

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
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 23;

    /**
     * Where {@link #imbalancePrice()} starts, from the message's start.
     */
    public static final int IMBALANCE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #imbalancePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 28;

    /**
     * Where {@link #customerFirmIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_FIRM_INDICATOR_OFFSET = 32;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestBidQuantity()} starts, from the message's start.
     */
    public static final int BEST_BID_QUANTITY_OFFSET = 37;

    /**
     * Where {@link #bestAskPrice()} starts, from the message's start.
     */
    public static final int BEST_ASK_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #bestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestAskQuantity()} starts, from the message's start.
     */
    public static final int BEST_ASK_QUANTITY_OFFSET = 45;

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
     * Integer ID of the option, as defined in the Derivative Directory Message.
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
     * Indicates the market side of the imbalance.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * Indicates the market side of the imbalance.
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Imbalance Price.
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_PRICE_DECIMALS
     */
    public int imbalancePrice() {
        return Codec.getIntBE(buffer, offset + IMBALANCE_PRICE_OFFSET);
    }

    /**
     * Imbalance volume.
     *
     * @return the value
     */
    public long imbalanceVolume() {
        return Codec.getIntBE(buffer, offset + IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer Firm Indicator
     *
     * @return the character
     */
    public char customerFirmIndicator() {
        return (char) (buffer.getByte(offset + CUSTOMER_FIRM_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Best Bid Price.
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public int bestBidPrice() {
        return Codec.getIntBE(buffer, offset + BEST_BID_PRICE_OFFSET);
    }

    /**
     * Best Bid Quantity.
     *
     * @return the value
     */
    public long bestBidQuantity() {
        return Codec.getIntBE(buffer, offset + BEST_BID_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best Ask Price.
     *
     * @return the raw integer, the value times ten to the power of BEST_ASK_PRICE_DECIMALS
     */
    public int bestAskPrice() {
        return Codec.getIntBE(buffer, offset + BEST_ASK_PRICE_OFFSET);
    }

    /**
     * Best Ask Quantity.
     *
     * @return the value
     */
    public long bestAskQuantity() {
        return Codec.getIntBE(buffer, offset + BEST_ASK_QUANTITY_OFFSET) & 0xFFFFFFFFL;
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
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", imbalancePrice=").append(imbalancePrice());
        builder.append(", imbalanceVolume=").append(imbalanceVolume());
        builder.append(", customerFirmIndicator=").append(customerFirmIndicator());
        builder.append(", bestBidPrice=").append(bestBidPrice());
        builder.append(", bestBidQuantity=").append(bestBidQuantity());
        builder.append(", bestAskPrice=").append(bestAskPrice());
        builder.append(", bestAskQuantity=").append(bestAskQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
