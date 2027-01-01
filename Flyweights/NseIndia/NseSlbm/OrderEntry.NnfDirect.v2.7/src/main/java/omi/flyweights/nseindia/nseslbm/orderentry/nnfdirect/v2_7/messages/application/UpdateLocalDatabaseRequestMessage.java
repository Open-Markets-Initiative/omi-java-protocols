package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.AuctionMarketStatus;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.NormalMarketStatus;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.OddLotMarketStatus;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.RequestForOpenOrders;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.SpotMarketStatus;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Codec;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;

/**
 * Represents the UpdateLocalDatabaseRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as UPDATE_LOCALDB_IN to request the local database download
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
    public static final int BYTE_LENGTH = 18;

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
     * Time the security information was last updated; zero for a complete download
     *
     * @return the value
     */
    public int lastUpdateSecurityTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_SECURITY_TIME_OFFSET);
    }

    /**
     * Time the participant information was last updated; zero for a complete download
     *
     * @return the value
     */
    public int lastUpdateParticipantTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_PARTICIPANT_TIME_OFFSET);
    }

    /**
     * G to download GTC and GTD orders, else N
     *
     * @return the value, or null when the protocol declares none for {@link #requestForOpenOrdersRaw()}
     */
    public RequestForOpenOrders requestForOpenOrders() {
        return RequestForOpenOrders.get(requestForOpenOrdersRaw());
    }

    /**
     * G to download GTC and GTD orders, else N
     *
     * @return the value as it was sent
     */
    public char requestForOpenOrdersRaw() {
        return (char) (buffer.getByte(offset + REQUEST_FOR_OPEN_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * Latest normal market status available at the workstation
     *
     * @return the value, or null when the protocol declares none for {@link #normalMarketStatusRaw()}
     */
    public NormalMarketStatus normalMarketStatus() {
        return NormalMarketStatus.get(normalMarketStatusRaw());
    }

    /**
     * Latest normal market status available at the workstation
     *
     * @return the value as it was sent
     */
    public short normalMarketStatusRaw() {
        return Codec.getShortBE(buffer, offset + NORMAL_MARKET_STATUS_OFFSET);
    }

    /**
     * Latest odd lot market status available at the workstation
     *
     * @return the value, or null when the protocol declares none for {@link #oddLotMarketStatusRaw()}
     */
    public OddLotMarketStatus oddLotMarketStatus() {
        return OddLotMarketStatus.get(oddLotMarketStatusRaw());
    }

    /**
     * Latest odd lot market status available at the workstation
     *
     * @return the value as it was sent
     */
    public short oddLotMarketStatusRaw() {
        return Codec.getShortBE(buffer, offset + ODD_LOT_MARKET_STATUS_OFFSET);
    }

    /**
     * Latest spot market status available at the workstation
     *
     * @return the value, or null when the protocol declares none for {@link #spotMarketStatusRaw()}
     */
    public SpotMarketStatus spotMarketStatus() {
        return SpotMarketStatus.get(spotMarketStatusRaw());
    }

    /**
     * Latest spot market status available at the workstation
     *
     * @return the value as it was sent
     */
    public short spotMarketStatusRaw() {
        return Codec.getShortBE(buffer, offset + SPOT_MARKET_STATUS_OFFSET);
    }

    /**
     * Latest auction market status available at the workstation
     *
     * @return the value, or null when the protocol declares none for {@link #auctionMarketStatusRaw()}
     */
    public AuctionMarketStatus auctionMarketStatus() {
        return AuctionMarketStatus.get(auctionMarketStatusRaw());
    }

    /**
     * Latest auction market status available at the workstation
     *
     * @return the value as it was sent
     */
    public short auctionMarketStatusRaw() {
        return Codec.getShortBE(buffer, offset + AUCTION_MARKET_STATUS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateSecurityTime=").append(lastUpdateSecurityTime());
        builder.append(", lastUpdateParticipantTime=").append(lastUpdateParticipantTime());
        RequestForOpenOrders requestForOpenOrders = requestForOpenOrders();
        if (requestForOpenOrders == null) {
            builder.append(", requestForOpenOrders=").append(requestForOpenOrdersRaw());
        }
        else {
            builder.append(", requestForOpenOrders=").append(requestForOpenOrders.name());
        }
        NormalMarketStatus normalMarketStatus = normalMarketStatus();
        if (normalMarketStatus == null) {
            builder.append(", normalMarketStatus=").append(normalMarketStatusRaw());
        }
        else {
            builder.append(", normalMarketStatus=").append(normalMarketStatus.name());
        }
        OddLotMarketStatus oddLotMarketStatus = oddLotMarketStatus();
        if (oddLotMarketStatus == null) {
            builder.append(", oddLotMarketStatus=").append(oddLotMarketStatusRaw());
        }
        else {
            builder.append(", oddLotMarketStatus=").append(oddLotMarketStatus.name());
        }
        SpotMarketStatus spotMarketStatus = spotMarketStatus();
        if (spotMarketStatus == null) {
            builder.append(", spotMarketStatus=").append(spotMarketStatusRaw());
        }
        else {
            builder.append(", spotMarketStatus=").append(spotMarketStatus.name());
        }
        AuctionMarketStatus auctionMarketStatus = auctionMarketStatus();
        if (auctionMarketStatus == null) {
            builder.append(", auctionMarketStatus=").append(auctionMarketStatusRaw());
        }
        else {
            builder.append(", auctionMarketStatus=").append(auctionMarketStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
