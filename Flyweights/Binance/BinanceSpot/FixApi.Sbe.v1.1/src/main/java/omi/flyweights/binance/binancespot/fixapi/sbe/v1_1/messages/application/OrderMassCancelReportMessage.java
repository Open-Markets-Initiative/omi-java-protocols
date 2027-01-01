package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.MassCancelRejectReason;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.MassCancelRequestType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.MassCancelResponse;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the OrderMassCancelReportMessage message from the FixApi protocol.
 *
 * <p>
 * OrderMassCancelReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancelReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel Report Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 19;

    /**
     * Where {@link #massCancelRequestType()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_TYPE_OFFSET = 0;

    /**
     * Where {@link #massCancelResponse()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_RESPONSE_OFFSET = 1;

    /**
     * Where {@link #massCancelRejectReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECT_REASON_OFFSET = 2;

    /**
     * Where {@link #totalAffectedOrders()} starts, from the message's start.
     */
    public static final int TOTAL_AFFECTED_ORDERS_OFFSET = 3;

    /**
     * Where {@link #errorCodeOptional()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OPTIONAL_OFFSET = 11;

    /**
     * Where {@link #symbolSymbolLength()} starts, from the message's start.
     */
    public static final int SYMBOL_SYMBOL_LENGTH_OFFSET = 15;

    /**
     * Where {@link #symbolData()} starts, from the message's start.
     */
    public static final int SYMBOL_DATA_OFFSET = 16;

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView clOrdIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView errorTextDataView = new TextView(0, (byte) ' ', false, false);

    private int symbolDataStart;

    private int symbolDataEnd;

    private int clOrdIdDataStart;

    private int clOrdIdDataEnd;

    private int errorTextDataStart;

    private int errorTextDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancelReportMessage() {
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

        at = SYMBOL_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Order Mass Cancel Report Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        at = symbolDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = clOrdIdClOrdIdLength();
        if (count < 0) {
            throw new DecodeException("Order Mass Cancel Report Message states a Cl Ord Id Data of " + count + " bytes");
        }
        clOrdIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clOrdIdDataEnd = (int) at;

        at = clOrdIdDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = errorTextErrorTextLength();
        if (count < 0) {
            throw new DecodeException("Order Mass Cancel Report Message states a Error Text Data of " + count + " bytes");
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
     * MassCancelRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRequestTypeRaw()}
     */
    public MassCancelRequestType massCancelRequestType() {
        return MassCancelRequestType.get(massCancelRequestTypeRaw());
    }

    /**
     * MassCancelRequestType
     *
     * @return the value as it was sent
     */
    public char massCancelRequestTypeRaw() {
        return (char) (buffer.getByte(offset + MASS_CANCEL_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * MassCancelResponse
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelResponseRaw()}
     */
    public MassCancelResponse massCancelResponse() {
        return MassCancelResponse.get(massCancelResponseRaw());
    }

    /**
     * MassCancelResponse
     *
     * @return the value as it was sent
     */
    public char massCancelResponseRaw() {
        return (char) (buffer.getByte(offset + MASS_CANCEL_RESPONSE_OFFSET) & 0xFF);
    }

    /**
     * MassCancelRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRejectReasonRaw()}
     */
    public MassCancelRejectReason massCancelRejectReason() {
        return MassCancelRejectReason.get(massCancelRejectReasonRaw());
    }

    /**
     * MassCancelRejectReason
     *
     * @return the value as it was sent
     */
    public short massCancelRejectReasonRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * TotalAffectedOrders
     *
     * @return the value
     */
    public long totalAffectedOrders() {
        return Codec.getLongLE(buffer, offset + TOTAL_AFFECTED_ORDERS_OFFSET);
    }

    /**
     * ErrorCode
     *
     * @return the value
     */
    public int errorCodeOptional() {
        return Codec.getIntLE(buffer, offset + ERROR_CODE_OPTIONAL_OFFSET);
    }

    /**
     * Symbol Length
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + SYMBOL_SYMBOL_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Symbol Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolData() {
        return symbolDataView.wrap(buffer, offset + SYMBOL_DATA_OFFSET, symbolDataEnd - symbolDataStart);
    }

    /**
     * Cl Ord Id Length
     *
     * @return the value
     */
    public short clOrdIdClOrdIdLength() {
        return (short) (buffer.getByte(offset + offsetOfClOrdIdClOrdIdLength()) & 0xFF);
    }

    private int offsetOfClOrdIdClOrdIdLength() {
        return symbolDataEnd;
    }

    /**
     * Cl Ord Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clOrdIdData() {
        return clOrdIdDataView.wrap(buffer, offset + offsetOfClOrdIdData(), clOrdIdDataEnd - clOrdIdDataStart);
    }

    private int offsetOfClOrdIdData() {
        return symbolDataEnd + 1;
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
        return clOrdIdDataEnd;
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
        return clOrdIdDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MassCancelRequestType massCancelRequestType = massCancelRequestType();
        if (massCancelRequestType == null) {
            builder.append("massCancelRequestType=").append(massCancelRequestTypeRaw());
        }
        else {
            builder.append("massCancelRequestType=").append(massCancelRequestType.name());
        }
        MassCancelResponse massCancelResponse = massCancelResponse();
        if (massCancelResponse == null) {
            builder.append(", massCancelResponse=").append(massCancelResponseRaw());
        }
        else {
            builder.append(", massCancelResponse=").append(massCancelResponse.name());
        }
        MassCancelRejectReason massCancelRejectReason = massCancelRejectReason();
        if (massCancelRejectReason == null) {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReasonRaw());
        }
        else {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReason.name());
        }
        builder.append(", totalAffectedOrders=").append(totalAffectedOrders());
        builder.append(", errorCodeOptional=").append(errorCodeOptional());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        builder.append(", clOrdIdClOrdIdLength=").append(clOrdIdClOrdIdLength());
        builder.append(", clOrdIdData=").append(clOrdIdData());
        builder.append(", errorTextErrorTextLength=").append(errorTextErrorTextLength());
        builder.append(", errorTextData=").append(errorTextData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
