package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums.MassQuoteRejectReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.TextView;

/**
 * Represents the MassQuoteRejectMessage message from the OrdersApi protocol.
 *
 * <p>
 * MassQuoteRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 42;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 16;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 24;

    /**
     * Where {@link #mmpGroupId()} starts, from the message's start.
     */
    public static final int MMP_GROUP_ID_OFFSET = 32;

    /**
     * Where {@link #massQuoteRejectReason()} starts, from the message's start.
     */
    public static final int MASS_QUOTE_REJECT_REASON_OFFSET = 40;

    /**
     * Where {@link #detailsDetailsLength()} starts, from the message's start.
     */
    public static final int DETAILS_DETAILS_LENGTH_OFFSET = 41;

    /**
     * Where {@link #detailsData()} starts, from the message's start.
     */
    public static final int DETAILS_DATA_OFFSET = 42;

    private final TextView detailsDataView = new TextView(0, (byte) ' ', false, false);

    private int detailsDataStart;

    private int detailsDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteRejectMessage() {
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
            throw new DecodeException("Mass Quote Reject Message states a Details Data of " + count + " bytes");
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
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * execId
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * quoteId
     *
     * @return the value
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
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
     * mmpGroupId
     *
     * @return the value
     */
    public long mmpGroupId() {
        return Codec.getLongLE(buffer, offset + MMP_GROUP_ID_OFFSET);
    }

    /**
     * reason
     *
     * @return the value, or null when the protocol declares none for {@link #massQuoteRejectReasonRaw()}
     */
    public MassQuoteRejectReason massQuoteRejectReason() {
        return MassQuoteRejectReason.get(massQuoteRejectReasonRaw());
    }

    /**
     * reason
     *
     * @return the value as it was sent
     */
    public byte massQuoteRejectReasonRaw() {
        return buffer.getByte(offset + MASS_QUOTE_REJECT_REASON_OFFSET);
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
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", quoteId=").append(quoteId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", mmpGroupId=").append(mmpGroupId());
        MassQuoteRejectReason massQuoteRejectReason = massQuoteRejectReason();
        if (massQuoteRejectReason == null) {
            builder.append(", massQuoteRejectReason=").append(massQuoteRejectReasonRaw());
        }
        else {
            builder.append(", massQuoteRejectReason=").append(massQuoteRejectReason.name());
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
