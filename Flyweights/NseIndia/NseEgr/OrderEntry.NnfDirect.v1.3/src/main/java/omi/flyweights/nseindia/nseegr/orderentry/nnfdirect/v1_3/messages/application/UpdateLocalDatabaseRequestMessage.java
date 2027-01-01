package omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Message;

/**
 * Represents the UpdateLocalDatabaseRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as UPDATE_LOCALDB_IN
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UpdateLocalDatabaseRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Update Local Database Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #lastUpdateSecurityTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_SECURITY_TIME_OFFSET = 0;

    /**
     * Where {@link #lastUpdateParticipantTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_PARTICIPANT_TIME_OFFSET = 4;

    /**
     * Where {@link #requestForOpenOrders()} starts, from the message's start.
     */
    public static final int REQUEST_FOR_OPEN_ORDERS_OFFSET = 8;

    /**
     * Where {@link #normalMarketStatus()} starts, from the message's start.
     */
    public static final int NORMAL_MARKET_STATUS_OFFSET = 10;

    /**
     * Where {@link #oddLotMarketStatus()} starts, from the message's start.
     */
    public static final int ODD_LOT_MARKET_STATUS_OFFSET = 12;

    /**
     * Where {@link #spotMarketStatus()} starts, from the message's start.
     */
    public static final int SPOT_MARKET_STATUS_OFFSET = 14;

    /**
     * Where {@link #auctionMarketStatus()} starts, from the message's start.
     */
    public static final int AUCTION_MARKET_STATUS_OFFSET = 16;

    /**
     * Where {@link #callAuction1MarketStatus()} starts, from the message's start.
     */
    public static final int CALL_AUCTION_1_MARKET_STATUS_OFFSET = 18;

    /**
     * Where {@link #callAuction2MarketStatus()} starts, from the message's start.
     */
    public static final int CALL_AUCTION_2_MARKET_STATUS_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UpdateLocalDatabaseRequestMessage() {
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
     * This field should contain the time when the security information was last updated
     *
     * @return the value
     */
    public int lastUpdateSecurityTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_SECURITY_TIME_OFFSET);
    }

    /**
     * Last Update Participant Time
     *
     * @return the value
     */
    public int lastUpdateParticipantTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_PARTICIPANT_TIME_OFFSET);
    }

    /**
     * This field should be set to ‘G’ if GTC and GTD orders are to be downloaded
     *
     * @return the character
     */
    public char requestForOpenOrders() {
        return (char) (buffer.getByte(offset + REQUEST_FOR_OPEN_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * This field should contain the latest Normal Market status available at TWS
     *
     * @return the value
     */
    public short normalMarketStatus() {
        return Codec.getShortBE(buffer, offset + NORMAL_MARKET_STATUS_OFFSET);
    }

    /**
     * This field should contain the latest Odd Lot Market status available at TWS
     *
     * @return the value
     */
    public short oddLotMarketStatus() {
        return Codec.getShortBE(buffer, offset + ODD_LOT_MARKET_STATUS_OFFSET);
    }

    /**
     * This field should contain the latest Spot Market status available at TWS
     *
     * @return the value
     */
    public short spotMarketStatus() {
        return Codec.getShortBE(buffer, offset + SPOT_MARKET_STATUS_OFFSET);
    }

    /**
     * This field should contain the latest Auction Market status available at TWS
     *
     * @return the value
     */
    public short auctionMarketStatus() {
        return Codec.getShortBE(buffer, offset + AUCTION_MARKET_STATUS_OFFSET);
    }

    /**
     * Call Auction1 Market Status
     *
     * @return the value
     */
    public short callAuction1MarketStatus() {
        return Codec.getShortBE(buffer, offset + CALL_AUCTION_1_MARKET_STATUS_OFFSET);
    }

    /**
     * Call Auction2 Market Status
     *
     * @return the value
     */
    public short callAuction2MarketStatus() {
        return Codec.getShortBE(buffer, offset + CALL_AUCTION_2_MARKET_STATUS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateSecurityTime=").append(lastUpdateSecurityTime());
        builder.append(", lastUpdateParticipantTime=").append(lastUpdateParticipantTime());
        builder.append(", requestForOpenOrders=").append(requestForOpenOrders());
        builder.append(", normalMarketStatus=").append(normalMarketStatus());
        builder.append(", oddLotMarketStatus=").append(oddLotMarketStatus());
        builder.append(", spotMarketStatus=").append(spotMarketStatus());
        builder.append(", auctionMarketStatus=").append(auctionMarketStatus());
        builder.append(", callAuction1MarketStatus=").append(callAuction1MarketStatus());
        builder.append(", callAuction2MarketStatus=").append(callAuction2MarketStatus());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
