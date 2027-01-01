package omi.flyweights.eurex.t7.eti.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.ChargeIdDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.FreeText5DisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.LastPxDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.LastQtyDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.LeavesQtyDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PartyDetailStatus;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PartyDetailStatusInformation;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PartyOrderOriginationDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PriceDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.QuoteInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.SideDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Target Parties Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TargetPartiesCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #targetPartyIdExecutingTrader()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET = 0;

    /**
     * Where {@link #sideDisclosureInstruction()} starts, from the entry's start.
     */
    public static final int SIDE_DISCLOSURE_INSTRUCTION_OFFSET = 4;

    /**
     * Where {@link #priceDisclosureInstruction()} starts, from the entry's start.
     */
    public static final int PRICE_DISCLOSURE_INSTRUCTION_OFFSET = 5;

    /**
     * Where {@link #leavesQtyDisclosureInstruction()} starts, from the entry's start.
     */
    public static final int LEAVES_QTY_DISCLOSURE_INSTRUCTION_OFFSET = 6;

    /**
     * Where {@link #lastPxDisclosureInstruction()} starts, from the entry's start.
     */
    public static final int LAST_PX_DISCLOSURE_INSTRUCTION_OFFSET = 7;

    /**
     * Where {@link #lastQtyDisclosureInstruction()} starts, from the entry's start.
     */
    public static final int LAST_QTY_DISCLOSURE_INSTRUCTION_OFFSET = 8;

    /**
     * Where {@link #freeText5DisclosureInstruction()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_5_DISCLOSURE_INSTRUCTION_OFFSET = 9;

    /**
     * Where {@link #partyOrderOriginationDisclosureInstruction()} starts, from the entry's start.
     */
    public static final int PARTY_ORDER_ORIGINATION_DISCLOSURE_INSTRUCTION_OFFSET = 10;

    /**
     * Where {@link #quoteInstruction()} starts, from the entry's start.
     */
    public static final int QUOTE_INSTRUCTION_OFFSET = 11;

    /**
     * Where {@link #chargeIdDisclosureInstruction()} starts, from the entry's start.
     */
    public static final int CHARGE_ID_DISCLOSURE_INSTRUCTION_OFFSET = 12;

    /**
     * Where {@link #targetPartyExecutingFirm()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_EXECUTING_FIRM_OFFSET = 13;

    /**
     * Where {@link #targetPartyExecutingTrader()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_EXECUTING_TRADER_OFFSET = 18;

    /**
     * Where {@link #partyDetailStatus()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_STATUS_OFFSET = 24;

    /**
     * Where {@link #partyDetailStatusInformation()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_STATUS_INFORMATION_OFFSET = 25;

    private final TextView targetPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView targetPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TargetPartiesCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Target Party Id Executing Trader
     *
     * @return the value
     */
    public long targetPartyIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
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
     * Leaves Qty Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #leavesQtyDisclosureInstructionRaw()}
     */
    public LeavesQtyDisclosureInstruction leavesQtyDisclosureInstruction() {
        return LeavesQtyDisclosureInstruction.get(leavesQtyDisclosureInstructionRaw());
    }

    /**
     * Leaves Qty Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short leavesQtyDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + LEAVES_QTY_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Last Px Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #lastPxDisclosureInstructionRaw()}
     */
    public LastPxDisclosureInstruction lastPxDisclosureInstruction() {
        return LastPxDisclosureInstruction.get(lastPxDisclosureInstructionRaw());
    }

    /**
     * Last Px Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short lastPxDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + LAST_PX_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Last Qty Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #lastQtyDisclosureInstructionRaw()}
     */
    public LastQtyDisclosureInstruction lastQtyDisclosureInstruction() {
        return LastQtyDisclosureInstruction.get(lastQtyDisclosureInstructionRaw());
    }

    /**
     * Last Qty Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short lastQtyDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + LAST_QTY_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Free Text 5 Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #freeText5DisclosureInstructionRaw()}
     */
    public FreeText5DisclosureInstruction freeText5DisclosureInstruction() {
        return FreeText5DisclosureInstruction.get(freeText5DisclosureInstructionRaw());
    }

    /**
     * Free Text 5 Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short freeText5DisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + FREE_TEXT_5_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Party Order Origination Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #partyOrderOriginationDisclosureInstructionRaw()}
     */
    public PartyOrderOriginationDisclosureInstruction partyOrderOriginationDisclosureInstruction() {
        return PartyOrderOriginationDisclosureInstruction.get(partyOrderOriginationDisclosureInstructionRaw());
    }

    /**
     * Party Order Origination Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short partyOrderOriginationDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + PARTY_ORDER_ORIGINATION_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Quote Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #quoteInstructionRaw()}
     */
    public QuoteInstruction quoteInstruction() {
        return QuoteInstruction.get(quoteInstructionRaw());
    }

    /**
     * Quote Instruction
     *
     * @return the value as it was sent
     */
    public short quoteInstructionRaw() {
        return (short) (buffer.getByte(offset + QUOTE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Charge Id Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #chargeIdDisclosureInstructionRaw()}
     */
    public ChargeIdDisclosureInstruction chargeIdDisclosureInstruction() {
        return ChargeIdDisclosureInstruction.get(chargeIdDisclosureInstructionRaw());
    }

    /**
     * Charge Id Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short chargeIdDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + CHARGE_ID_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Target Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyExecutingFirm() {
        return targetPartyExecutingFirmView.wrap(buffer, offset + TARGET_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Target Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TARGET_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Target Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyExecutingTrader() {
        return targetPartyExecutingTraderView.wrap(buffer, offset + TARGET_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Target Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + TARGET_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Detail Status
     *
     * @return the value, or null when the protocol declares none for {@link #partyDetailStatusRaw()}
     */
    public PartyDetailStatus partyDetailStatus() {
        return PartyDetailStatus.get(partyDetailStatusRaw());
    }

    /**
     * Party Detail Status
     *
     * @return the value as it was sent
     */
    public short partyDetailStatusRaw() {
        return (short) (buffer.getByte(offset + PARTY_DETAIL_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Party Detail Status Information
     *
     * @return the value, or null when the protocol declares none for {@link #partyDetailStatusInformationRaw()}
     */
    public PartyDetailStatusInformation partyDetailStatusInformation() {
        return PartyDetailStatusInformation.get(partyDetailStatusInformationRaw());
    }

    /**
     * Party Detail Status Information
     *
     * @return the value as it was sent
     */
    public short partyDetailStatusInformationRaw() {
        return (short) (buffer.getByte(offset + PARTY_DETAIL_STATUS_INFORMATION_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("targetPartyIdExecutingTrader=").append(targetPartyIdExecutingTrader());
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
        LeavesQtyDisclosureInstruction leavesQtyDisclosureInstruction = leavesQtyDisclosureInstruction();
        if (leavesQtyDisclosureInstruction == null) {
            builder.append(", leavesQtyDisclosureInstruction=").append(leavesQtyDisclosureInstructionRaw());
        }
        else {
            builder.append(", leavesQtyDisclosureInstruction=").append(leavesQtyDisclosureInstruction.name());
        }
        LastPxDisclosureInstruction lastPxDisclosureInstruction = lastPxDisclosureInstruction();
        if (lastPxDisclosureInstruction == null) {
            builder.append(", lastPxDisclosureInstruction=").append(lastPxDisclosureInstructionRaw());
        }
        else {
            builder.append(", lastPxDisclosureInstruction=").append(lastPxDisclosureInstruction.name());
        }
        LastQtyDisclosureInstruction lastQtyDisclosureInstruction = lastQtyDisclosureInstruction();
        if (lastQtyDisclosureInstruction == null) {
            builder.append(", lastQtyDisclosureInstruction=").append(lastQtyDisclosureInstructionRaw());
        }
        else {
            builder.append(", lastQtyDisclosureInstruction=").append(lastQtyDisclosureInstruction.name());
        }
        FreeText5DisclosureInstruction freeText5DisclosureInstruction = freeText5DisclosureInstruction();
        if (freeText5DisclosureInstruction == null) {
            builder.append(", freeText5DisclosureInstruction=").append(freeText5DisclosureInstructionRaw());
        }
        else {
            builder.append(", freeText5DisclosureInstruction=").append(freeText5DisclosureInstruction.name());
        }
        PartyOrderOriginationDisclosureInstruction partyOrderOriginationDisclosureInstruction = partyOrderOriginationDisclosureInstruction();
        if (partyOrderOriginationDisclosureInstruction == null) {
            builder.append(", partyOrderOriginationDisclosureInstruction=").append(partyOrderOriginationDisclosureInstructionRaw());
        }
        else {
            builder.append(", partyOrderOriginationDisclosureInstruction=").append(partyOrderOriginationDisclosureInstruction.name());
        }
        QuoteInstruction quoteInstruction = quoteInstruction();
        if (quoteInstruction == null) {
            builder.append(", quoteInstruction=").append(quoteInstructionRaw());
        }
        else {
            builder.append(", quoteInstruction=").append(quoteInstruction.name());
        }
        ChargeIdDisclosureInstruction chargeIdDisclosureInstruction = chargeIdDisclosureInstruction();
        if (chargeIdDisclosureInstruction == null) {
            builder.append(", chargeIdDisclosureInstruction=").append(chargeIdDisclosureInstructionRaw());
        }
        else {
            builder.append(", chargeIdDisclosureInstruction=").append(chargeIdDisclosureInstruction.name());
        }
        builder.append(", targetPartyExecutingFirm=").append(targetPartyExecutingFirm());
        builder.append(", targetPartyExecutingTrader=").append(targetPartyExecutingTrader());
        PartyDetailStatus partyDetailStatus = partyDetailStatus();
        if (partyDetailStatus == null) {
            builder.append(", partyDetailStatus=").append(partyDetailStatusRaw());
        }
        else {
            builder.append(", partyDetailStatus=").append(partyDetailStatus.name());
        }
        PartyDetailStatusInformation partyDetailStatusInformation = partyDetailStatusInformation();
        if (partyDetailStatusInformation == null) {
            builder.append(", partyDetailStatusInformation=").append(partyDetailStatusInformationRaw());
        }
        else {
            builder.append(", partyDetailStatusInformation=").append(partyDetailStatusInformation.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
