package omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.messages.application;

import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.enums.Side;
import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.types.Message;
import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.types.TextView;

/**
 * Represents the SingleSideUpdateExpandedShortMessage message from the MulticastTop protocol.
 *
 * <p>
 * Single Side Update messages provide an updated price and size for a single side of a Symbol. The side is denoted by the Side field. One Single Side Update message may reflect one or more updates to the inside book that were processed at the same time, but will only be done so in a way that can be arbitrated between A/B feeds. The Single Side Update Expanded (Short) message is used whenever possible.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideUpdateExpandedShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Update Expanded Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 10;

    /**
     * Where {@link #bitFields()} starts, from the message's start.
     */
    public static final int BIT_FIELDS_OFFSET = 11;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 12;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #quantityShort()} starts, from the message's start.
     */
    public static final int QUANTITY_SHORT_OFFSET = 14;

    /**
     * Where {@link #customerQuantityShort()} starts, from the message's start.
     */
    public static final int CUSTOMER_QUANTITY_SHORT_OFFSET = 16;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideUpdateExpandedShortMessage() {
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
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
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
     * Bit field used in Single Side Update Expanded and Two Side Update Expanded messages. Bit 3 indicates AON (All or None) price level; Bit 4 (C1 Only) indicates the price level is specifically for firm customer quotes.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bitFields() {
        return buffer.getByte(offset + BIT_FIELDS_OFFSET);
    }

    /**
     * Bits 0-2 Reserved.
     *
     * @return bits 0 through 2 of {@link #bitFields()}
     */
    public int bitFieldsReservedLow() {
        return (int) (bitFields() & 0x7L);
    }

    /**
     * 0 = Price level is a firm quote, 1 = Price Level is AON (All or None).
     *
     * @return bit 3 of {@link #bitFields()}
     */
    public boolean bitFieldsAon() {
        return ((bitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * C1 Only. 0 = Not customer specific, 1 = Price Level is specifically for firm customer quotes.
     *
     * @return bit 4 of {@link #bitFields()}
     */
    public boolean bitFieldsCustomer() {
        return ((bitFields() >>> 4) & 1L) != 0L;
    }

    /**
     * Bits 5-7 Reserved.
     *
     * @return bits 5 through 7 of {@link #bitFields()}
     */
    public int bitFieldsReservedHigh() {
        return (int) ((bitFields() >>> 5) & 0x7L);
    }

    /**
     * Price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public int priceShort() {
        return Codec.getShortLE(buffer, offset + PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Total number of contracts on the inside book (customer and non-customer). If Customer bit is set, this will be zero.
     *
     * @return the value
     */
    public int quantityShort() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of customer contracts on the inside book. A zero value denotes that there are no customer contracts at the inside price. If Customer bit is set, this will be the number of customer contracts on the inside book considering only customer firm quotes. Will always be zero for C2.
     *
     * @return the value
     */
    public int customerQuantityShort() {
        return Codec.getShortLE(buffer, offset + CUSTOMER_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", bitFields=").append(bitFields());
        builder.append(", priceShort=").append(priceShort());
        builder.append(", quantityShort=").append(quantityShort());
        builder.append(", customerQuantityShort=").append(customerQuantityShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
