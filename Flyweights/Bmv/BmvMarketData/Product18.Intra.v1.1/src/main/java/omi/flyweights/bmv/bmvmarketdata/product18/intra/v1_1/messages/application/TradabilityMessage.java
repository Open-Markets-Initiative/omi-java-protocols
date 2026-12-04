package omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Message;

/**
 * Represents the TradabilityMessage message from the Product18 protocol.
 *
 * <p>
 * Message sent every half hour during trading session, informing general tradability by instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradabilityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tradability Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #numberOfOperations()} starts, from the message's start.
     */
    public static final int NUMBER_OF_OPERATIONS_OFFSET = 4;

    /**
     * Where {@link #volumeLong()} starts, from the message's start.
     */
    public static final int VOLUME_LONG_OFFSET = 8;

    /**
     * Where {@link #amount()} starts, from the message's start.
     */
    public static final int AMOUNT_OFFSET = 16;

    /**
     * The decimal places of {@link #amount()}: its raw integer is the value times ten to this power.
     */
    public static final int AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #maximum()} starts, from the message's start.
     */
    public static final int MAXIMUM_OFFSET = 32;

    /**
     * The decimal places of {@link #maximum()}: its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_DECIMALS = 8;

    /**
     * Where {@link #minimum()} starts, from the message's start.
     */
    public static final int MINIMUM_OFFSET = 40;

    /**
     * The decimal places of {@link #minimum()}: its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_DECIMALS = 8;

    /**
     * Where {@link #average()} starts, from the message's start.
     */
    public static final int AVERAGE_OFFSET = 48;

    /**
     * The decimal places of {@link #average()}: its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_DECIMALS = 8;

    /**
     * Where {@link #last()} starts, from the message's start.
     */
    public static final int LAST_OFFSET = 56;

    /**
     * The decimal places of {@link #last()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradabilityMessage() {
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
     * Number of operations
     *
     * @return the value
     */
    public int numberOfOperations() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_OPERATIONS_OFFSET);
    }

    /**
     * Traded volume
     *
     * @return the value
     */
    public long volumeLong() {
        return Codec.getLongBE(buffer, offset + VOLUME_LONG_OFFSET);
    }

    /**
     * Amount
     *
     * @return the raw integer, the value times ten to the power of AMOUNT_DECIMALS
     */
    public long amount() {
        return Codec.getLongBE(buffer, offset + AMOUNT_OFFSET);
    }

    /**
     * Opening price
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS
     */
    public long openingPrice() {
        return Codec.getLongBE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * Maximum price
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_DECIMALS
     */
    public long maximum() {
        return Codec.getLongBE(buffer, offset + MAXIMUM_OFFSET);
    }

    /**
     * Minimum price
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_DECIMALS
     */
    public long minimum() {
        return Codec.getLongBE(buffer, offset + MINIMUM_OFFSET);
    }

    /**
     * Average price of the day
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_DECIMALS
     */
    public long average() {
        return Codec.getLongBE(buffer, offset + AVERAGE_OFFSET);
    }

    /**
     * Last time price
     *
     * @return the raw integer, the value times ten to the power of LAST_DECIMALS
     */
    public long last() {
        return Codec.getLongBE(buffer, offset + LAST_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", numberOfOperations=").append(numberOfOperations());
        builder.append(", volumeLong=").append(volumeLong());
        builder.append(", amount=").append(amount());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", maximum=").append(maximum());
        builder.append(", minimum=").append(minimum());
        builder.append(", average=").append(average());
        builder.append(", last=").append(last());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
