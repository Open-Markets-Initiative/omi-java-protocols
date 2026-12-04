package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_46.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_46.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_46.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_46.types.Message;

/**
 * Represents the NominalPriceMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The Nominal message may be generated when an order is added, deleted or modified in a book or when trade or trade cancel is performed. Before the first Nominal Price message, the nominal price should be the same as the previous closing price provided in Security Definition (11).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NominalPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Nominal Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #nominalPrice()} starts, from the message's start.
     */
    public static final int NOMINAL_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #nominalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NOMINAL_PRICE_DECIMALS = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NominalPriceMessage() {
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
     * Uniquely identifies a security available for trading.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nominal price of a security. 3 implied decimal places. May be 0 in specific cases (e.g. no reference price).
     *
     * @return the raw integer, the value times ten to the power of NOMINAL_PRICE_DECIMALS
     */
    public int nominalPrice() {
        return Codec.getIntLE(buffer, offset + NOMINAL_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", nominalPrice=").append(nominalPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
