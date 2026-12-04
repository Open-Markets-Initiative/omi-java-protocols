package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v1_06.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v1_06.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v1_06.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v1_06.types.Message;

/**
 * Represents the EquilibriumPriceUpdate message from the DepthOfBook protocol.
 *
 * <p>
 * Used when auctions occur. The message provides the changes in equilibrium price. If any Price field has bit 31 set (the highest bit, MIN_INT) while all other bits are zero (decimal -2147483648), this means that no price is available
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquilibriumPriceUpdate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equilibrium Price Update";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #availableBidQuantityAtEquilibriumPrice()} starts, from the message's start.
     */
    public static final int AVAILABLE_BID_QUANTITY_AT_EQUILIBRIUM_PRICE_OFFSET = 8;

    /**
     * Where {@link #availableAskQuantityAtEquilibriumPrice()} starts, from the message's start.
     */
    public static final int AVAILABLE_ASK_QUANTITY_AT_EQUILIBRIUM_PRICE_OFFSET = 16;

    /**
     * Where {@link #equilibriumPrice()} starts, from the message's start.
     */
    public static final int EQUILIBRIUM_PRICE_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquilibriumPriceUpdate() {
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
     * Timestamp - Nanoseconds. Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity at equilibrium price on the bid side
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long availableBidQuantityAtEquilibriumPrice() {
        return Codec.getLongBE(buffer, offset + AVAILABLE_BID_QUANTITY_AT_EQUILIBRIUM_PRICE_OFFSET);
    }

    /**
     * Quantity at equilibrium price on the bid side (sic, the document repeats the bid side wording for the ask quantity)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long availableAskQuantityAtEquilibriumPrice() {
        return Codec.getLongBE(buffer, offset + AVAILABLE_ASK_QUANTITY_AT_EQUILIBRIUM_PRICE_OFFSET);
    }

    /**
     * Equilibrium Price
     *
     * @return the value
     */
    public int equilibriumPrice() {
        return Codec.getIntBE(buffer, offset + EQUILIBRIUM_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", availableBidQuantityAtEquilibriumPrice=").append(Long.toUnsignedString(availableBidQuantityAtEquilibriumPrice()));
        builder.append(", availableAskQuantityAtEquilibriumPrice=").append(Long.toUnsignedString(availableAskQuantityAtEquilibriumPrice()));
        builder.append(", equilibriumPrice=").append(equilibriumPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
