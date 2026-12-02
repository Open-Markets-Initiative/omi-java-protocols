package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Message;

/**
 * Represents the PriceLimitsMessage message from the ReferenceDataSnapshot protocol.
 *
 * <p>
 * Describes the upper and lower price limits for an outright tradable instrument. Where Daily Price Limits are enabled for a contract they are published for electronic tradable instruments, and the same limits also apply to non-electronic tradable instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceLimitsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Limits Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #upperPriceLimit()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_LIMIT_OFFSET = 8;

    /**
     * The decimal places of {@link #upperPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_PRICE_LIMIT_DECIMALS = 6;

    /**
     * Where {@link #lowerPriceLimit()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_LIMIT_OFFSET = 16;

    /**
     * The decimal places of {@link #lowerPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PRICE_LIMIT_DECIMALS = 6;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceLimitsMessage() {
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
     * The id of the security for which trades in this tradable instrument are held.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Upper price limit for the outright tradable instrument for the current trading day, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of UPPER_PRICE_LIMIT_DECIMALS
     */
    public long upperPriceLimit() {
        return Codec.getLongLE(buffer, offset + UPPER_PRICE_LIMIT_OFFSET);
    }

    /**
     * Lower price limit for the outright tradable instrument for the current trading day, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of LOWER_PRICE_LIMIT_DECIMALS
     */
    public long lowerPriceLimit() {
        return Codec.getLongLE(buffer, offset + LOWER_PRICE_LIMIT_OFFSET);
    }

    /**
     * The time at which the price limits were created.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", upperPriceLimit=").append(upperPriceLimit());
        builder.append(", lowerPriceLimit=").append(lowerPriceLimit());
        builder.append(", transactionTime=").append(transactionTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
