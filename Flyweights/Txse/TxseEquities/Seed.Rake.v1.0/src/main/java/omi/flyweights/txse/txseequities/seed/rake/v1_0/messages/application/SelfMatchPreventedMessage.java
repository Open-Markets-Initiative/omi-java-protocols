package omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_0.enums.LiquidityIndicator;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Message;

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
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 52;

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
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SelfMatchPreventedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLiquidityIndicator()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Gets whether {@link #liquidityIndicator()} is on the wire: it is sent while the message's bytes remain.
     *
     * @return whether it is on the wire
     */
    public boolean hasLiquidityIndicator() {
        return end - offset > LIQUIDITY_INDICATOR_OFFSET;
    }

    /**
     * Enum LiquidityIndicator. Added in 0.14.draft; absent in pre-0.14 senders, so it is a length-tolerant trailing field - present only when the frame extends past the preceding fields.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasLiquidityIndicator()} says it is not on the wire
     */
    public LiquidityIndicator liquidityIndicator() {
        return LiquidityIndicator.get(liquidityIndicatorRaw());
    }

    /**
     * Enum LiquidityIndicator. Added in 0.14.draft; absent in pre-0.14 senders, so it is a length-tolerant trailing field - present only when the frame extends past the preceding fields.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLiquidityIndicator()} says it is not on the wire
     */
    public byte liquidityIndicatorRaw() {
        if (!hasLiquidityIndicator()) {
            throw new IllegalStateException("Liquidity Indicator is not on the wire");
        }
        return buffer.getByte(offset + LIQUIDITY_INDICATOR_OFFSET);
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
        if (hasLiquidityIndicator()) {
            LiquidityIndicator liquidityIndicator = liquidityIndicator();
            if (liquidityIndicator == null) {
                builder.append(", liquidityIndicator=").append(liquidityIndicatorRaw());
            }
            else {
                builder.append(", liquidityIndicator=").append(liquidityIndicator.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
