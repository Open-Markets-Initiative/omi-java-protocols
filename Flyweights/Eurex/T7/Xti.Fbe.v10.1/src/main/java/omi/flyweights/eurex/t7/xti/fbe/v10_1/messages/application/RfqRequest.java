package omi.flyweights.eurex.t7.xti.fbe.v10_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v10_1.enums.RfqPublishIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v10_1.enums.RfqRequesterDisclosureInstruction;
import omi.flyweights.eurex.t7.xti.fbe.v10_1.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v10_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v10_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v10_1.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v10_1.types.TextView;

/**
 * Represents the RfqRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RfqRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rfq Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 18;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 26;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 34;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 42;

    /**
     * Where {@link #rfqPublishIndicator()} starts, from the message's start.
     */
    public static final int RFQ_PUBLISH_INDICATOR_OFFSET = 46;

    /**
     * Where {@link #rfqRequesterDisclosureInstruction()} starts, from the message's start.
     */
    public static final int RFQ_REQUESTER_DISCLOSURE_INSTRUCTION_OFFSET = 47;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 48;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RfqRequest() {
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
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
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
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Order Qty
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_DECIMALS
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Rfq Publish Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #rfqPublishIndicatorRaw()}
     */
    public RfqPublishIndicator rfqPublishIndicator() {
        return RfqPublishIndicator.get(rfqPublishIndicatorRaw());
    }

    /**
     * Rfq Publish Indicator
     *
     * @return the value as it was sent
     */
    public short rfqPublishIndicatorRaw() {
        return (short) (buffer.getByte(offset + RFQ_PUBLISH_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Rfq Requester Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #rfqRequesterDisclosureInstructionRaw()}
     */
    public RfqRequesterDisclosureInstruction rfqRequesterDisclosureInstruction() {
        return RfqRequesterDisclosureInstruction.get(rfqRequesterDisclosureInstructionRaw());
    }

    /**
     * Rfq Requester Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short rfqRequesterDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + RFQ_REQUESTER_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", securityId=").append(securityId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        RfqPublishIndicator rfqPublishIndicator = rfqPublishIndicator();
        if (rfqPublishIndicator == null) {
            builder.append(", rfqPublishIndicator=").append(rfqPublishIndicatorRaw());
        }
        else {
            builder.append(", rfqPublishIndicator=").append(rfqPublishIndicator.name());
        }
        RfqRequesterDisclosureInstruction rfqRequesterDisclosureInstruction = rfqRequesterDisclosureInstruction();
        if (rfqRequesterDisclosureInstruction == null) {
            builder.append(", rfqRequesterDisclosureInstruction=").append(rfqRequesterDisclosureInstructionRaw());
        }
        else {
            builder.append(", rfqRequesterDisclosureInstruction=").append(rfqRequesterDisclosureInstruction.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
