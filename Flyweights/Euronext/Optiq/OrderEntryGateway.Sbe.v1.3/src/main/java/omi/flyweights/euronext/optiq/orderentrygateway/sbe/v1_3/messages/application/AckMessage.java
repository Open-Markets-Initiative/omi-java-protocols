package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.AckPhase;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.AckType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.SideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.TextView;

/**
 * Represents the AckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * AckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 125;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTimeOptional()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #oegInFromMember()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_MEMBER_OFFSET = 20;

    /**
     * Where {@link #oegOutTimeToMe()} starts, from the message's start.
     */
    public static final int OEG_OUT_TIME_TO_ME_OFFSET = 28;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 36;

    /**
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 44;

    /**
     * Where {@link #oegInFromMeOptional()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OPTIONAL_OFFSET = 52;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 60;

    /**
     * Where {@link #clientOrderIdOptional()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OPTIONAL_OFFSET = 68;

    /**
     * Where {@link #origClientOrderId()} starts, from the message's start.
     */
    public static final int ORIG_CLIENT_ORDER_ID_OFFSET = 76;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 84;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 88;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 89;

    /**
     * Where {@link #ackType()} starts, from the message's start.
     */
    public static final int ACK_TYPE_OFFSET = 90;

    /**
     * Where {@link #ackPhase()} starts, from the message's start.
     */
    public static final int ACK_PHASE_OFFSET = 91;

    /**
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 92;

    /**
     * Where {@link #orderPriority()} starts, from the message's start.
     */
    public static final int ORDER_PRIORITY_OFFSET = 100;

    /**
     * Where {@link #orderPx()} starts, from the message's start.
     */
    public static final int ORDER_PX_OFFSET = 108;

    /**
     * Where {@link #orderQtyOptional()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 116;

    /**
     * Where {@link #ackQualifiers()} starts, from the message's start.
     */
    public static final int ACK_QUALIFIERS_OFFSET = 124;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AckMessage() {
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
     * sendingTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sendingTimeOptional() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegInFromMember() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_MEMBER_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegOutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TIME_TO_ME_OFFSET);
    }

    /**
     * bookIn
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bookOutTimeOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromME
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegInFromMeOptional() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OPTIONAL_OFFSET);
    }

    /**
     * oEGOUTToMember
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderIdOptional() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * origClientOrderID
     *
     * @return the value
     */
    public long origClientOrderId() {
        return Codec.getLongLE(buffer, offset + ORIG_CLIENT_ORDER_ID_OFFSET);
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
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideOptionalRaw() {
        return (short) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * ackType
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * ackType
     *
     * @return the value as it was sent
     */
    public short ackTypeRaw() {
        return (short) (buffer.getByte(offset + ACK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ackPhase
     *
     * @return the value, or null when the protocol declares none for {@link #ackPhaseRaw()}
     */
    public AckPhase ackPhase() {
        return AckPhase.get(ackPhaseRaw());
    }

    /**
     * ackPhase
     *
     * @return the value as it was sent
     */
    public short ackPhaseRaw() {
        return (short) (buffer.getByte(offset + ACK_PHASE_OFFSET) & 0xFF);
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * orderPriority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderPriority() {
        return Codec.getLongLE(buffer, offset + ORDER_PRIORITY_OFFSET);
    }

    /**
     * orderPx
     *
     * @return the value
     */
    public long orderPx() {
        return Codec.getLongLE(buffer, offset + ORDER_PX_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQtyOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET);
    }

    /**
     * AckQualifiers_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte ackQualifiers() {
        return buffer.getByte(offset + ACK_QUALIFIERS_OFFSET);
    }

    /**
     * DarkIndicator
     *
     * @return bit 0 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersDarkIndicator() {
        return (ackQualifiers() & 1L) != 0L;
    }

    /**
     * QueueIndicator
     *
     * @return bit 1 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersQueueIndicator() {
        return ((ackQualifiers() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #ackQualifiers()}
     */
    public int ackQualifiersReserved3To() {
        return (int) ((ackQualifiers() >>> 2) & 0x3FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTimeOptional=").append(Long.toUnsignedString(sendingTimeOptional()));
        builder.append(", oegInFromMember=").append(Long.toUnsignedString(oegInFromMember()));
        builder.append(", oegOutTimeToMe=").append(Long.toUnsignedString(oegOutTimeToMe()));
        builder.append(", bookIn=").append(Long.toUnsignedString(bookIn()));
        builder.append(", bookOutTimeOptional=").append(Long.toUnsignedString(bookOutTimeOptional()));
        builder.append(", oegInFromMeOptional=").append(Long.toUnsignedString(oegInFromMeOptional()));
        builder.append(", oegOutToMemberOptional=").append(Long.toUnsignedString(oegOutToMemberOptional()));
        builder.append(", clientOrderIdOptional=").append(clientOrderIdOptional());
        builder.append(", origClientOrderId=").append(origClientOrderId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        AckPhase ackPhase = ackPhase();
        if (ackPhase == null) {
            builder.append(", ackPhase=").append(ackPhaseRaw());
        }
        else {
            builder.append(", ackPhase=").append(ackPhase.name());
        }
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", orderPriority=").append(Long.toUnsignedString(orderPriority()));
        builder.append(", orderPx=").append(orderPx());
        builder.append(", orderQtyOptional=").append(Long.toUnsignedString(orderQtyOptional()));
        builder.append(", ackQualifiers=").append(ackQualifiers());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
