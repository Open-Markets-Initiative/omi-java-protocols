package omi.flyweights.txse.txseequities.feed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Message;

/**
 * Represents the ExecuteOrderWithPriceMessage message from the Feed protocol.
 *
 * <p>
 * Indicates that an order displayed on the TXSE book has executed in part or in full at this specified price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecuteOrderWithPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execute Order With Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #qty()} starts, from the message's start.
     */
    public static final int QTY_OFFSET = 18;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 22;

    /**
     * Where {@link #execPrice()} starts, from the message's start.
     */
    public static final int EXEC_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #execPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXEC_PRICE_DECIMALS = 8;

    /**
     * Where {@link #executionBitFields()} starts, from the message's start.
     */
    public static final int EXECUTION_BIT_FIELDS_OFFSET = 38;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecuteOrderWithPriceMessage() {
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
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Order identifier
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public int qty() {
        return Codec.getIntLE(buffer, offset + QTY_OFFSET);
    }

    /**
     * Execution identifier
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Execution price
     *
     * @return the raw integer, the value times ten to the power of EXEC_PRICE_DECIMALS
     */
    public long execPrice() {
        return Codec.getLongLE(buffer, offset + EXEC_PRICE_OFFSET);
    }

    /**
     * Bitfield used in messages that reference executionBitFields.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte executionBitFields() {
        return buffer.getByte(offset + EXECUTION_BIT_FIELDS_OFFSET);
    }

    /**
     * True when this execution belongs to an auction cross. The execId matches the AuctionPrint for the same cross.
     *
     * @return bit 0 of {@link #executionBitFields()}
     */
    public boolean executionBitFieldsIsIncludedInAuctionPrint() {
        return (executionBitFields() & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 1 through 7 of {@link #executionBitFields()}
     */
    public int executionBitFieldsReserved() {
        return (int) ((executionBitFields() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", orderId=").append(orderId());
        builder.append(", qty=").append(qty());
        builder.append(", execId=").append(execId());
        builder.append(", execPrice=").append(execPrice());
        builder.append(", executionBitFields=").append(executionBitFields());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
