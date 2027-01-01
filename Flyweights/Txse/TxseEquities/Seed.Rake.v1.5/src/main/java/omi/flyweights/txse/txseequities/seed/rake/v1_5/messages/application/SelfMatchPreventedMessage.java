package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.LiquidityIndicator;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.SelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;

/**
 * Represents the SelfMatchPreventedMessage message from the Seed protocol.
 *
 * <p>
 * Notification that a self-match was detected and prevented according to the order's self-match prevention instructions. The message reports the quantity that would have executed, the quantity that was canceled, and the remaining quantity still active on the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SelfMatchPreventedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Self Match Prevented Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #execPrice()} starts, from the message's start.
     */
    public static final int EXEC_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #execPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXEC_PRICE_DECIMALS = 8;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 32;

    /**
     * Where {@link #execQty()} starts, from the message's start.
     */
    public static final int EXEC_QTY_OFFSET = 40;

    /**
     * Where {@link #canceledQty()} starts, from the message's start.
     */
    public static final int CANCELED_QTY_OFFSET = 44;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 48;

    /**
     * Where {@link #liquidityIndicator()} starts, from the message's start.
     */
    public static final int LIQUIDITY_INDICATOR_OFFSET = 52;

    /**
     * Where {@link #selfMatchInstruction()} starts, from the message's start.
     */
    public static final int SELF_MATCH_INSTRUCTION_OFFSET = 53;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SelfMatchPreventedMessage() {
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
     * Transaction time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Exchange-assigned order identifier.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Client-specified order identifier that must increase with each new order.
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * The price at which these shares were executed.
     *
     * @return the raw integer, the value times ten to the power of EXEC_PRICE_DECIMALS
     */
    public long execPrice() {
        return Codec.getLongLE(buffer, offset + EXEC_PRICE_OFFSET);
    }

    /**
     * Execution identifier.
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Number of shares that were executed.
     *
     * @return the value
     */
    public int execQty() {
        return Codec.getIntLE(buffer, offset + EXEC_QTY_OFFSET);
    }

    /**
     * The quantity that was decremented or canceled from this order as a result of the self-match prevention instruction.
     *
     * @return the value
     */
    public int canceledQty() {
        return Codec.getIntLE(buffer, offset + CANCELED_QTY_OFFSET);
    }

    /**
     * Number of shares that were still available to execute after the modify.
     *
     * @return the value
     */
    public int leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * Enum LiquidityIndicator.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityIndicatorRaw()}
     */
    public LiquidityIndicator liquidityIndicator() {
        return LiquidityIndicator.get(liquidityIndicatorRaw());
    }

    /**
     * Enum LiquidityIndicator.
     *
     * @return the value as it was sent
     */
    public byte liquidityIndicatorRaw() {
        return buffer.getByte(offset + LIQUIDITY_INDICATOR_OFFSET);
    }

    /**
     * Enum SelfMatchInstruction. The aggressing order's self-match prevention instruction, echoed on both sides' notifications.
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchInstructionRaw()}
     */
    public SelfMatchInstruction selfMatchInstruction() {
        return SelfMatchInstruction.get(selfMatchInstructionRaw());
    }

    /**
     * Enum SelfMatchInstruction. The aggressing order's self-match prevention instruction, echoed on both sides' notifications.
     *
     * @return the value as it was sent
     */
    public byte selfMatchInstructionRaw() {
        return buffer.getByte(offset + SELF_MATCH_INSTRUCTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", orderId=").append(orderId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execPrice=").append(execPrice());
        builder.append(", execId=").append(execId());
        builder.append(", execQty=").append(execQty());
        builder.append(", canceledQty=").append(canceledQty());
        builder.append(", leavesQty=").append(leavesQty());
        LiquidityIndicator liquidityIndicator = liquidityIndicator();
        if (liquidityIndicator == null) {
            builder.append(", liquidityIndicator=").append(liquidityIndicatorRaw());
        }
        else {
            builder.append(", liquidityIndicator=").append(liquidityIndicator.name());
        }
        SelfMatchInstruction selfMatchInstruction = selfMatchInstruction();
        if (selfMatchInstruction == null) {
            builder.append(", selfMatchInstruction=").append(selfMatchInstructionRaw());
        }
        else {
            builder.append(", selfMatchInstruction=").append(selfMatchInstruction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
