package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.UpdateType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;

/**
 * Represents the BidOfferUpdate message from the OrderEntry protocol.
 *
 * <p>
 * Message send during the IPO to the sell side or during the Tender Offer to the buy side
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BidOfferUpdate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bid Offer Update";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #updateType()} starts, from the message's start.
     */
    public static final int UPDATE_TYPE_OFFSET = 4;

    /**
     * Where {@link #totalBidSize()} starts, from the message's start.
     */
    public static final int TOTAL_BID_SIZE_OFFSET = 5;

    /**
     * Where {@link #totalOfferSize()} starts, from the message's start.
     */
    public static final int TOTAL_OFFER_SIZE_OFFSET = 13;

    /**
     * Where {@link #bidOrders()} starts, from the message's start.
     */
    public static final int BID_ORDERS_OFFSET = 21;

    /**
     * Where {@link #offerOrders()} starts, from the message's start.
     */
    public static final int OFFER_ORDERS_OFFSET = 25;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BidOfferUpdate() {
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
     * ID of the instrument being traded
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates a type of the BidOfferUpdate message
     *
     * @return the value, or null when the protocol declares none for {@link #updateTypeRaw()}
     */
    public UpdateType updateType() {
        return UpdateType.get(updateTypeRaw());
    }

    /**
     * Indicates a type of the BidOfferUpdate message
     *
     * @return the value as it was sent
     */
    public short updateTypeRaw() {
        return (short) (buffer.getByte(offset + UPDATE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Specifies the total bid size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalBidSize() {
        return Codec.getLongLE(buffer, offset + TOTAL_BID_SIZE_OFFSET);
    }

    /**
     * Specifies the total offer size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalOfferSize() {
        return Codec.getLongLE(buffer, offset + TOTAL_OFFER_SIZE_OFFSET);
    }

    /**
     * Number of bid orders
     *
     * @return the value
     */
    public long bidOrders() {
        return Codec.getIntLE(buffer, offset + BID_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of offer orders
     *
     * @return the value
     */
    public long offerOrders() {
        return Codec.getIntLE(buffer, offset + OFFER_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        UpdateType updateType = updateType();
        if (updateType == null) {
            builder.append(", updateType=").append(updateTypeRaw());
        }
        else {
            builder.append(", updateType=").append(updateType.name());
        }
        builder.append(", totalBidSize=").append(Long.toUnsignedString(totalBidSize()));
        builder.append(", totalOfferSize=").append(Long.toUnsignedString(totalOfferSize()));
        builder.append(", bidOrders=").append(bidOrders());
        builder.append(", offerOrders=").append(offerOrders());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
