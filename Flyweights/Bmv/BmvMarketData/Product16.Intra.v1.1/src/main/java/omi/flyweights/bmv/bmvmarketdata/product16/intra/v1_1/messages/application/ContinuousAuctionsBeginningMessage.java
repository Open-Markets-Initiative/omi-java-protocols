package omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product16.intra.v1_1.types.Message;

/**
 * Represents the ContinuousAuctionsBeginningMessage message from the Product16 protocol.
 *
 * <p>
 * Sent at the moment one of the Continuous, Volatility or SIC auctions is generated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ContinuousAuctionsBeginningMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Continuous Auctions Beginning Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #beginningTimeOfAuction()} starts, from the message's start.
     */
    public static final int BEGINNING_TIME_OF_AUCTION_OFFSET = 4;

    /**
     * Where {@link #endAuctionTime()} starts, from the message's start.
     */
    public static final int END_AUCTION_TIME_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ContinuousAuctionsBeginningMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Time at which auction begins
     *
     * @return the value
     */
    public long beginningTimeOfAuction() {
        return Codec.getLongBE(buffer, offset + BEGINNING_TIME_OF_AUCTION_OFFSET);
    }

    /**
     * Time at which auction ends
     *
     * @return the value
     */
    public long endAuctionTime() {
        return Codec.getLongBE(buffer, offset + END_AUCTION_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", beginningTimeOfAuction=").append(beginningTimeOfAuction());
        builder.append(", endAuctionTime=").append(endAuctionTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
