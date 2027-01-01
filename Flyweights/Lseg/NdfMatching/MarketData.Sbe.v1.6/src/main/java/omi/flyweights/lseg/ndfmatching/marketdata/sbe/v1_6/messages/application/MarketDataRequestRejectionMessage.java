package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.DecodeException;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the MarketDataRequestRejectionMessage message from the MarketData protocol.
 *
 * <p>
 * MarketDataRequestRejectionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataRequestRejectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Request Rejection Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 10;

    /**
     * Where {@link #mdReqId()} starts, from the message's start.
     */
    public static final int MD_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #mdReqRejReasonMdReqRejReasonLength()} starts, from the message's start.
     */
    public static final int MD_REQ_REJ_REASON_MD_REQ_REJ_REASON_LENGTH_OFFSET = 8;

    /**
     * Where {@link #mdReqRejReasonData()} starts, from the message's start.
     */
    public static final int MD_REQ_REJ_REASON_DATA_OFFSET = 10;

    private final TextView mdReqIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView mdReqRejReasonDataView = new TextView(0, (byte) ' ', false, false);

    private int mdReqRejReasonDataStart;

    private int mdReqRejReasonDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataRequestRejectionMessage() {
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

        at = MD_REQ_REJ_REASON_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mdReqRejReasonMdReqRejReasonLength();
        if (count < 0) {
            throw new DecodeException("Market Data Request Rejection Message states a Md Req Rej Reason Data of " + count + " bytes");
        }
        mdReqRejReasonDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mdReqRejReasonDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * MDReqID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdReqId() {
        return mdReqIdView.wrap(buffer, offset + MD_REQ_ID_OFFSET);
    }

    /**
     * MDReqID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mdReqIdRaw() {
        return Codec.getLongBE(buffer, offset + MD_REQ_ID_OFFSET);
    }

    /**
     * Md Req Rej Reason Length
     *
     * @return the value
     */
    public int mdReqRejReasonMdReqRejReasonLength() {
        return Codec.getShortBE(buffer, offset + MD_REQ_REJ_REASON_MD_REQ_REJ_REASON_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Md Req Rej Reason Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView mdReqRejReasonData() {
        return mdReqRejReasonDataView.wrap(buffer, offset + MD_REQ_REJ_REASON_DATA_OFFSET, mdReqRejReasonDataEnd - mdReqRejReasonDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdReqId=").append(mdReqId());
        builder.append(", mdReqRejReasonMdReqRejReasonLength=").append(mdReqRejReasonMdReqRejReasonLength());
        builder.append(", mdReqRejReasonData=").append(mdReqRejReasonData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
