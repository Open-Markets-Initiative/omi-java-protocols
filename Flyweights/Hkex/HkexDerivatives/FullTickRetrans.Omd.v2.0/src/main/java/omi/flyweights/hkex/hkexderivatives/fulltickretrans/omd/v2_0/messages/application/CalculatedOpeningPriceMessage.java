package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.Message;

/**
 * Represents the CalculatedOpeningPriceMessage message from the FullTickRetrans protocol.
 *
 * <p>
 * The Calculated Opening Price (COP) message indicates an instrument's theoretical opening price during the pre-opening phases of the market prior to an auction
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CalculatedOpeningPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Calculated Opening Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #calculatedOpeningPrice()} starts, from the message's start.
     */
    public static final int CALCULATED_OPENING_PRICE_OFFSET = 4;

    /**
     * Where {@link #calculatedOpeningQuantity()} starts, from the message's start.
     */
    public static final int CALCULATED_OPENING_QUANTITY_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CalculatedOpeningPriceMessage() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Calculated Opening Price
     *
     * @return the value
     */
    public long calculatedOpeningPrice() {
        return Codec.getLongLE(buffer, offset + CALCULATED_OPENING_PRICE_OFFSET);
    }

    /**
     * Shows the quantity available at Calculated Opening Price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long calculatedOpeningQuantity() {
        return Codec.getLongLE(buffer, offset + CALCULATED_OPENING_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", calculatedOpeningPrice=").append(calculatedOpeningPrice());
        builder.append(", calculatedOpeningQuantity=").append(Long.toUnsignedString(calculatedOpeningQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
