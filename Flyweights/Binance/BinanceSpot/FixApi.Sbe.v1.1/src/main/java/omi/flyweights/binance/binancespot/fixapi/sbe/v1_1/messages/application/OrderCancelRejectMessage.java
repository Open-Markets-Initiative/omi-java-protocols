package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.CancelRestrictions;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.CxlRejResponseTo;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the OrderCancelRejectMessage message from the FixApi protocol.
 *
 * <p>
 * OrderCancelRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 28;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #listId()} starts, from the message's start.
     */
    public static final int LIST_ID_OFFSET = 8;

    /**
     * Where {@link #cancelRestrictions()} starts, from the message's start.
     */
    public static final int CANCEL_RESTRICTIONS_OFFSET = 16;

    /**
     * Where {@link #cxlRejResponseTo()} starts, from the message's start.
     */
    public static final int CXL_REJ_RESPONSE_TO_OFFSET = 17;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 18;

    /**
     * Where {@link #clOrdIdClOrdIdLength()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_CL_ORD_ID_LENGTH_OFFSET = 22;

    /**
     * Where {@link #clOrdIdData()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_DATA_OFFSET = 23;

    private final TextView clOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView origClOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView origClListIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView errorTextDataView = new TextView(0, (byte) ' ', false, false);

    private int clOrdIdDataStart;

    private int clOrdIdDataEnd;

    private int origClOrdIdDataStart;

    private int origClOrdIdDataEnd;

    private int origClListIdDataStart;

    private int origClListIdDataEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    private int errorTextDataStart;

    private int errorTextDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRejectMessage() {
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
            throw new DecodeException("Order Cancel Reject Message states a Cl Ord Id Data of " + count + " bytes");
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
            throw new DecodeException("Order Cancel Reject Message states a Orig Cl Ord Id Data of " + count + " bytes");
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
        count = origClListIdOrigClListIdLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Reject Message states a Orig Cl List Id Data of " + count + " bytes");
        }
        origClListIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        origClListIdDataEnd = (int) at;

        at = origClListIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Reject Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        at = symbolDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = errorTextErrorTextLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Reject Message states a Error Text Data of " + count + " bytes");
        }
        errorTextDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        errorTextDataEnd = (int) at;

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
     * ListID
     *
     * @return the value
     */
    public long listId() {
        return Codec.getLongLE(buffer, offset + LIST_ID_OFFSET);
    }

    /**
     * CancelRestrictions
     *
     * @return the value, or null when the protocol declares none for {@link #cancelRestrictionsRaw()}
     */
    public CancelRestrictions cancelRestrictions() {
        return CancelRestrictions.get(cancelRestrictionsRaw());
    }

    /**
     * CancelRestrictions
     *
     * @return the value as it was sent
     */
    public short cancelRestrictionsRaw() {
        return (short) (buffer.getByte(offset + CANCEL_RESTRICTIONS_OFFSET) & 0xFF);
    }

    /**
     * CxlRejResponseTo
     *
     * @return the value, or null when the protocol declares none for {@link #cxlRejResponseToRaw()}
     */
    public CxlRejResponseTo cxlRejResponseTo() {
        return CxlRejResponseTo.get(cxlRejResponseToRaw());
    }

    /**
     * CxlRejResponseTo
     *
     * @return the value as it was sent
     */
    public char cxlRejResponseToRaw() {
        return (char) (buffer.getByte(offset + CXL_REJ_RESPONSE_TO_OFFSET) & 0xFF);
    }

    /**
     * ErrorCode
     *
     * @return the value
     */
    public int errorCode() {
        return Codec.getIntLE(buffer, offset + ERROR_CODE_OFFSET);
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
     * Orig Cl List Id Length
     *
     * @return the value
     */
    public short origClListIdOrigClListIdLength() {
        return (short) (buffer.getByte(offset + offsetOfOrigClListIdOrigClListIdLength()) & 0xFF);
    }

    private int offsetOfOrigClListIdOrigClListIdLength() {
        return origClOrdIdDataEnd;
    }

    /**
     * Orig Cl List Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView origClListIdData() {
        return origClListIdDataView.wrap(buffer, offset + offsetOfOrigClListIdData(), origClListIdDataEnd - origClListIdDataStart);
    }

    private int offsetOfOrigClListIdData() {
        return origClOrdIdDataEnd + 1;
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
        return origClListIdDataEnd;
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
        return origClListIdDataEnd + 1;
    }

    /**
     * Error Text Length
     *
     * @return the value
     */
    public int errorTextErrorTextLength() {
        return Codec.getShortLE(buffer, offset + offsetOfErrorTextErrorTextLength()) & 0xFFFF;
    }

    private int offsetOfErrorTextErrorTextLength() {
        return symbolDataEnd;
    }

    /**
     * Error Text Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView errorTextData() {
        return errorTextDataView.wrap(buffer, offset + offsetOfErrorTextData(), errorTextDataEnd - errorTextDataStart);
    }

    private int offsetOfErrorTextData() {
        return symbolDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", listId=").append(listId());
        CancelRestrictions cancelRestrictions = cancelRestrictions();
        if (cancelRestrictions == null) {
            builder.append(", cancelRestrictions=").append(cancelRestrictionsRaw());
        }
        else {
            builder.append(", cancelRestrictions=").append(cancelRestrictions.name());
        }
        CxlRejResponseTo cxlRejResponseTo = cxlRejResponseTo();
        if (cxlRejResponseTo == null) {
            builder.append(", cxlRejResponseTo=").append(cxlRejResponseToRaw());
        }
        else {
            builder.append(", cxlRejResponseTo=").append(cxlRejResponseTo.name());
        }
        builder.append(", errorCode=").append(errorCode());
        builder.append(", clOrdIdClOrdIdLength=").append(clOrdIdClOrdIdLength());
        builder.append(", clOrdIdData=").append(clOrdIdData());
        builder.append(", origClOrdIdOrigClOrdIdLength=").append(origClOrdIdOrigClOrdIdLength());
        builder.append(", origClOrdIdData=").append(origClOrdIdData());
        builder.append(", origClListIdOrigClListIdLength=").append(origClListIdOrigClListIdLength());
        builder.append(", origClListIdData=").append(origClListIdData());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        builder.append(", errorTextErrorTextLength=").append(errorTextErrorTextLength());
        builder.append(", errorTextData=").append(errorTextData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
