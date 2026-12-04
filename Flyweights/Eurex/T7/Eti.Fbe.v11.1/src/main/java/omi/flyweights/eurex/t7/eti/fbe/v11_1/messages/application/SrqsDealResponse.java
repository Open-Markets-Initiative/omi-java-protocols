package omi.flyweights.eurex.t7.eti.fbe.v11_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v11_1.groups.SrqsQuoteGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.groups.SrqsQuoteGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.TextView;

/**
 * Represents the SrqsDealResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SrqsDealResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Srqs Deal Response";

    /**
     * The least length of the message in bytes, with no Srqs Quote Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 90;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 26;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 34;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 38;

    /**
     * Where {@link #secondaryTradeId()} starts, from the message's start.
     */
    public static final int SECONDARY_TRADE_ID_OFFSET = 42;

    /**
     * Where {@link #noSrqsQuoteGrps()} starts, from the message's start.
     */
    public static final int NO_SRQS_QUOTE_GRPS_OFFSET = 46;

    /**
     * Where {@link #firmTradeId()} starts, from the message's start.
     */
    public static final int FIRM_TRADE_ID_OFFSET = 47;

    /**
     * Where {@link #firmNegotiationId()} starts, from the message's start.
     */
    public static final int FIRM_NEGOTIATION_ID_OFFSET = 67;

    /**
     * Where {@link #srqsQuoteGrpComp()} starts, from the message's start.
     */
    public static final int SRQS_QUOTE_GRP_COMP_OFFSET = 90;

    private final TextView firmTradeIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView firmNegotiationIdView = new TextView(20, (byte) ' ', false, true);

    private final SrqsQuoteGrpCompList srqsQuoteGrpCompList = new SrqsQuoteGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SrqsDealResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Srqs Quote Grp Comp entries as {@link #noSrqsQuoteGrps()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SRQS_QUOTE_GRP_COMP_OFFSET + (long) noSrqsQuoteGrps() * SrqsQuoteGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Negotiation Id
     *
     * @return the value
     */
    public long negotiationId() {
        return Codec.getIntLE(buffer, offset + NEGOTIATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Id
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Secondary Trade Id
     *
     * @return the value
     */
    public long secondaryTradeId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * No Srqs Quote Grps
     *
     * @return the value
     */
    public short noSrqsQuoteGrps() {
        return (short) (buffer.getByte(offset + NO_SRQS_QUOTE_GRPS_OFFSET) & 0xFF);
    }

    /**
     * Firm Trade Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmTradeId() {
        return firmTradeIdView.wrap(buffer, offset + FIRM_TRADE_ID_OFFSET);
    }

    /**
     * Firm Negotiation Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmNegotiationId() {
        return firmNegotiationIdView.wrap(buffer, offset + FIRM_NEGOTIATION_ID_OFFSET);
    }

    /**
     * Srqs Quote Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSrqsQuoteGrps()} counts
     */
    public SrqsQuoteGrpCompList srqsQuoteGrpComp() {
        return srqsQuoteGrpCompList.wrap(buffer, offset + SRQS_QUOTE_GRP_COMP_OFFSET, (int) noSrqsQuoteGrps());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", securityId=").append(securityId());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", secondaryTradeId=").append(secondaryTradeId());
        builder.append(", noSrqsQuoteGrps=").append(noSrqsQuoteGrps());
        builder.append(", firmTradeId=").append(firmTradeId());
        builder.append(", firmNegotiationId=").append(firmNegotiationId());
        builder.append(", srqsQuoteGrpComp=[");
        SrqsQuoteGrpCompList entries = srqsQuoteGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
