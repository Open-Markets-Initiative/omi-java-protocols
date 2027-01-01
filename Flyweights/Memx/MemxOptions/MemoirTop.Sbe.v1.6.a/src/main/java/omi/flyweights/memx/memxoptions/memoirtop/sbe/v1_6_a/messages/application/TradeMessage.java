package omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application;

import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.enums.Capacity;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.enums.Side;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Codec;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Message;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.TextView;

/**
 * Represents the TradeMessage message from the MemoirTop protocol.
 *
 * <p>
 * TradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #tradeConditions()} starts, from the message's start.
     */
    public static final int TRADE_CONDITIONS_OFFSET = 24;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 25;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 26;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #custQuantity()} starts, from the message's start.
     */
    public static final int CUST_QUANTITY_OFFSET = 38;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 42;

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * TradeID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * TradeConditions bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeConditions() {
        return buffer.getByte(offset + TRADE_CONDITIONS_OFFSET);
    }

    /**
     * IntermarketSweep
     *
     * @return bit 0 of {@link #tradeConditions()}
     */
    public boolean tradeConditionsIntermarketSweep() {
        return (tradeConditions() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #tradeConditions()}
     */
    public int tradeConditionsReserved2To() {
        return (int) ((tradeConditions() >>> 1) & 0x7FL);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * CustQuantity
     *
     * @return the value
     */
    public long custQuantity() {
        return Codec.getIntBE(buffer, offset + CUST_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", tradeConditions=").append(tradeConditions());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", custQuantity=").append(custQuantity());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
