package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.enums.AuctionType;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.enums.CustomerIndicator;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.enums.ImbalanceDirection;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_6.types.Message;

/**
 * Represents the AuctionNotificationMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is also sent as notification that there is an exposed buy (sell) order available for execution at the National Best Offer (Bid).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 4;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 8;

    /**
     * Where {@link #pairedContracts()} starts, from the message's start.
     */
    public static final int PAIRED_CONTRACTS_OFFSET = 9;

    /**
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 13;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 14;

    /**
     * Where {@link #imbalancePrice()} starts, from the message's start.
     */
    public static final int IMBALANCE_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #imbalancePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 22;

    /**
     * Where {@link #customerIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_INDICATOR_OFFSET = 26;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 27;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionNotificationMessage() {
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
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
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
     * The total number of contracts that are eligible to be matched at the Current Reference Price. Zero for Order Exposure notifications.
     *
     * @return the value
     */
    public long pairedContracts() {
        return Codec.getIntBE(buffer, offset + PAIRED_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the market side of the imbalance
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * Indicates the market side of the imbalance
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Option ID assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The imbalance price.
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_PRICE_DECIMALS
     */
    public long imbalancePrice() {
        return Codec.getIntBE(buffer, offset + IMBALANCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The imbalance contracts.
     *
     * @return the value
     */
    public long imbalanceVolume() {
        return Codec.getIntBE(buffer, offset + IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Order Exposure only.
     *
     * @return the value, or null when the protocol declares none for {@link #customerIndicatorRaw()}
     */
    public CustomerIndicator customerIndicator() {
        return CustomerIndicator.get(customerIndicatorRaw());
    }

    /**
     * For Order Exposure only.
     *
     * @return the value as it was sent
     */
    public char customerIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public int reserved() {
        return (int) Codec.getUnsignedBE(buffer, offset + RESERVED_OFFSET, 3);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", auctionId=").append(auctionId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", pairedContracts=").append(pairedContracts());
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", optionId=").append(optionId());
        builder.append(", imbalancePrice=").append(imbalancePrice());
        builder.append(", imbalanceVolume=").append(imbalanceVolume());
        CustomerIndicator customerIndicator = customerIndicator();
        if (customerIndicator == null) {
            builder.append(", customerIndicator=").append(customerIndicatorRaw());
        }
        else {
            builder.append(", customerIndicator=").append(customerIndicator.name());
        }
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
