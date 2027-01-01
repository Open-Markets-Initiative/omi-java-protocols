package omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.messages.application;

import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.enums.Side;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.types.Codec;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.types.Message;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_66.types.TextView;

/**
 * Represents the SingleSideUpdateExpandedLongMessage message from the ComplexTop protocol.
 *
 * <p>
 * Single Side Update messages provide an updated price and size for a single side of a Complex Instrument ID. The Single Side Update Expanded (Long) message is used when the Price cannot be represented by a Binary Short Price or the Quantity cannot be represented by an unsigned 16-bit integer.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideUpdateExpandedLongMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Update Expanded Long Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentIdShort()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_SHORT_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 10;

    /**
     * Where {@link #bitFields()} starts, from the message's start.
     */
    public static final int BIT_FIELDS_OFFSET = 11;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 12;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #quantityLong()} starts, from the message's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 20;

    /**
     * Where {@link #customerQuantityLong()} starts, from the message's start.
     */
    public static final int CUSTOMER_QUANTITY_LONG_OFFSET = 24;

    private final TextView complexInstrumentIdShortView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideUpdateExpandedLongMessage() {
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
     * B = Bid Side, S = Ask Side.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B = Bid Side, S = Ask Side.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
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
     * Price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Total number of contracts on the inside book (customer and non-customer). A zero value denotes there is no Bid/Ask.
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntLE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of customer contracts on the inside book. A zero value denotes that there are no customer contracts at the inside price.
     *
     * @return the value
     */
    public long customerQuantityLong() {
        return Codec.getIntLE(buffer, offset + CUSTOMER_QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdShort=").append(complexInstrumentIdShort());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", bitFields=").append(bitFields());
        builder.append(", priceLong=").append(priceLong());
        builder.append(", quantityLong=").append(quantityLong());
        builder.append(", customerQuantityLong=").append(customerQuantityLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
