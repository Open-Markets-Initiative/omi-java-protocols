package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.OrderOrigin;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Rfq Counterparts Group.
 *
 * <p>
 * RFQCounterparts
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RfqCounterpartsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #orderOrigin()} starts, from the entry's start.
     */
    public static final int ORDER_ORIGIN_OFFSET = 0;

    /**
     * Where {@link #orderPrice()} starts, from the entry's start.
     */
    public static final int ORDER_PRICE_OFFSET = 1;

    /**
     * Where {@link #lastTradedQuantity()} starts, from the entry's start.
     */
    public static final int LAST_TRADED_QUANTITY_OFFSET = 9;

    /**
     * Where {@link #darkExecutionInstructionOptional()} starts, from the entry's start.
     */
    public static final int DARK_EXECUTION_INSTRUCTION_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #minimumOrderQuantity()} starts, from the entry's start.
     */
    public static final int MINIMUM_ORDER_QUANTITY_OFFSET = 18;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RfqCounterpartsGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * orderOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #orderOriginRaw()}
     */
    public OrderOrigin orderOrigin() {
        return OrderOrigin.get(orderOriginRaw());
    }

    /**
     * orderOrigin
     *
     * @return the value as it was sent
     */
    public short orderOriginRaw() {
        return (short) (buffer.getByte(offset + ORDER_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * orderPrice
     *
     * @return the value
     */
    public long orderPrice() {
        return Codec.getLongLE(buffer, offset + ORDER_PRICE_OFFSET);
    }

    /**
     * lastTradedQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastTradedQuantity() {
        return Codec.getLongLE(buffer, offset + LAST_TRADED_QUANTITY_OFFSET);
    }

    /**
     * DarkExecutionInstruction_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte darkExecutionInstructionOptional() {
        return buffer.getByte(offset + DARK_EXECUTION_INSTRUCTION_OPTIONAL_OFFSET);
    }

    /**
     * DarkIndicator
     *
     * @return bit 0 of {@link #darkExecutionInstructionOptional()}
     */
    public boolean darkExecutionInstructionOptionalDarkIndicator() {
        return (darkExecutionInstructionOptional() & 1L) != 0L;
    }

    /**
     * DeferredTradeIndicator
     *
     * @return bit 1 of {@link #darkExecutionInstructionOptional()}
     */
    public boolean darkExecutionInstructionOptionalDeferredTradeIndicator() {
        return ((darkExecutionInstructionOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * DisplayedOrderInteraction
     *
     * @return bit 2 of {@link #darkExecutionInstructionOptional()}
     */
    public boolean darkExecutionInstructionOptionalDisplayedOrderInteraction() {
        return ((darkExecutionInstructionOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * SweepOrderIndicator
     *
     * @return bit 3 of {@link #darkExecutionInstructionOptional()}
     */
    public boolean darkExecutionInstructionOptionalSweepOrderIndicator() {
        return ((darkExecutionInstructionOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * MinimumQuantityType
     *
     * @return bit 4 of {@link #darkExecutionInstructionOptional()}
     */
    public boolean darkExecutionInstructionOptionalMinimumQuantityType() {
        return ((darkExecutionInstructionOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * DarkSTPIndicator
     *
     * @return bit 5 of {@link #darkExecutionInstructionOptional()}
     */
    public boolean darkExecutionInstructionOptionalDarkStpIndicator() {
        return ((darkExecutionInstructionOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * DarkPassiveOrderIndicator
     *
     * @return bit 6 of {@link #darkExecutionInstructionOptional()}
     */
    public boolean darkExecutionInstructionOptionalDarkPassiveOrderIndicator() {
        return ((darkExecutionInstructionOptional() >>> 6) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 7 of {@link #darkExecutionInstructionOptional()}
     */
    public boolean darkExecutionInstructionOptionalReserved() {
        return ((darkExecutionInstructionOptional() >>> 7) & 1L) != 0L;
    }

    /**
     * minimumOrderQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minimumOrderQuantity() {
        return Codec.getLongLE(buffer, offset + MINIMUM_ORDER_QUANTITY_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        OrderOrigin orderOrigin = orderOrigin();
        if (orderOrigin == null) {
            builder.append("orderOrigin=").append(orderOriginRaw());
        }
        else {
            builder.append("orderOrigin=").append(orderOrigin.name());
        }
        builder.append(", orderPrice=").append(orderPrice());
        builder.append(", lastTradedQuantity=").append(Long.toUnsignedString(lastTradedQuantity()));
        builder.append(", darkExecutionInstructionOptional=").append(darkExecutionInstructionOptional());
        builder.append(", minimumOrderQuantity=").append(Long.toUnsignedString(minimumOrderQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
