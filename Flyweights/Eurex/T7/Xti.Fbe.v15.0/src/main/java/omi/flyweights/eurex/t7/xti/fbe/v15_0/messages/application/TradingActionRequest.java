package omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.OrderDeletionInstruction;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.PartyActionType;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitPlatform;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.TextView;

/**
 * Represents the TradingActionRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingActionRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Action Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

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
     * Where {@link #riskLimitPlatform()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_PLATFORM_OFFSET = 18;

    /**
     * Where {@link #orderDeletionInstruction()} starts, from the message's start.
     */
    public static final int ORDER_DELETION_INSTRUCTION_OFFSET = 19;

    /**
     * Where {@link #partyActionType()} starts, from the message's start.
     */
    public static final int PARTY_ACTION_TYPE_OFFSET = 20;

    /**
     * Where {@link #partyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_UNIT_OFFSET = 22;

    /**
     * Where {@link #targetPartyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_EXECUTING_UNIT_OFFSET = 26;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingActionRequest() {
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
     * Risk Limit Platform
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitPlatformRaw()}
     */
    public RiskLimitPlatform riskLimitPlatform() {
        return RiskLimitPlatform.get(riskLimitPlatformRaw());
    }

    /**
     * Risk Limit Platform
     *
     * @return the value as it was sent
     */
    public short riskLimitPlatformRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_PLATFORM_OFFSET) & 0xFF);
    }

    /**
     * Order Deletion Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #orderDeletionInstructionRaw()}
     */
    public OrderDeletionInstruction orderDeletionInstruction() {
        return OrderDeletionInstruction.get(orderDeletionInstructionRaw());
    }

    /**
     * Order Deletion Instruction
     *
     * @return the value as it was sent
     */
    public short orderDeletionInstructionRaw() {
        return (short) (buffer.getByte(offset + ORDER_DELETION_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Party Action Type
     *
     * @return the value, or null when the protocol declares none for {@link #partyActionTypeRaw()}
     */
    public PartyActionType partyActionType() {
        return PartyActionType.get(partyActionTypeRaw());
    }

    /**
     * Party Action Type
     *
     * @return the value as it was sent
     */
    public short partyActionTypeRaw() {
        return (short) (buffer.getByte(offset + PARTY_ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Party Id Executing Unit
     *
     * @return the value
     */
    public long partyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Target Party Id Executing Unit
     *
     * @return the value
     */
    public long targetPartyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        RiskLimitPlatform riskLimitPlatform = riskLimitPlatform();
        if (riskLimitPlatform == null) {
            builder.append(", riskLimitPlatform=").append(riskLimitPlatformRaw());
        }
        else {
            builder.append(", riskLimitPlatform=").append(riskLimitPlatform.name());
        }
        OrderDeletionInstruction orderDeletionInstruction = orderDeletionInstruction();
        if (orderDeletionInstruction == null) {
            builder.append(", orderDeletionInstruction=").append(orderDeletionInstructionRaw());
        }
        else {
            builder.append(", orderDeletionInstruction=").append(orderDeletionInstruction.name());
        }
        PartyActionType partyActionType = partyActionType();
        if (partyActionType == null) {
            builder.append(", partyActionType=").append(partyActionTypeRaw());
        }
        else {
            builder.append(", partyActionType=").append(partyActionType.name());
        }
        builder.append(", partyIdExecutingUnit=").append(partyIdExecutingUnit());
        builder.append(", targetPartyIdExecutingUnit=").append(targetPartyIdExecutingUnit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
