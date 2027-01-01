package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums.AuctionStatus;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Codec;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Message;

/**
 * Represents the AuctionActivityMessage message from the Broadcast protocol.
 *
 * <p>
 * Sent as BCAST_AUCTION_INQUIRY_OUT for any auction related activity in CM
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionActivityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Activity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 0;

    /**
     * Where {@link #auctionNumber()} starts, from the message's start.
     */
    public static final int AUCTION_NUMBER_OFFSET = 4;

    /**
     * Where {@link #auctionStatus()} starts, from the message's start.
     */
    public static final int AUCTION_STATUS_OFFSET = 6;

    /**
     * Where {@link #initiatorType()} starts, from the message's start.
     */
    public static final int INITIATOR_TYPE_OFFSET = 8;

    /**
     * Where {@link #totalBuyQty()} starts, from the message's start.
     */
    public static final int TOTAL_BUY_QTY_OFFSET = 10;

    /**
     * Where {@link #bestBuyPrice()} starts, from the message's start.
     */
    public static final int BEST_BUY_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #bestBuyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BUY_PRICE_DECIMALS = 2;

    /**
     * Where {@link #totalSellQty()} starts, from the message's start.
     */
    public static final int TOTAL_SELL_QTY_OFFSET = 18;

    /**
     * Where {@link #bestSellPrice()} starts, from the message's start.
     */
    public static final int BEST_SELL_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #bestSellPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_SELL_PRICE_DECIMALS = 2;

    /**
     * Where {@link #auctionPrice()} starts, from the message's start.
     */
    public static final int AUCTION_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #auctionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_PRICE_DECIMALS = 2;

    /**
     * Where {@link #auctionQty()} starts, from the message's start.
     */
    public static final int AUCTION_QTY_OFFSET = 30;

    /**
     * Where {@link #settlementPeriod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionActivityMessage() {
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
     * Token of the security being updated, unique to a symbol and series
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Auction number
     *
     * @return the value
     */
    public short auctionNumber() {
        return Codec.getShortBE(buffer, offset + AUCTION_NUMBER_OFFSET);
    }

    /**
     * Status of the auction
     *
     * @return the value, or null when the protocol declares none for {@link #auctionStatusRaw()}
     */
    public AuctionStatus auctionStatus() {
        return AuctionStatus.get(auctionStatusRaw());
    }

    /**
     * Status of the auction
     *
     * @return the value as it was sent
     */
    public short auctionStatusRaw() {
        return Codec.getShortBE(buffer, offset + AUCTION_STATUS_OFFSET);
    }

    /**
     * Whether the auction was initiated by a trader or by control
     *
     * @return the value
     */
    public short initiatorType() {
        return Codec.getShortBE(buffer, offset + INITIATOR_TYPE_OFFSET);
    }

    /**
     * Total buy quantity for the auction
     *
     * @return the value
     */
    public int totalBuyQty() {
        return Codec.getIntBE(buffer, offset + TOTAL_BUY_QTY_OFFSET);
    }

    /**
     * Best buy price, the highest price for a buy auction
     *
     * @return the raw integer, the value times ten to the power of BEST_BUY_PRICE_DECIMALS
     */
    public int bestBuyPrice() {
        return Codec.getIntBE(buffer, offset + BEST_BUY_PRICE_OFFSET);
    }

    /**
     * Total sell quantity for the auction
     *
     * @return the value
     */
    public int totalSellQty() {
        return Codec.getIntBE(buffer, offset + TOTAL_SELL_QTY_OFFSET);
    }

    /**
     * Best sell price, the lowest price for a sell auction
     *
     * @return the raw integer, the value times ten to the power of BEST_SELL_PRICE_DECIMALS
     */
    public int bestSellPrice() {
        return Codec.getIntBE(buffer, offset + BEST_SELL_PRICE_OFFSET);
    }

    /**
     * Price at which the auction trade took place
     *
     * @return the raw integer, the value times ten to the power of AUCTION_PRICE_DECIMALS
     */
    public int auctionPrice() {
        return Codec.getIntBE(buffer, offset + AUCTION_PRICE_OFFSET);
    }

    /**
     * Quantity of securities auctioned
     *
     * @return the value
     */
    public int auctionQty() {
        return Codec.getIntBE(buffer, offset + AUCTION_QTY_OFFSET);
    }

    /**
     * Settlement period defaulted by the exchange
     *
     * @return the value
     */
    public short settlementPeriod() {
        return Codec.getShortBE(buffer, offset + SETTLEMENT_PERIOD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        builder.append(", auctionNumber=").append(auctionNumber());
        AuctionStatus auctionStatus = auctionStatus();
        if (auctionStatus == null) {
            builder.append(", auctionStatus=").append(auctionStatusRaw());
        }
        else {
            builder.append(", auctionStatus=").append(auctionStatus.name());
        }
        builder.append(", initiatorType=").append(initiatorType());
        builder.append(", totalBuyQty=").append(totalBuyQty());
        builder.append(", bestBuyPrice=").append(bestBuyPrice());
        builder.append(", totalSellQty=").append(totalSellQty());
        builder.append(", bestSellPrice=").append(bestSellPrice());
        builder.append(", auctionPrice=").append(auctionPrice());
        builder.append(", auctionQty=").append(auctionQty());
        builder.append(", settlementPeriod=").append(settlementPeriod());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
