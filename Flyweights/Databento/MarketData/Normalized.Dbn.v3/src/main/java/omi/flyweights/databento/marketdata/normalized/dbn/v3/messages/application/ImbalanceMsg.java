package omi.flyweights.databento.marketdata.normalized.dbn.v3.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.Side;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.UnpairedSide;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Codec;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Message;

/**
 * Represents the ImbalanceMsg message from the Normalized protocol.
 *
 * <p>
 * An auction imbalance message; the record of the imbalance schema
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ImbalanceMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Imbalance Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 96;

    /**
     * Where {@link #tsRecv()} starts, from the message's start.
     */
    public static final int TS_RECV_OFFSET = 0;

    /**
     * Where {@link #refPrice()} starts, from the message's start.
     */
    public static final int REF_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #refPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REF_PRICE_DECIMALS = 9;

    /**
     * Where {@link #auctionTime()} starts, from the message's start.
     */
    public static final int AUCTION_TIME_OFFSET = 16;

    /**
     * Where {@link #contBookClrPrice()} starts, from the message's start.
     */
    public static final int CONT_BOOK_CLR_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #contBookClrPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONT_BOOK_CLR_PRICE_DECIMALS = 9;

    /**
     * Where {@link #auctInterestClrPrice()} starts, from the message's start.
     */
    public static final int AUCT_INTEREST_CLR_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #auctInterestClrPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCT_INTEREST_CLR_PRICE_DECIMALS = 9;

    /**
     * Where {@link #ssrFillingPrice()} starts, from the message's start.
     */
    public static final int SSR_FILLING_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #ssrFillingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SSR_FILLING_PRICE_DECIMALS = 9;

    /**
     * Where {@link #indMatchPrice()} starts, from the message's start.
     */
    public static final int IND_MATCH_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #indMatchPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IND_MATCH_PRICE_DECIMALS = 9;

    /**
     * Where {@link #upperCollar()} starts, from the message's start.
     */
    public static final int UPPER_COLLAR_OFFSET = 56;

    /**
     * The decimal places of {@link #upperCollar()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_COLLAR_DECIMALS = 9;

    /**
     * Where {@link #lowerCollar()} starts, from the message's start.
     */
    public static final int LOWER_COLLAR_OFFSET = 64;

    /**
     * The decimal places of {@link #lowerCollar()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_COLLAR_DECIMALS = 9;

    /**
     * Where {@link #pairedQty()} starts, from the message's start.
     */
    public static final int PAIRED_QTY_OFFSET = 72;

    /**
     * Where {@link #totalImbalanceQty()} starts, from the message's start.
     */
    public static final int TOTAL_IMBALANCE_QTY_OFFSET = 76;

    /**
     * Where {@link #marketImbalanceQty()} starts, from the message's start.
     */
    public static final int MARKET_IMBALANCE_QTY_OFFSET = 80;

    /**
     * Where {@link #unpairedQty()} starts, from the message's start.
     */
    public static final int UNPAIRED_QTY_OFFSET = 84;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 88;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 89;

    /**
     * Where {@link #auctionStatus()} starts, from the message's start.
     */
    public static final int AUCTION_STATUS_OFFSET = 90;

    /**
     * Where {@link #freezeStatus()} starts, from the message's start.
     */
    public static final int FREEZE_STATUS_OFFSET = 91;

    /**
     * Where {@link #numExtensions()} starts, from the message's start.
     */
    public static final int NUM_EXTENSIONS_OFFSET = 92;

    /**
     * Where {@link #unpairedSide()} starts, from the message's start.
     */
    public static final int UNPAIRED_SIDE_OFFSET = 93;

    /**
     * Where {@link #significantImbalance()} starts, from the message's start.
     */
    public static final int SIGNIFICANT_IMBALANCE_OFFSET = 94;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ImbalanceMsg() {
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
     * The capture-server-received timestamp expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tsRecv() {
        return Codec.getLongLE(buffer, offset + TS_RECV_OFFSET);
    }

    /**
     * The price at which the imbalance shares are calculated
     *
     * @return the raw integer, the value times ten to the power of REF_PRICE_DECIMALS
     */
    public long refPrice() {
        return Codec.getLongLE(buffer, offset + REF_PRICE_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return nanoseconds since the Unix epoch
     */
    public long auctionTime() {
        return Codec.getLongLE(buffer, offset + AUCTION_TIME_OFFSET);
    }

    /**
     * The hypothetical auction-clearing price for both cross and continuous orders
     *
     * @return the raw integer, the value times ten to the power of CONT_BOOK_CLR_PRICE_DECIMALS
     */
    public long contBookClrPrice() {
        return Codec.getLongLE(buffer, offset + CONT_BOOK_CLR_PRICE_OFFSET);
    }

    /**
     * The hypothetical auction-clearing price for cross orders only
     *
     * @return the raw integer, the value times ten to the power of AUCT_INTEREST_CLR_PRICE_DECIMALS
     */
    public long auctInterestClrPrice() {
        return Codec.getLongLE(buffer, offset + AUCT_INTEREST_CLR_PRICE_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return the raw integer, the value times ten to the power of SSR_FILLING_PRICE_DECIMALS
     */
    public long ssrFillingPrice() {
        return Codec.getLongLE(buffer, offset + SSR_FILLING_PRICE_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return the raw integer, the value times ten to the power of IND_MATCH_PRICE_DECIMALS
     */
    public long indMatchPrice() {
        return Codec.getLongLE(buffer, offset + IND_MATCH_PRICE_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return the raw integer, the value times ten to the power of UPPER_COLLAR_DECIMALS
     */
    public long upperCollar() {
        return Codec.getLongLE(buffer, offset + UPPER_COLLAR_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return the raw integer, the value times ten to the power of LOWER_COLLAR_DECIMALS
     */
    public long lowerCollar() {
        return Codec.getLongLE(buffer, offset + LOWER_COLLAR_OFFSET);
    }

    /**
     * The quantity of shares that are eligible to be matched at ref_price
     *
     * @return the value
     */
    public long pairedQty() {
        return Codec.getIntLE(buffer, offset + PAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The quantity of shares that are not paired at ref_price
     *
     * @return the value
     */
    public long totalImbalanceQty() {
        return Codec.getIntLE(buffer, offset + TOTAL_IMBALANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public long marketImbalanceQty() {
        return Codec.getIntLE(buffer, offset + MARKET_IMBALANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public long unpairedQty() {
        return Codec.getIntLE(buffer, offset + UNPAIRED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Venue-specific character code indicating the auction type; ~ when unused
     *
     * @return the character
     */
    public char auctionType() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The side that initiates the event
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The side that initiates the event
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public short auctionStatus() {
        return (short) (buffer.getByte(offset + AUCTION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public short freezeStatus() {
        return (short) (buffer.getByte(offset + FREEZE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public short numExtensions() {
        return (short) (buffer.getByte(offset + NUM_EXTENSIONS_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the value, or null when the protocol declares none for {@link #unpairedSideRaw()}
     */
    public UnpairedSide unpairedSide() {
        return UnpairedSide.get(unpairedSideRaw());
    }

    /**
     * Reserved for future use
     *
     * @return the value as it was sent
     */
    public char unpairedSideRaw() {
        return (char) (buffer.getByte(offset + UNPAIRED_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Venue-specific character code; for Nasdaq, contains the raw Price Variation Indicator
     *
     * @return the character
     */
    public char significantImbalance() {
        return (char) (buffer.getByte(offset + SIGNIFICANT_IMBALANCE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tsRecv=").append(tsRecv());
        builder.append(", refPrice=").append(refPrice());
        builder.append(", auctionTime=").append(auctionTime());
        builder.append(", contBookClrPrice=").append(contBookClrPrice());
        builder.append(", auctInterestClrPrice=").append(auctInterestClrPrice());
        builder.append(", ssrFillingPrice=").append(ssrFillingPrice());
        builder.append(", indMatchPrice=").append(indMatchPrice());
        builder.append(", upperCollar=").append(upperCollar());
        builder.append(", lowerCollar=").append(lowerCollar());
        builder.append(", pairedQty=").append(pairedQty());
        builder.append(", totalImbalanceQty=").append(totalImbalanceQty());
        builder.append(", marketImbalanceQty=").append(marketImbalanceQty());
        builder.append(", unpairedQty=").append(unpairedQty());
        builder.append(", auctionType=").append(auctionType());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", auctionStatus=").append(auctionStatus());
        builder.append(", freezeStatus=").append(freezeStatus());
        builder.append(", numExtensions=").append(numExtensions());
        UnpairedSide unpairedSide = unpairedSide();
        if (unpairedSide == null) {
            builder.append(", unpairedSide=").append(unpairedSideRaw());
        }
        else {
            builder.append(", unpairedSide=").append(unpairedSide.name());
        }
        builder.append(", significantImbalance=").append(significantImbalance());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
