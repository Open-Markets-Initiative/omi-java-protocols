package omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.messages.application;

import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.types.Message;
import omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_54.types.TextView;

/**
 * Represents the TwoSideUpdateExpandedShortMessage message from the MulticastTop protocol.
 *
 * <p>
 * Two Side Update messages provide an updated price and size for both sides of a Symbol. One Two Side Update message may reflect one or more updates to the inside book that were processed at the same time, but will only be done so in a way that can be arbitrated between A/B feeds. The Two Side Update Expanded (Short) message is used whenever possible.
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
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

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

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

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
     * Bid Price.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public int bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Total number of contracts on the inside bid (customer and non-customer). A zero value indicates there is no bid. If Customer bit is set, this will be zero.
     *
     * @return the value
     */
    public int bidQuantityShort() {
        return Codec.getShortLE(buffer, offset + BID_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of customer contracts on the inside bid. A zero value denotes there are no customer contracts at the inside price. If Customer bit is set, this will be the number of customer contracts on the inside bid considering only customer firm quotes. Will always be zero for C2.
     *
     * @return the value
     */
    public int bidCustomerQuantityShort() {
        return Codec.getShortLE(buffer, offset + BID_CUSTOMER_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Ask Price.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS
     */
    public int askPriceShort() {
        return Codec.getShortLE(buffer, offset + ASK_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Total number of contracts on the inside ask (customer and non-customer). A zero value indicates there is no ask. If Customer bit is set, this will be zero.
     *
     * @return the value
     */
    public int askQuantityShort() {
        return Codec.getShortLE(buffer, offset + ASK_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of customer contracts on the inside ask. A zero value denotes there are no customer contracts at the inside price. If Customer bit is set, this will be the number of customer contracts on the inside ask considering only customer firm quotes. Will always be zero for C2.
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
        builder.append(", symbol=").append(symbol());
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
