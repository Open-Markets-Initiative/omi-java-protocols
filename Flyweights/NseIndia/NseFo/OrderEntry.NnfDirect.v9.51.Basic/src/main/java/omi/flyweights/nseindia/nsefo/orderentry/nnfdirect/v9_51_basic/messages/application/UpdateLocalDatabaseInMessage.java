package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.ExMarketStatusAuction;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.ExMarketStatusNormal;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.ExMarketStatusOddlot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.ExMarketStatusSpot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.MarketStatusAuction;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.MarketStatusNormal;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.MarketStatusOddlot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.MarketStatusSpot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.PlMarketStatusAuction;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.PlMarketStatusNormal;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.PlMarketStatusOddlot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums.PlMarketStatusSpot;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;

/**
 * Represents the UpdateLocalDatabaseInMessage message from the OrderEntry protocol.
 *
 * <p>
 * Requests the local database download of contracts and participants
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
     * Where {@link #marketStatusNormal()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_NORMAL_OFFSET = 18;

    /**
     * Where {@link #marketStatusOddlot()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_ODDLOT_OFFSET = 20;

    /**
     * Where {@link #marketStatusSpot()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_SPOT_OFFSET = 22;

    /**
     * Where {@link #marketStatusAuction()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_AUCTION_OFFSET = 24;

    /**
     * Where {@link #exMarketStatusNormal()} starts, from the message's start.
     */
    public static final int EX_MARKET_STATUS_NORMAL_OFFSET = 26;

    /**
     * Where {@link #exMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int EX_MARKET_STATUS_ODDLOT_OFFSET = 28;

    /**
     * Where {@link #exMarketStatusSpot()} starts, from the message's start.
     */
    public static final int EX_MARKET_STATUS_SPOT_OFFSET = 30;

    /**
     * Where {@link #exMarketStatusAuction()} starts, from the message's start.
     */
    public static final int EX_MARKET_STATUS_AUCTION_OFFSET = 32;

    /**
     * Where {@link #plMarketStatusNormal()} starts, from the message's start.
     */
    public static final int PL_MARKET_STATUS_NORMAL_OFFSET = 34;

    /**
     * Where {@link #plMarketStatusOddlot()} starts, from the message's start.
     */
    public static final int PL_MARKET_STATUS_ODDLOT_OFFSET = 36;

    /**
     * Where {@link #plMarketStatusSpot()} starts, from the message's start.
     */
    public static final int PL_MARKET_STATUS_SPOT_OFFSET = 38;

    /**
     * Where {@link #plMarketStatusAuction()} starts, from the message's start.
     */
    public static final int PL_MARKET_STATUS_AUCTION_OFFSET = 40;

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
     * Time the security master was last updated
     *
     * @return the value
     */
    public int lastUpdateSecurityTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_SECURITY_TIME_OFFSET);
    }

    /**
     * Time the participant master was last updated
     *
     * @return the value
     */
    public int lastUpdateParticipantTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_PARTICIPANT_TIME_OFFSET);
    }

    /**
     * Time the instrument master was last updated
     *
     * @return the value
     */
    public int lastUpdateInstrumentTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_INSTRUMENT_TIME_OFFSET);
    }

    /**
     * Time the index master was last updated
     *
     * @return the value
     */
    public int lastUpdateIndexTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_INDEX_TIME_OFFSET);
    }

    /**
     * Whether open orders are also requested
     *
     * @return the character
     */
    public char requestForOpenOrders() {
        return (char) (buffer.getByte(offset + REQUEST_FOR_OPEN_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusNormalRaw()}
     */
    public MarketStatusNormal marketStatusNormal() {
        return MarketStatusNormal.get(marketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short marketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusOddlotRaw()}
     */
    public MarketStatusOddlot marketStatusOddlot() {
        return MarketStatusOddlot.get(marketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short marketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusSpotRaw()}
     */
    public MarketStatusSpot marketStatusSpot() {
        return MarketStatusSpot.get(marketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short marketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusAuctionRaw()}
     */
    public MarketStatusAuction marketStatusAuction() {
        return MarketStatusAuction.get(marketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short marketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #exMarketStatusNormalRaw()}
     */
    public ExMarketStatusNormal exMarketStatusNormal() {
        return ExMarketStatusNormal.get(exMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short exMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + EX_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #exMarketStatusOddlotRaw()}
     */
    public ExMarketStatusOddlot exMarketStatusOddlot() {
        return ExMarketStatusOddlot.get(exMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short exMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + EX_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #exMarketStatusSpotRaw()}
     */
    public ExMarketStatusSpot exMarketStatusSpot() {
        return ExMarketStatusSpot.get(exMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short exMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + EX_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #exMarketStatusAuctionRaw()}
     */
    public ExMarketStatusAuction exMarketStatusAuction() {
        return ExMarketStatusAuction.get(exMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short exMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + EX_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Status of the normal market
     *
     * @return the value, or null when the protocol declares none for {@link #plMarketStatusNormalRaw()}
     */
    public PlMarketStatusNormal plMarketStatusNormal() {
        return PlMarketStatusNormal.get(plMarketStatusNormalRaw());
    }

    /**
     * Status of the normal market
     *
     * @return the value as it was sent
     */
    public short plMarketStatusNormalRaw() {
        return Codec.getShortBE(buffer, offset + PL_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Status of the odd lot market
     *
     * @return the value, or null when the protocol declares none for {@link #plMarketStatusOddlotRaw()}
     */
    public PlMarketStatusOddlot plMarketStatusOddlot() {
        return PlMarketStatusOddlot.get(plMarketStatusOddlotRaw());
    }

    /**
     * Status of the odd lot market
     *
     * @return the value as it was sent
     */
    public short plMarketStatusOddlotRaw() {
        return Codec.getShortBE(buffer, offset + PL_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Status of the spot market
     *
     * @return the value, or null when the protocol declares none for {@link #plMarketStatusSpotRaw()}
     */
    public PlMarketStatusSpot plMarketStatusSpot() {
        return PlMarketStatusSpot.get(plMarketStatusSpotRaw());
    }

    /**
     * Status of the spot market
     *
     * @return the value as it was sent
     */
    public short plMarketStatusSpotRaw() {
        return Codec.getShortBE(buffer, offset + PL_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Status of the auction market
     *
     * @return the value, or null when the protocol declares none for {@link #plMarketStatusAuctionRaw()}
     */
    public PlMarketStatusAuction plMarketStatusAuction() {
        return PlMarketStatusAuction.get(plMarketStatusAuctionRaw());
    }

    /**
     * Status of the auction market
     *
     * @return the value as it was sent
     */
    public short plMarketStatusAuctionRaw() {
        return Codec.getShortBE(buffer, offset + PL_MARKET_STATUS_AUCTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateSecurityTime=").append(lastUpdateSecurityTime());
        builder.append(", lastUpdateParticipantTime=").append(lastUpdateParticipantTime());
        builder.append(", lastUpdateInstrumentTime=").append(lastUpdateInstrumentTime());
        builder.append(", lastUpdateIndexTime=").append(lastUpdateIndexTime());
        builder.append(", requestForOpenOrders=").append(requestForOpenOrders());
        MarketStatusNormal marketStatusNormal = marketStatusNormal();
        if (marketStatusNormal == null) {
            builder.append(", marketStatusNormal=").append(marketStatusNormalRaw());
        }
        else {
            builder.append(", marketStatusNormal=").append(marketStatusNormal.name());
        }
        MarketStatusOddlot marketStatusOddlot = marketStatusOddlot();
        if (marketStatusOddlot == null) {
            builder.append(", marketStatusOddlot=").append(marketStatusOddlotRaw());
        }
        else {
            builder.append(", marketStatusOddlot=").append(marketStatusOddlot.name());
        }
        MarketStatusSpot marketStatusSpot = marketStatusSpot();
        if (marketStatusSpot == null) {
            builder.append(", marketStatusSpot=").append(marketStatusSpotRaw());
        }
        else {
            builder.append(", marketStatusSpot=").append(marketStatusSpot.name());
        }
        MarketStatusAuction marketStatusAuction = marketStatusAuction();
        if (marketStatusAuction == null) {
            builder.append(", marketStatusAuction=").append(marketStatusAuctionRaw());
        }
        else {
            builder.append(", marketStatusAuction=").append(marketStatusAuction.name());
        }
        ExMarketStatusNormal exMarketStatusNormal = exMarketStatusNormal();
        if (exMarketStatusNormal == null) {
            builder.append(", exMarketStatusNormal=").append(exMarketStatusNormalRaw());
        }
        else {
            builder.append(", exMarketStatusNormal=").append(exMarketStatusNormal.name());
        }
        ExMarketStatusOddlot exMarketStatusOddlot = exMarketStatusOddlot();
        if (exMarketStatusOddlot == null) {
            builder.append(", exMarketStatusOddlot=").append(exMarketStatusOddlotRaw());
        }
        else {
            builder.append(", exMarketStatusOddlot=").append(exMarketStatusOddlot.name());
        }
        ExMarketStatusSpot exMarketStatusSpot = exMarketStatusSpot();
        if (exMarketStatusSpot == null) {
            builder.append(", exMarketStatusSpot=").append(exMarketStatusSpotRaw());
        }
        else {
            builder.append(", exMarketStatusSpot=").append(exMarketStatusSpot.name());
        }
        ExMarketStatusAuction exMarketStatusAuction = exMarketStatusAuction();
        if (exMarketStatusAuction == null) {
            builder.append(", exMarketStatusAuction=").append(exMarketStatusAuctionRaw());
        }
        else {
            builder.append(", exMarketStatusAuction=").append(exMarketStatusAuction.name());
        }
        PlMarketStatusNormal plMarketStatusNormal = plMarketStatusNormal();
        if (plMarketStatusNormal == null) {
            builder.append(", plMarketStatusNormal=").append(plMarketStatusNormalRaw());
        }
        else {
            builder.append(", plMarketStatusNormal=").append(plMarketStatusNormal.name());
        }
        PlMarketStatusOddlot plMarketStatusOddlot = plMarketStatusOddlot();
        if (plMarketStatusOddlot == null) {
            builder.append(", plMarketStatusOddlot=").append(plMarketStatusOddlotRaw());
        }
        else {
            builder.append(", plMarketStatusOddlot=").append(plMarketStatusOddlot.name());
        }
        PlMarketStatusSpot plMarketStatusSpot = plMarketStatusSpot();
        if (plMarketStatusSpot == null) {
            builder.append(", plMarketStatusSpot=").append(plMarketStatusSpotRaw());
        }
        else {
            builder.append(", plMarketStatusSpot=").append(plMarketStatusSpot.name());
        }
        PlMarketStatusAuction plMarketStatusAuction = plMarketStatusAuction();
        if (plMarketStatusAuction == null) {
            builder.append(", plMarketStatusAuction=").append(plMarketStatusAuctionRaw());
        }
        else {
            builder.append(", plMarketStatusAuction=").append(plMarketStatusAuction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
