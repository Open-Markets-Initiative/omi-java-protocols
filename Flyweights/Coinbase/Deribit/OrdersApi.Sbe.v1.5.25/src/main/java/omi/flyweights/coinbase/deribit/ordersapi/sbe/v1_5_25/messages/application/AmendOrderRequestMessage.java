package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;

/**
 * Represents the AmendOrderRequestMessage message from the OrdersApi protocol.
 *
 * <p>
 * AmendOrderRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AmendOrderRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Amend Order Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #mantissa()} starts, from the message's start.
     */
    public static final int MANTISSA_OFFSET = 32;

    /**
     * Where {@link #quantityExponent()} starts, from the message's start.
     */
    public static final int QUANTITY_EXPONENT_OFFSET = 40;

    /**
     * Where {@link #mantissaOptional()} starts, from the message's start.
     */
    public static final int MANTISSA_OPTIONAL_OFFSET = 41;

    /**
     * Where {@link #showQtyExponent()} starts, from the message's start.
     */
    public static final int SHOW_QTY_EXPONENT_OFFSET = 49;

    /**
     * Where {@link #flagsReplaceOrderFlags()} starts, from the message's start.
     */
    public static final int FLAGS_REPLACE_ORDER_FLAGS_OFFSET = 50;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AmendOrderRequestMessage() {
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
     * clientOrderId
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long mantissa() {
        return Codec.getLongLE(buffer, offset + MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte quantityExponent() {
        return buffer.getByte(offset + QUANTITY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long mantissaOptional() {
        return Codec.getLongLE(buffer, offset + MANTISSA_OPTIONAL_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte showQtyExponent() {
        return buffer.getByte(offset + SHOW_QTY_EXPONENT_OFFSET);
    }

    /**
     * ReplaceOrderFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short flagsReplaceOrderFlags() {
        return Codec.getShortLE(buffer, offset + FLAGS_REPLACE_ORDER_FLAGS_OFFSET);
    }

    /**
     * 1 unused bit
     *
     * @return bit 0 of {@link #flagsReplaceOrderFlags()}
     */
    public boolean flagsReplaceOrderFlagsUnusedBit() {
        return (flagsReplaceOrderFlags() & 1L) != 0L;
    }

    /**
     * postOnly
     *
     * @return bit 1 of {@link #flagsReplaceOrderFlags()}
     */
    public boolean flagsReplaceOrderFlagsPostOnly() {
        return ((flagsReplaceOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * postOnlyReject
     *
     * @return bit 2 of {@link #flagsReplaceOrderFlags()}
     */
    public boolean flagsReplaceOrderFlagsPostOnlyReject() {
        return ((flagsReplaceOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * 13 reserved bits
     *
     * @return bits 3 through 15 of {@link #flagsReplaceOrderFlags()}
     */
    public int flagsReplaceOrderFlagsReserved4To() {
        return (int) ((flagsReplaceOrderFlags() >>> 3) & 0x1FFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", mantissa=").append(mantissa());
        builder.append(", quantityExponent=").append(quantityExponent());
        builder.append(", mantissaOptional=").append(mantissaOptional());
        builder.append(", showQtyExponent=").append(showQtyExponent());
        builder.append(", flagsReplaceOrderFlags=").append(flagsReplaceOrderFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
