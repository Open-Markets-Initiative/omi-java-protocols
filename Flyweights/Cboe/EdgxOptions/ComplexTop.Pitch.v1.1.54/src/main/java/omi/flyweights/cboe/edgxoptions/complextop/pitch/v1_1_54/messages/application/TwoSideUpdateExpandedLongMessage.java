package omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.messages.application;

import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Codec;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Message;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.TextView;

/**
 * Represents the TwoSideUpdateExpandedLongMessage message from the ComplexTop protocol.
 *
 * <p>
 * Two Side Update messages provide an updated price and size for both sides of a Complex Instrument ID. The Two Side Update Expanded (Long) message is used when the Price cannot be represented by a Binary Short Price or the Quantity cannot be represented by an unsigned 16-bit integer.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TwoSideUpdateExpandedLongMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Two Side Update Expanded Long Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentIdShort()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_SHORT_OFFSET = 4;

    /**
     * Where {@link #bitFields()} starts, from the message's start.
     */
    public static final int BIT_FIELDS_OFFSET = 10;

    /**
     * Where {@link #bidPriceLong()} starts, from the message's start.
     */
    public static final int BID_PRICE_LONG_OFFSET = 11;

    /**
     * The decimal places of {@link #bidPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #bidQuantityLong()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_LONG_OFFSET = 19;

    /**
     * Where {@link #bidCustomerQuantityLong()} starts, from the message's start.
     */
    public static final int BID_CUSTOMER_QUANTITY_LONG_OFFSET = 23;

    /**
     * Where {@link #askPriceLong()} starts, from the message's start.
     */
    public static final int ASK_PRICE_LONG_OFFSET = 27;

    /**
     * The decimal places of {@link #askPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #askQuantityLong()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_LONG_OFFSET = 35;

    /**
     * Where {@link #askCustomerQuantityLong()} starts, from the message's start.
     */
    public static final int ASK_CUSTOMER_QUANTITY_LONG_OFFSET = 39;

    private final TextView complexInstrumentIdShortView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TwoSideUpdateExpandedLongMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentIdShort() {
        return complexInstrumentIdShortView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_SHORT_OFFSET);
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COMPLEX_INSTRUMENT_ID_SHORT_OFFSET);
    }

    /**
     * Reserved bit field used in Single Side Update and Two Side Update messages. All 8 bits are reserved for Complex Multicast TOP.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bitFields() {
        return buffer.getByte(offset + BIT_FIELDS_OFFSET);
    }

    /**
     * Bits 0-7 - Reserved. There are no Bit Fields for Complex Multicast TOP.
     *
     * @return bits 0 through 7 of {@link #bitFields()}
     */
    public int bitFieldsReservedBits() {
        return (int) (bitFields() & 0xFFL);
    }

    /**
     * Bid Price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_LONG_DECIMALS
     */
    public long bidPriceLong() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_LONG_OFFSET);
    }

    /**
     * Total number of contracts on the inside bid (customer and non-customer). A zero value denotes there is no bid.
     *
     * @return the value
     */
    public long bidQuantityLong() {
        return Codec.getIntLE(buffer, offset + BID_QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of customer contracts on the inside bid. A zero value denotes that there are no customer contracts at the inside price.
     *
     * @return the value
     */
    public long bidCustomerQuantityLong() {
        return Codec.getIntLE(buffer, offset + BID_CUSTOMER_QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask Price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_LONG_DECIMALS
     */
    public long askPriceLong() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_LONG_OFFSET);
    }

    /**
     * Total number of contracts on the inside ask (customer and non-customer). A zero value denotes there is no ask.
     *
     * @return the value
     */
    public long askQuantityLong() {
        return Codec.getIntLE(buffer, offset + ASK_QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of customer contracts on the inside ask. A zero value denotes that there are no customer contracts at the inside price.
     *
     * @return the value
     */
    public long askCustomerQuantityLong() {
        return Codec.getIntLE(buffer, offset + ASK_CUSTOMER_QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdShort=").append(complexInstrumentIdShort());
        builder.append(", bitFields=").append(bitFields());
        builder.append(", bidPriceLong=").append(bidPriceLong());
        builder.append(", bidQuantityLong=").append(bidQuantityLong());
        builder.append(", bidCustomerQuantityLong=").append(bidCustomerQuantityLong());
        builder.append(", askPriceLong=").append(askPriceLong());
        builder.append(", askQuantityLong=").append(askQuantityLong());
        builder.append(", askCustomerQuantityLong=").append(askCustomerQuantityLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
