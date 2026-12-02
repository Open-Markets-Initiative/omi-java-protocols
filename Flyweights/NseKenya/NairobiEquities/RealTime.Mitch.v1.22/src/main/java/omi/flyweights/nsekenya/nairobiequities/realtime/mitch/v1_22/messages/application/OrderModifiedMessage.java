package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.SettlementType;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;

/**
 * Represents the OrderModifiedMessage message from the RealTime protocol.
 *
 * <p>
 * Indicates that the displayed quantity or price of a displayed order has been updated, and whether the order has retained or lost its time priority.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifiedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modified Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #newQuantity()} starts, from the message's start.
     */
    public static final int NEW_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #newPrice()} starts, from the message's start.
     */
    public static final int NEW_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #newPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_PRICE_DECIMALS = 4;

    /**
     * Where {@link #orderModifiedFlags()} starts, from the message's start.
     */
    public static final int ORDER_MODIFIED_FLAGS_OFFSET = 20;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 21;

    /**
     * Where {@link #interestRate()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_OFFSET = 22;

    /**
     * The decimal places of {@link #interestRate()}: its raw integer is the value times ten to this power.
     */
    public static final int INTEREST_RATE_DECIMALS = 4;

    /**
     * Where {@link #term()} starts, from the message's start.
     */
    public static final int TERM_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifiedMessage() {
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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * New displayed quantity of the order.
     *
     * @return the value
     */
    public long newQuantity() {
        return Codec.getIntLE(buffer, offset + NEW_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * New limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of NEW_PRICE_DECIMALS
     */
    public int newPrice() {
        return Codec.getIntLE(buffer, offset + NEW_PRICE_OFFSET);
    }

    /**
     * Flags of the Order Modified message, which the document labels Flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderModifiedFlags() {
        return buffer.getByte(offset + ORDER_MODIFIED_FLAGS_OFFSET);
    }

    /**
     * Whether the order retained its time priority
     *
     * @return bit 0 of {@link #orderModifiedFlags()}
     */
    public boolean orderModifiedFlagsPriorityFlag() {
        return (orderModifiedFlags() & 1L) != 0L;
    }

    /**
     * Not defined
     *
     * @return bits 1 through 7 of {@link #orderModifiedFlags()}
     */
    public int orderModifiedFlagsReserved() {
        return (int) ((orderModifiedFlags() >>> 1) & 0x7FL);
    }

    /**
     * Type of settlement. Only valid when Order Book is Block Trade (4).
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Type of settlement. Only valid when Order Book is Block Trade (4).
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Gives the interest rate for a Repo order. Only valid when Order Book is Block Trade (4).
     *
     * @return the raw integer, the value times ten to the power of INTEREST_RATE_DECIMALS
     */
    public int interestRate() {
        return Codec.getIntLE(buffer, offset + INTEREST_RATE_OFFSET);
    }

    /**
     * Gives the term of settlement of the 2nd leg of the Repo. Only valid when Order Book is Block Trade (4).
     *
     * @return the value
     */
    public short term() {
        return (short) (buffer.getByte(offset + TERM_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", newQuantity=").append(newQuantity());
        builder.append(", newPrice=").append(newPrice());
        builder.append(", orderModifiedFlags=").append(orderModifiedFlags());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", interestRate=").append(interestRate());
        builder.append(", term=").append(term());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
