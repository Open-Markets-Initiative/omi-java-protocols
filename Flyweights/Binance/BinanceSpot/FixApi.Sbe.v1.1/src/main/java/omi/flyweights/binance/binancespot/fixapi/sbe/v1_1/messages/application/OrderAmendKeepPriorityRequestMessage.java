package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the OrderAmendKeepPriorityRequestMessage message from the FixApi protocol.
 *
 * <p>
 * OrderAmendKeepPriorityRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAmendKeepPriorityRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Amend Keep Priority Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #qtyExponent()} starts, from the message's start.
     */
    public static final int QTY_EXPONENT_OFFSET = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 9;

    /**
     * Where {@link #clOrdIdClOrdIdLength()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_CL_ORD_ID_LENGTH_OFFSET = 17;

    /**
     * Where {@link #clOrdIdData()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_DATA_OFFSET = 18;

    private final TextView clOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView origClOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private int clOrdIdDataStart;

    private int clOrdIdDataEnd;

    private int origClOrdIdDataStart;

    private int origClOrdIdDataEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAmendKeepPriorityRequestMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = CL_ORD_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = clOrdIdClOrdIdLength();
        if (count < 0) {
            throw new DecodeException("Order Amend Keep Priority Request Message states a Cl Ord Id Data of " + count + " bytes");
        }
        clOrdIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clOrdIdDataEnd = (int) at;

        at = clOrdIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = origClOrdIdOrigClOrdIdLength();
        if (count < 0) {
            throw new DecodeException("Order Amend Keep Priority Request Message states a Orig Cl Ord Id Data of " + count + " bytes");
        }
        origClOrdIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        origClOrdIdDataEnd = (int) at;

        at = origClOrdIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Order Amend Keep Priority Request Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * OrderID
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * QtyExponent
     *
     * @return the value
     */
    public byte qtyExponent() {
        return buffer.getByte(offset + QTY_EXPONENT_OFFSET);
    }

    /**
     * OrderQty
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Cl Ord Id Length
     *
     * @return the value
     */
    public short clOrdIdClOrdIdLength() {
        return (short) (buffer.getByte(offset + CL_ORD_ID_CL_ORD_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Cl Ord Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clOrdIdData() {
        return clOrdIdDataView.wrap(buffer, offset + CL_ORD_ID_DATA_OFFSET, clOrdIdDataEnd - clOrdIdDataStart);
    }

    /**
     * Orig Cl Ord Id Length
     *
     * @return the value
     */
    public short origClOrdIdOrigClOrdIdLength() {
        return (short) (buffer.getByte(offset + offsetOfOrigClOrdIdOrigClOrdIdLength()) & 0xFF);
    }

    private int offsetOfOrigClOrdIdOrigClOrdIdLength() {
        return clOrdIdDataEnd;
    }

    /**
     * Orig Cl Ord Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView origClOrdIdData() {
        return origClOrdIdDataView.wrap(buffer, offset + offsetOfOrigClOrdIdData(), origClOrdIdDataEnd - origClOrdIdDataStart);
    }

    private int offsetOfOrigClOrdIdData() {
        return clOrdIdDataEnd + 1;
    }

    /**
     * Symbol Length
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + offsetOfSymbolSymbolLength()) & 0xFF);
    }

    private int offsetOfSymbolSymbolLength() {
        return origClOrdIdDataEnd;
    }

    /**
     * Symbol Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolData() {
        return symbolDataView.wrap(buffer, offset + offsetOfSymbolData(), symbolDataEnd - symbolDataStart);
    }

    private int offsetOfSymbolData() {
        return origClOrdIdDataEnd + 1;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", qtyExponent=").append(qtyExponent());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", clOrdIdClOrdIdLength=").append(clOrdIdClOrdIdLength());
        builder.append(", clOrdIdData=").append(clOrdIdData());
        builder.append(", origClOrdIdOrigClOrdIdLength=").append(origClOrdIdOrigClOrdIdLength());
        builder.append(", origClOrdIdData=").append(origClOrdIdData());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
