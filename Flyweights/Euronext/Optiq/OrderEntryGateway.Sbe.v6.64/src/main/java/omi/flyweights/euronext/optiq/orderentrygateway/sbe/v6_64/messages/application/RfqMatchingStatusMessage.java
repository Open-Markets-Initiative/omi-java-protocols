package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.enums.RecipientType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.enums.Side;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.types.TextView;

/**
 * Represents the RfqMatchingStatusMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * RFQMatchingStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RfqMatchingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rfq Matching Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 12;

    /**
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #oegInFromMeOptional()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 44;

    /**
     * Where {@link #potentialMatchingPx()} starts, from the message's start.
     */
    public static final int POTENTIAL_MATCHING_PX_OFFSET = 52;

    /**
     * Where {@link #potentialMatchingQty()} starts, from the message's start.
     */
    public static final int POTENTIAL_MATCHING_QTY_OFFSET = 60;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 68;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 72;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 73;

    /**
     * Where {@link #numberOfLps()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LPS_OFFSET = 74;

    /**
     * Where {@link #recipientType()} starts, from the message's start.
     */
    public static final int RECIPIENT_TYPE_OFFSET = 75;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RfqMatchingStatusMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTimeOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMeOptional() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OPTIONAL_OFFSET);
    }

    /**
     * oEGOUTToMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * quoteReqID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteReqId() {
        return Codec.getLongLE(buffer, offset + QUOTE_REQ_ID_OFFSET);
    }

    /**
     * potentialMatchingPX
     *
     * @return the value
     */
    public long potentialMatchingPx() {
        return Codec.getLongLE(buffer, offset + POTENTIAL_MATCHING_PX_OFFSET);
    }

    /**
     * potentialMatchingQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long potentialMatchingQty() {
        return Codec.getLongLE(buffer, offset + POTENTIAL_MATCHING_QTY_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * numberOfLPs
     *
     * @return the value
     */
    public short numberOfLps() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LPS_OFFSET) & 0xFF);
    }

    /**
     * recipientType
     *
     * @return the value, or null when the protocol declares none for {@link #recipientTypeRaw()}
     */
    public RecipientType recipientType() {
        return RecipientType.get(recipientTypeRaw());
    }

    /**
     * recipientType
     *
     * @return the value as it was sent
     */
    public short recipientTypeRaw() {
        return (short) (buffer.getByte(offset + RECIPIENT_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", oegInFromMeOptional=").append(oegInFromMeOptional());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", quoteReqId=").append(Long.toUnsignedString(quoteReqId()));
        builder.append(", potentialMatchingPx=").append(potentialMatchingPx());
        builder.append(", potentialMatchingQty=").append(Long.toUnsignedString(potentialMatchingQty()));
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", numberOfLps=").append(numberOfLps());
        RecipientType recipientType = recipientType();
        if (recipientType == null) {
            builder.append(", recipientType=").append(recipientTypeRaw());
        }
        else {
            builder.append(", recipientType=").append(recipientType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
