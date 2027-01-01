package omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.CrossPrioritization;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.CrossRequestType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.CrossType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.OrderQtyDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.PriceDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.PriceValidityCheckType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.SideDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.ValueCheckTypeValue;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.CrossRequestSideGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.CrossRequestSideGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.SideCrossLegGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.SideCrossLegGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.TextView;

/**
 * Represents the EnterClipRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnterClipRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enter Clip Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 82;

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
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 34;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 42;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 46;

    /**
     * Where {@link #crossRequestId()} starts, from the message's start.
     */
    public static final int CROSS_REQUEST_ID_OFFSET = 50;

    /**
     * Where {@link #noSides()} starts, from the message's start.
     */
    public static final int NO_SIDES_OFFSET = 54;

    /**
     * Where {@link #noCrossLegs()} starts, from the message's start.
     */
    public static final int NO_CROSS_LEGS_OFFSET = 55;

    /**
     * Where {@link #crossRequestType()} starts, from the message's start.
     */
    public static final int CROSS_REQUEST_TYPE_OFFSET = 56;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 57;

    /**
     * Where {@link #crossPrioritization()} starts, from the message's start.
     */
    public static final int CROSS_PRIORITIZATION_OFFSET = 58;

    /**
     * Where {@link #sideDisclosureInstruction()} starts, from the message's start.
     */
    public static final int SIDE_DISCLOSURE_INSTRUCTION_OFFSET = 59;

    /**
     * Where {@link #priceDisclosureInstruction()} starts, from the message's start.
     */
    public static final int PRICE_DISCLOSURE_INSTRUCTION_OFFSET = 60;

    /**
     * Where {@link #orderQtyDisclosureInstruction()} starts, from the message's start.
     */
    public static final int ORDER_QTY_DISCLOSURE_INSTRUCTION_OFFSET = 61;

    /**
     * Where {@link #priceValidityCheckType()} starts, from the message's start.
     */
    public static final int PRICE_VALIDITY_CHECK_TYPE_OFFSET = 62;

    /**
     * Where {@link #valueCheckTypeValue()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_VALUE_OFFSET = 63;

    /**
     * Where {@link #rootPartyContraFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_FIRM_OFFSET = 64;

    /**
     * Where {@link #rootPartyContraTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_TRADER_OFFSET = 69;

    /**
     * Where {@link #crossRequestSideGrpComp()} starts, from the message's start.
     */
    public static final int CROSS_REQUEST_SIDE_GRP_COMP_OFFSET = 82;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView rootPartyContraFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyContraTraderView = new TextView(6, (byte) ' ', false, true);

    private final CrossRequestSideGrpCompList crossRequestSideGrpCompList = new CrossRequestSideGrpCompList();

    private final SideCrossLegGrpCompList sideCrossLegGrpCompList = new SideCrossLegGrpCompList();

    private int crossRequestSideGrpCompStart;

    private int crossRequestSideGrpCompCount;

    private int crossRequestSideGrpCompStride;

    private int crossRequestSideGrpCompEnd;

    private int sideCrossLegGrpCompStart;

    private int sideCrossLegGrpCompCount;

    private int sideCrossLegGrpCompStride;

    private int sideCrossLegGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnterClipRequest() {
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

        at = CROSS_REQUEST_SIDE_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noSides();
        stride = CrossRequestSideGrpCompEntry.BYTE_LENGTH;
        crossRequestSideGrpCompStart = (int) at;
        crossRequestSideGrpCompCount = (int) count;
        crossRequestSideGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        crossRequestSideGrpCompEnd = (int) at;

        at = crossRequestSideGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noCrossLegs();
        stride = SideCrossLegGrpCompEntry.BYTE_LENGTH;
        sideCrossLegGrpCompStart = (int) at;
        sideCrossLegGrpCompCount = (int) count;
        sideCrossLegGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        sideCrossLegGrpCompEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Cross Id
     *
     * @return the value
     */
    public int crossId() {
        return Codec.getIntLE(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * Cross Request Id
     *
     * @return the value
     */
    public int crossRequestId() {
        return Codec.getIntLE(buffer, offset + CROSS_REQUEST_ID_OFFSET);
    }

    /**
     * No Sides
     *
     * @return the value
     */
    public short noSides() {
        return (short) (buffer.getByte(offset + NO_SIDES_OFFSET) & 0xFF);
    }

    /**
     * No Cross Legs
     *
     * @return the value
     */
    public short noCrossLegs() {
        return (short) (buffer.getByte(offset + NO_CROSS_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Cross Request Type
     *
     * @return the value, or null when the protocol declares none for {@link #crossRequestTypeRaw()}
     */
    public CrossRequestType crossRequestType() {
        return CrossRequestType.get(crossRequestTypeRaw());
    }

    /**
     * Cross Request Type
     *
     * @return the value as it was sent
     */
    public short crossRequestTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Cross Type
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Cross Type
     *
     * @return the value as it was sent
     */
    public short crossTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Cross Prioritization
     *
     * @return the value, or null when the protocol declares none for {@link #crossPrioritizationRaw()}
     */
    public CrossPrioritization crossPrioritization() {
        return CrossPrioritization.get(crossPrioritizationRaw());
    }

    /**
     * Cross Prioritization
     *
     * @return the value as it was sent
     */
    public short crossPrioritizationRaw() {
        return (short) (buffer.getByte(offset + CROSS_PRIORITIZATION_OFFSET) & 0xFF);
    }

    /**
     * Side Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #sideDisclosureInstructionRaw()}
     */
    public SideDisclosureInstruction sideDisclosureInstruction() {
        return SideDisclosureInstruction.get(sideDisclosureInstructionRaw());
    }

    /**
     * Side Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short sideDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + SIDE_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Price Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #priceDisclosureInstructionRaw()}
     */
    public PriceDisclosureInstruction priceDisclosureInstruction() {
        return PriceDisclosureInstruction.get(priceDisclosureInstructionRaw());
    }

    /**
     * Price Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short priceDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + PRICE_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Order Qty Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #orderQtyDisclosureInstructionRaw()}
     */
    public OrderQtyDisclosureInstruction orderQtyDisclosureInstruction() {
        return OrderQtyDisclosureInstruction.get(orderQtyDisclosureInstructionRaw());
    }

    /**
     * Order Qty Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short orderQtyDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + ORDER_QTY_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Price Validity Check Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceValidityCheckTypeRaw()}
     */
    public PriceValidityCheckType priceValidityCheckType() {
        return PriceValidityCheckType.get(priceValidityCheckTypeRaw());
    }

    /**
     * Price Validity Check Type
     *
     * @return the value as it was sent
     */
    public short priceValidityCheckTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_VALIDITY_CHECK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Value Check Type Value
     *
     * @return the value, or null when the protocol declares none for {@link #valueCheckTypeValueRaw()}
     */
    public ValueCheckTypeValue valueCheckTypeValue() {
        return ValueCheckTypeValue.get(valueCheckTypeValueRaw());
    }

    /**
     * Value Check Type Value
     *
     * @return the value as it was sent
     */
    public short valueCheckTypeValueRaw() {
        return (short) (buffer.getByte(offset + VALUE_CHECK_TYPE_VALUE_OFFSET) & 0xFF);
    }

    /**
     * Root Party Contra Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraFirm() {
        return rootPartyContraFirmView.wrap(buffer, offset + ROOT_PARTY_CONTRA_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyContraFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_CONTRA_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraTrader() {
        return rootPartyContraTraderView.wrap(buffer, offset + ROOT_PARTY_CONTRA_TRADER_OFFSET);
    }

    /**
     * Root Party Contra Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyContraTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_PARTY_CONTRA_TRADER_OFFSET);
    }

    /**
     * Cross Request Side Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSides()} counts
     */
    public CrossRequestSideGrpCompList crossRequestSideGrpComp() {
        return crossRequestSideGrpCompList.wrap(buffer, offset + crossRequestSideGrpCompStart, crossRequestSideGrpCompCount);
    }

    /**
     * Side Cross Leg Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noCrossLegs()} counts
     */
    public SideCrossLegGrpCompList sideCrossLegGrpComp() {
        return sideCrossLegGrpCompList.wrap(buffer, offset + sideCrossLegGrpCompStart, sideCrossLegGrpCompCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", securityId=").append(securityId());
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", crossId=").append(crossId());
        builder.append(", crossRequestId=").append(crossRequestId());
        builder.append(", noSides=").append(noSides());
        builder.append(", noCrossLegs=").append(noCrossLegs());
        CrossRequestType crossRequestType = crossRequestType();
        if (crossRequestType == null) {
            builder.append(", crossRequestType=").append(crossRequestTypeRaw());
        }
        else {
            builder.append(", crossRequestType=").append(crossRequestType.name());
        }
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        CrossPrioritization crossPrioritization = crossPrioritization();
        if (crossPrioritization == null) {
            builder.append(", crossPrioritization=").append(crossPrioritizationRaw());
        }
        else {
            builder.append(", crossPrioritization=").append(crossPrioritization.name());
        }
        SideDisclosureInstruction sideDisclosureInstruction = sideDisclosureInstruction();
        if (sideDisclosureInstruction == null) {
            builder.append(", sideDisclosureInstruction=").append(sideDisclosureInstructionRaw());
        }
        else {
            builder.append(", sideDisclosureInstruction=").append(sideDisclosureInstruction.name());
        }
        PriceDisclosureInstruction priceDisclosureInstruction = priceDisclosureInstruction();
        if (priceDisclosureInstruction == null) {
            builder.append(", priceDisclosureInstruction=").append(priceDisclosureInstructionRaw());
        }
        else {
            builder.append(", priceDisclosureInstruction=").append(priceDisclosureInstruction.name());
        }
        OrderQtyDisclosureInstruction orderQtyDisclosureInstruction = orderQtyDisclosureInstruction();
        if (orderQtyDisclosureInstruction == null) {
            builder.append(", orderQtyDisclosureInstruction=").append(orderQtyDisclosureInstructionRaw());
        }
        else {
            builder.append(", orderQtyDisclosureInstruction=").append(orderQtyDisclosureInstruction.name());
        }
        PriceValidityCheckType priceValidityCheckType = priceValidityCheckType();
        if (priceValidityCheckType == null) {
            builder.append(", priceValidityCheckType=").append(priceValidityCheckTypeRaw());
        }
        else {
            builder.append(", priceValidityCheckType=").append(priceValidityCheckType.name());
        }
        ValueCheckTypeValue valueCheckTypeValue = valueCheckTypeValue();
        if (valueCheckTypeValue == null) {
            builder.append(", valueCheckTypeValue=").append(valueCheckTypeValueRaw());
        }
        else {
            builder.append(", valueCheckTypeValue=").append(valueCheckTypeValue.name());
        }
        builder.append(", rootPartyContraFirm=").append(rootPartyContraFirm());
        builder.append(", rootPartyContraTrader=").append(rootPartyContraTrader());
        builder.append(", crossRequestSideGrpComp=[");
        CrossRequestSideGrpCompList entries = crossRequestSideGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", sideCrossLegGrpComp=[");
        SideCrossLegGrpCompList entries1 = sideCrossLegGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
