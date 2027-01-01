package omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.messages.application;

import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.types.Codec;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.types.Message;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.types.TextView;

/**
 * Represents the TwoSideUpdateExpandedShortMessage message from the ComplexTop protocol.
 *
 * <p>
 * Two Side Update messages provide an updated price and size for both sides of a Complex Instrument ID. One Two Side Update message may reflect one or more updates to the inside book that were processed at the same time, but will only be done so in a way that can be arbitrated between A/B feeds. The Two Side Update Expanded (Short) message is used whenever possible.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TwoSideUpdateExpandedShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Two Side Update Expanded Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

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
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 11;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidQuantityShort()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_SHORT_OFFSET = 13;

    /**
     * Where {@link #bidCustomerQuantityShort()} starts, from the message's start.
     */
    public static final int BID_CUSTOMER_QUANTITY_SHORT_OFFSET = 15;

    /**
     * Where {@link #askPriceShort()} starts, from the message's start.
     */
    public static final int ASK_PRICE_SHORT_OFFSET = 17;

    /**
     * The decimal places of {@link #askPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askQuantityShort()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_SHORT_OFFSET = 19;

    /**
     * Where {@link #askCustomerQuantityShort()} starts, from the message's start.
     */
    public static final int ASK_CUSTOMER_QUANTITY_SHORT_OFFSET = 21;

    private final TextView complexInstrumentIdShortView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TwoSideUpdateExpandedShortMessage() {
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
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public short bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET);
    }

    /**
     * Total number of contracts on the inside bid (customer and non-customer). A zero value denotes there is no bid.
     *
     * @return the value
     */
    public int bidQuantityShort() {
        return Codec.getShortLE(buffer, offset + BID_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of customer contracts on the inside bid. A zero value denotes that there are no customer contracts at the inside price.
     *
     * @return the value
     */
    public int bidCustomerQuantityShort() {
        return Codec.getShortLE(buffer, offset + BID_CUSTOMER_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Ask Price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS
     */
    public short askPriceShort() {
        return Codec.getShortLE(buffer, offset + ASK_PRICE_SHORT_OFFSET);
    }

    /**
     * Total number of contracts on the inside ask (customer and non-customer). A zero value denotes there is no ask.
     *
     * @return the value
     */
    public int askQuantityShort() {
        return Codec.getShortLE(buffer, offset + ASK_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of customer contracts on the inside ask. A zero value denotes that there are no customer contracts at the inside price.
     *
     * @return the value
     */
    public int askCustomerQuantityShort() {
        return Codec.getShortLE(buffer, offset + ASK_CUSTOMER_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdShort=").append(complexInstrumentIdShort());
        builder.append(", bitFields=").append(bitFields());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidQuantityShort=").append(bidQuantityShort());
        builder.append(", bidCustomerQuantityShort=").append(bidCustomerQuantityShort());
        builder.append(", askPriceShort=").append(askPriceShort());
        builder.append(", askQuantityShort=").append(askQuantityShort());
        builder.append(", askCustomerQuantityShort=").append(askCustomerQuantityShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
