package omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.OrderDeletionInstruction;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.PartyActionType;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.RiskLimitPlatform;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Message;

/**
 * Represents the TradingActionRequest message from the Edci protocol.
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
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 2;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 6;

    /**
     * Where {@link #riskLimitPlatform()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_PLATFORM_OFFSET = 10;

    /**
     * Where {@link #orderDeletionInstruction()} starts, from the message's start.
     */
    public static final int ORDER_DELETION_INSTRUCTION_OFFSET = 11;

    /**
     * Where {@link #partyActionType()} starts, from the message's start.
     */
    public static final int PARTY_ACTION_TYPE_OFFSET = 12;

    /**
     * Where {@link #partyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_UNIT_OFFSET = 14;

    /**
     * Where {@link #targetPartyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_EXECUTING_UNIT_OFFSET = 18;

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
        builder.append("msgSeqNum=").append(msgSeqNum());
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
