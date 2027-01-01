package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;

/**
 * Represents the UpdateLocaldbInMessage message from the OrderEntry protocol.
 *
 * <p>
 * 7300 MS_UPDATE_LOCAL_DATABA 82 I SE, carried in the MS_UPDATE_LOCAL_DATABASE structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UpdateLocaldbInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Update Localdb In Message";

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
    public UpdateLocaldbInMessage() {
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
     * This field should contain the time when the Security information was last updated for all Security information that is downloaded
     *
     * @return the value
     */
    public int lastUpdateSecurityTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_SECURITY_TIME_OFFSET);
    }

    /**
     * LastUpdateParticipantTime
     *
     * @return the value
     */
    public int lastUpdateParticipantTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_PARTICIPANT_TIME_OFFSET);
    }

    /**
     * LastUpdateInstrumentTime
     *
     * @return the value
     */
    public int lastUpdateInstrumentTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_INSTRUMENT_TIME_OFFSET);
    }

    /**
     * LastUpdateIndexTime
     *
     * @return the value
     */
    public int lastUpdateIndexTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_INDEX_TIME_OFFSET);
    }

    /**
     * RequestForOpenOrders
     *
     * @return the character
     */
    public char requestForOpenOrders() {
        return (char) (buffer.getByte(offset + REQUEST_FOR_OPEN_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * cFiller
     *
     * @return the character
     */
    public char cFiller() {
        return (char) (buffer.getByte(offset + C_FILLER_OFFSET) & 0xFF);
    }

    /**
     * Normal
     *
     * @return the value
     */
    public short stMarketStatusNormal() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Oddlot
     *
     * @return the value
     */
    public short stMarketStatusOddlot() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Spot
     *
     * @return the value
     */
    public short stMarketStatusSpot() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Auction
     *
     * @return the value
     */
    public short stMarketStatusAuction() {
        return Codec.getShortBE(buffer, offset + ST_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Normal
     *
     * @return the value
     */
    public short stExMarketStatusNormal() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Oddlot
     *
     * @return the value
     */
    public short stExMarketStatusOddlot() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Spot
     *
     * @return the value
     */
    public short stExMarketStatusSpot() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Auction
     *
     * @return the value
     */
    public short stExMarketStatusAuction() {
        return Codec.getShortBE(buffer, offset + ST_EX_MARKET_STATUS_AUCTION_OFFSET);
    }

    /**
     * Normal
     *
     * @return the value
     */
    public short stPlMarketStatusNormal() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_NORMAL_OFFSET);
    }

    /**
     * Oddlot
     *
     * @return the value
     */
    public short stPlMarketStatusOddlot() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_ODDLOT_OFFSET);
    }

    /**
     * Spot
     *
     * @return the value
     */
    public short stPlMarketStatusSpot() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_SPOT_OFFSET);
    }

    /**
     * Auction
     *
     * @return the value
     */
    public short stPlMarketStatusAuction() {
        return Codec.getShortBE(buffer, offset + ST_PL_MARKET_STATUS_AUCTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateSecurityTime=").append(lastUpdateSecurityTime());
        builder.append(", lastUpdateParticipantTime=").append(lastUpdateParticipantTime());
        builder.append(", lastUpdateInstrumentTime=").append(lastUpdateInstrumentTime());
        builder.append(", lastUpdateIndexTime=").append(lastUpdateIndexTime());
        builder.append(", requestForOpenOrders=").append(requestForOpenOrders());
        builder.append(", cFiller=").append(cFiller());
        builder.append(", stMarketStatusNormal=").append(stMarketStatusNormal());
        builder.append(", stMarketStatusOddlot=").append(stMarketStatusOddlot());
        builder.append(", stMarketStatusSpot=").append(stMarketStatusSpot());
        builder.append(", stMarketStatusAuction=").append(stMarketStatusAuction());
        builder.append(", stExMarketStatusNormal=").append(stExMarketStatusNormal());
        builder.append(", stExMarketStatusOddlot=").append(stExMarketStatusOddlot());
        builder.append(", stExMarketStatusSpot=").append(stExMarketStatusSpot());
        builder.append(", stExMarketStatusAuction=").append(stExMarketStatusAuction());
        builder.append(", stPlMarketStatusNormal=").append(stPlMarketStatusNormal());
        builder.append(", stPlMarketStatusOddlot=").append(stPlMarketStatusOddlot());
        builder.append(", stPlMarketStatusSpot=").append(stPlMarketStatusSpot());
        builder.append(", stPlMarketStatusAuction=").append(stPlMarketStatusAuction());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
