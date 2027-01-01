package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.TextView;

/**
 * Represents the LoggedOutMessage message from the OrdersApi protocol.
 *
 * <p>
 * LoggedOutMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoggedOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logged Out Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * Where {@link #reasonReasonLength()} starts, from the message's start.
     */
    public static final int REASON_REASON_LENGTH_OFFSET = 0;

    /**
     * Where {@link #reasonData()} starts, from the message's start.
     */
    public static final int REASON_DATA_OFFSET = 1;

    private final TextView reasonDataView = new TextView(0, (byte) ' ', false, false);

    private int reasonDataStart;

    private int reasonDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoggedOutMessage() {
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

        at = REASON_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = reasonReasonLength();
        if (count < 0) {
            throw new DecodeException("Logged Out Message states a Reason Data of " + count + " bytes");
        }
        reasonDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        reasonDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Reason Length
     *
     * @return the value
     */
    public short reasonReasonLength() {
        return (short) (buffer.getByte(offset + REASON_REASON_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Reason Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView reasonData() {
        return reasonDataView.wrap(buffer, offset + REASON_DATA_OFFSET, reasonDataEnd - reasonDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reasonReasonLength=").append(reasonReasonLength());
        builder.append(", reasonData=").append(reasonData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
