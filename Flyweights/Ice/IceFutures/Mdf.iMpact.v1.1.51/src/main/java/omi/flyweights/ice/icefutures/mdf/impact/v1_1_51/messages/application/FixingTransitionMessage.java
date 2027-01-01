package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.FixingStatus;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;

/**
 * Represents the FixingTransitionMessage message from the Mdf protocol.
 *
 * <p>
 * This message supports ICE Benchmark Administration’s (IBA) electronic Gold and Silver Auction and it is disseminated when there is a transition of the fixing market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FixingTransitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fixing Transition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #fixingStatus()} starts, from the message's start.
     */
    public static final int FIXING_STATUS_OFFSET = 4;

    /**
     * Where {@link #auctionEndTime()} starts, from the message's start.
     */
    public static final int AUCTION_END_TIME_OFFSET = 5;

    /**
     * Where {@link #thresholdImbalanceQty()} starts, from the message's start.
     */
    public static final int THRESHOLD_IMBALANCE_QTY_OFFSET = 13;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 17;

    /**
     * Where {@link #numDecimalsQuantity()} starts, from the message's start.
     */
    public static final int NUM_DECIMALS_QUANTITY_OFFSET = 25;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FixingTransitionMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * C - Closed, P - Preopen, L - Lockdown
     *
     * @return the value, or null when the protocol declares none for {@link #fixingStatusRaw()}
     */
    public FixingStatus fixingStatus() {
        return FixingStatus.get(fixingStatusRaw());
    }

    /**
     * C - Closed, P - Preopen, L - Lockdown
     *
     * @return the value as it was sent
     */
    public char fixingStatusRaw() {
        return (char) (buffer.getByte(offset + FIXING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Date time the Auction will end
     *
     * @return the value
     */
    public long auctionEndTime() {
        return Codec.getLongBE(buffer, offset + AUCTION_END_TIME_OFFSET);
    }

    /**
     * Threshold Imbalance Qty
     *
     * @return the value
     */
    public int thresholdImbalanceQty() {
        return Codec.getIntBE(buffer, offset + THRESHOLD_IMBALANCE_QTY_OFFSET);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    /**
     * Num Decimals
     *
     * @return the value
     */
    public byte numDecimalsQuantity() {
        return buffer.getByte(offset + NUM_DECIMALS_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        FixingStatus fixingStatus = fixingStatus();
        if (fixingStatus == null) {
            builder.append(", fixingStatus=").append(fixingStatusRaw());
        }
        else {
            builder.append(", fixingStatus=").append(fixingStatus.name());
        }
        builder.append(", auctionEndTime=").append(auctionEndTime());
        builder.append(", thresholdImbalanceQty=").append(thresholdImbalanceQty());
        builder.append(", messageDateTime=").append(messageDateTime());
        builder.append(", numDecimalsQuantity=").append(numDecimalsQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
