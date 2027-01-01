package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums.RejectReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.TextView;

/**
 * Represents the RejectMessage message from the OrdersApi protocol.
 *
 * <p>
 * RejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 10;

    /**
     * Where {@link #refSequenceNumber()} starts, from the message's start.
     */
    public static final int REF_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 8;

    /**
     * Where {@link #detailsDetailsLength()} starts, from the message's start.
     */
    public static final int DETAILS_DETAILS_LENGTH_OFFSET = 9;

    /**
     * Where {@link #detailsData()} starts, from the message's start.
     */
    public static final int DETAILS_DATA_OFFSET = 10;

    private final TextView detailsDataView = new TextView(0, (byte) ' ', false, false);

    private int detailsDataStart;

    private int detailsDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectMessage() {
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

        at = DETAILS_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = detailsDetailsLength();
        if (count < 0) {
            throw new DecodeException("Reject Message states a Details Data of " + count + " bytes");
        }
        detailsDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        detailsDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * refSequenceNumber
     *
     * @return the value
     */
    public long refSequenceNumber() {
        return Codec.getLongLE(buffer, offset + REF_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * reason
     *
     * @return the value, or null when the protocol declares none for {@link #rejectReasonRaw()}
     */
    public RejectReason rejectReason() {
        return RejectReason.get(rejectReasonRaw());
    }

    /**
     * reason
     *
     * @return the value as it was sent
     */
    public byte rejectReasonRaw() {
        return buffer.getByte(offset + REJECT_REASON_OFFSET);
    }

    /**
     * Details Length
     *
     * @return the value
     */
    public short detailsDetailsLength() {
        return (short) (buffer.getByte(offset + DETAILS_DETAILS_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Details Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView detailsData() {
        return detailsDataView.wrap(buffer, offset + DETAILS_DATA_OFFSET, detailsDataEnd - detailsDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("refSequenceNumber=").append(refSequenceNumber());
        RejectReason rejectReason = rejectReason();
        if (rejectReason == null) {
            builder.append(", rejectReason=").append(rejectReasonRaw());
        }
        else {
            builder.append(", rejectReason=").append(rejectReason.name());
        }
        builder.append(", detailsDetailsLength=").append(detailsDetailsLength());
        builder.append(", detailsData=").append(detailsData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
