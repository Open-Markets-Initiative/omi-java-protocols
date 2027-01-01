package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.Auction;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.Normal;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.Oddlot;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.RequestForOpenOrders;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.Spot;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;

/**
 * Represents the UpdateLocalDatabaseInMessage message from the OrderEntry protocol.
 *
 * <p>
 * Requests the local database download of securities, participants and open orders
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UpdateLocalDatabaseInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Update Local Database In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #lastUpdateSecurityTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_SECURITY_TIME_OFFSET = 0;

    /**
     * Where {@link #lastUpdateParticipantTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_PARTICIPANT_TIME_OFFSET = 4;

    /**
     * Where {@link #lastUpdateInstrumentTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_INSTRUMENT_TIME_OFFSET = 8;

    /**
     * Where {@link #lastUpdateIndexTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_INDEX_TIME_OFFSET = 12;

    /**
     * Where {@link #requestForOpenOrders()} starts, from the message's start.
     */
    public static final int REQUEST_FOR_OPEN_ORDERS_OFFSET = 16;

    /**
     * Where {@link #cFiller()} starts, from the message's start.
     */
    public static final int C_FILLER_OFFSET = 17;

    /**
     * Where {@link #stMarketStatusNormal()} starts, from the message's start.
     */
    public static final int ST_MARKET_STATUS_NORMAL_OFFSET = 18;

    /**
     * Where {@link #stMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int ST_MARKET_STATUS_ODDLOT_OFFSET = 20;

    /**
     * Where {@link #stMarketStatusSpot()} starts, from the message's start.
     */
    public static final int ST_MARKET_STATUS_SPOT_OFFSET = 22;

    /**
     * Where {@link #stMarketStatusAuction()} starts, from the message's start.
     */
    public static final int ST_MARKET_STATUS_AUCTION_OFFSET = 24;

    /**
     * Where {@link #stExMarketStatusNormal()} starts, from the message's start.
     */
    public static final int ST_EX_MARKET_STATUS_NORMAL_OFFSET = 26;

    /**
     * Where {@link #stExMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int ST_EX_MARKET_STATUS_ODDLOT_OFFSET = 28;

    /**
     * Where {@link #stExMarketStatusSpot()} starts, from the message's start.
     */
    public static final int ST_EX_MARKET_STATUS_SPOT_OFFSET = 30;

    /**
     * Where {@link #stExMarketStatusAuction()} starts, from the message's start.
     */
    public static final int ST_EX_MARKET_STATUS_AUCTION_OFFSET = 32;

    /**
     * Where {@link #stPlMarketStatusNormal()} starts, from the message's start.
     */
    public static final int ST_PL_MARKET_STATUS_NORMAL_OFFSET = 34;

    /**
     * Where {@link #stPlMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int ST_PL_MARKET_STATUS_ODDLOT_OFFSET = 36;

    /**
     * Where {@link #stPlMarketStatusSpot()} starts, from the message's start.
     */
    public static final int ST_PL_MARKET_STATUS_SPOT_OFFSET = 38;

    /**
     * Where {@link #stPlMarketStatusAuction()} starts, from the message's start.
     */
    public static final int ST_PL_MARKET_STATUS_AUCTION_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UpdateLocalDatabaseInMessage() {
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
     * Time the security information was last updated
     *
     * @return the value
     */
    public int lastUpdateSecurityTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_SECURITY_TIME_OFFSET);
    }

    /**
     * Time the participant information was last updated
     *
     * @return the value
     */
    public int lastUpdateParticipantTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_PARTICIPANT_TIME_OFFSET);
    }

    /**
     * Time the instruments were last updated
     *
     * @return the value
     */
    public int lastUpdateInstrumentTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_INSTRUMENT_TIME_OFFSET);
    }

    /**
     * Time the index information was last updated
     *
     * @return the value
     */
    public int lastUpdateIndexTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_INDEX_TIME_OFFSET);
    }

    /**
     * Whether good till cancelled and good till date orders are to be downloaded
     *
     * @return the value, or null when the protocol declares none for {@link #requestForOpenOrdersRaw()}
     */
    public RequestForOpenOrders requestForOpenOrders() {
        return RequestForOpenOrders.get(requestForOpenOrdersRaw());
    }

    /**
     * Whether good till cancelled and good till date orders are to be downloaded
     *
     * @return the value as it was sent
     */
    public char requestForOpenOrdersRaw() {
        return (char) (buffer.getByte(offset + REQUEST_FOR_OPEN_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * Filler
     *
     * @return the character
     */
    public char cFiller() {
        return (char) (buffer.getByte(offset + C_FILLER_OFFSET) & 0xFF);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #stMarketStatusNormalRaw()}
     */
    public Normal stMarketStatusNormal() {
        return Normal.get(stMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short stMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #stMarketStatusOddlotRaw()}
     */
    public Oddlot stMarketStatusOddlot() {
        return Oddlot.get(stMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short stMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #stMarketStatusSpotRaw()}
     */
    public Spot stMarketStatusSpot() {
        return Spot.get(stMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short stMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #stMarketStatusAuctionRaw()}
     */
    public Auction stMarketStatusAuction() {
        return Auction.get(stMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short stMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #stExMarketStatusNormalRaw()}
     */
    public Normal stExMarketStatusNormal() {
        return Normal.get(stExMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short stExMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #stExMarketStatusOddlotRaw()}
     */
    public Oddlot stExMarketStatusOddlot() {
        return Oddlot.get(stExMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short stExMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #stExMarketStatusSpotRaw()}
     */
    public Spot stExMarketStatusSpot() {
        return Spot.get(stExMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short stExMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #stExMarketStatusAuctionRaw()}
     */
    public Auction stExMarketStatusAuction() {
        return Auction.get(stExMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short stExMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #stPlMarketStatusNormalRaw()}
     */
    public Normal stPlMarketStatusNormal() {
        return Normal.get(stPlMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short stPlMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #stPlMarketStatusOddlotRaw()}
     */
    public Oddlot stPlMarketStatusOddlot() {
        return Oddlot.get(stPlMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short stPlMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #stPlMarketStatusSpotRaw()}
     */
    public Spot stPlMarketStatusSpot() {
        return Spot.get(stPlMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short stPlMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #stPlMarketStatusAuctionRaw()}
     */
    public Auction stPlMarketStatusAuction() {
        return Auction.get(stPlMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short stPlMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_AUCTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateSecurityTime=").append(lastUpdateSecurityTime());
        builder.append(", lastUpdateParticipantTime=").append(lastUpdateParticipantTime());
        builder.append(", lastUpdateInstrumentTime=").append(lastUpdateInstrumentTime());
        builder.append(", lastUpdateIndexTime=").append(lastUpdateIndexTime());
        RequestForOpenOrders requestForOpenOrders = requestForOpenOrders();
        if (requestForOpenOrders == null) {
            builder.append(", requestForOpenOrders=").append(requestForOpenOrdersRaw());
        }
        else {
            builder.append(", requestForOpenOrders=").append(requestForOpenOrders.name());
        }
        builder.append(", cFiller=").append(cFiller());
        Normal stMarketStatusNormal = stMarketStatusNormal();
        if (stMarketStatusNormal == null) {
            builder.append(", stMarketStatusNormal=").append(stMarketStatusNormalRaw());
        }
        else {
            builder.append(", stMarketStatusNormal=").append(stMarketStatusNormal.name());
        }
        Oddlot stMarketStatusOddlot = stMarketStatusOddlot();
        if (stMarketStatusOddlot == null) {
            builder.append(", stMarketStatusOddlot=").append(stMarketStatusOddlotRaw());
        }
        else {
            builder.append(", stMarketStatusOddlot=").append(stMarketStatusOddlot.name());
        }
        Spot stMarketStatusSpot = stMarketStatusSpot();
        if (stMarketStatusSpot == null) {
            builder.append(", stMarketStatusSpot=").append(stMarketStatusSpotRaw());
        }
        else {
            builder.append(", stMarketStatusSpot=").append(stMarketStatusSpot.name());
        }
        Auction stMarketStatusAuction = stMarketStatusAuction();
        if (stMarketStatusAuction == null) {
            builder.append(", stMarketStatusAuction=").append(stMarketStatusAuctionRaw());
        }
        else {
            builder.append(", stMarketStatusAuction=").append(stMarketStatusAuction.name());
        }
        Normal stExMarketStatusNormal = stExMarketStatusNormal();
        if (stExMarketStatusNormal == null) {
            builder.append(", stExMarketStatusNormal=").append(stExMarketStatusNormalRaw());
        }
        else {
            builder.append(", stExMarketStatusNormal=").append(stExMarketStatusNormal.name());
        }
        Oddlot stExMarketStatusOddlot = stExMarketStatusOddlot();
        if (stExMarketStatusOddlot == null) {
            builder.append(", stExMarketStatusOddlot=").append(stExMarketStatusOddlotRaw());
        }
        else {
            builder.append(", stExMarketStatusOddlot=").append(stExMarketStatusOddlot.name());
        }
        Spot stExMarketStatusSpot = stExMarketStatusSpot();
        if (stExMarketStatusSpot == null) {
            builder.append(", stExMarketStatusSpot=").append(stExMarketStatusSpotRaw());
        }
        else {
            builder.append(", stExMarketStatusSpot=").append(stExMarketStatusSpot.name());
        }
        Auction stExMarketStatusAuction = stExMarketStatusAuction();
        if (stExMarketStatusAuction == null) {
            builder.append(", stExMarketStatusAuction=").append(stExMarketStatusAuctionRaw());
        }
        else {
            builder.append(", stExMarketStatusAuction=").append(stExMarketStatusAuction.name());
        }
        Normal stPlMarketStatusNormal = stPlMarketStatusNormal();
        if (stPlMarketStatusNormal == null) {
            builder.append(", stPlMarketStatusNormal=").append(stPlMarketStatusNormalRaw());
        }
        else {
            builder.append(", stPlMarketStatusNormal=").append(stPlMarketStatusNormal.name());
        }
        Oddlot stPlMarketStatusOddlot = stPlMarketStatusOddlot();
        if (stPlMarketStatusOddlot == null) {
            builder.append(", stPlMarketStatusOddlot=").append(stPlMarketStatusOddlotRaw());
        }
        else {
            builder.append(", stPlMarketStatusOddlot=").append(stPlMarketStatusOddlot.name());
        }
        Spot stPlMarketStatusSpot = stPlMarketStatusSpot();
        if (stPlMarketStatusSpot == null) {
            builder.append(", stPlMarketStatusSpot=").append(stPlMarketStatusSpotRaw());
        }
        else {
            builder.append(", stPlMarketStatusSpot=").append(stPlMarketStatusSpot.name());
        }
        Auction stPlMarketStatusAuction = stPlMarketStatusAuction();
        if (stPlMarketStatusAuction == null) {
            builder.append(", stPlMarketStatusAuction=").append(stPlMarketStatusAuctionRaw());
        }
        else {
            builder.append(", stPlMarketStatusAuction=").append(stPlMarketStatusAuction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
