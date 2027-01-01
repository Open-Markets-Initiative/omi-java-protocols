package omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Inst Attrib Group.
 *
 * <p>
 * Number of repeating InstrAttribType entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class InstAttribGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #instAttribValue()} starts, from the entry's start.
     */
    public static final int INST_ATTRIB_VALUE_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public InstAttribGroupEntry() {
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
     * InstAttribValue bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int instAttribValue() {
        return Codec.getIntLE(buffer, offset + INST_ATTRIB_VALUE_OFFSET);
    }

    /**
     * ElectronicMatchEligible
     *
     * @return bit 0 of {@link #instAttribValue()}
     */
    public boolean instAttribValueElectronicMatchEligible() {
        return (instAttribValue() & 1L) != 0L;
    }

    /**
     * OrderCrossEligible
     *
     * @return bit 1 of {@link #instAttribValue()}
     */
    public boolean instAttribValueOrderCrossEligible() {
        return ((instAttribValue() >>> 1) & 1L) != 0L;
    }

    /**
     * BlockTradeEligible
     *
     * @return bit 2 of {@link #instAttribValue()}
     */
    public boolean instAttribValueBlockTradeEligible() {
        return ((instAttribValue() >>> 2) & 1L) != 0L;
    }

    /**
     * EFPEligible
     *
     * @return bit 3 of {@link #instAttribValue()}
     */
    public boolean instAttribValueEfpEligible() {
        return ((instAttribValue() >>> 3) & 1L) != 0L;
    }

    /**
     * EBFEligible
     *
     * @return bit 4 of {@link #instAttribValue()}
     */
    public boolean instAttribValueEbfEligible() {
        return ((instAttribValue() >>> 4) & 1L) != 0L;
    }

    /**
     * EFSEligible
     *
     * @return bit 5 of {@link #instAttribValue()}
     */
    public boolean instAttribValueEfsEligible() {
        return ((instAttribValue() >>> 5) & 1L) != 0L;
    }

    /**
     * EFREligible
     *
     * @return bit 6 of {@link #instAttribValue()}
     */
    public boolean instAttribValueEfrEligible() {
        return ((instAttribValue() >>> 6) & 1L) != 0L;
    }

    /**
     * OTCEligible
     *
     * @return bit 7 of {@link #instAttribValue()}
     */
    public boolean instAttribValueOtcEligible() {
        return ((instAttribValue() >>> 7) & 1L) != 0L;
    }

    /**
     * iLinkIndicativeMassQuotingEligible
     *
     * @return bit 8 of {@link #instAttribValue()}
     */
    public boolean instAttribValueIlinkIndicativeMassQuotingEligible() {
        return ((instAttribValue() >>> 8) & 1L) != 0L;
    }

    /**
     * NegativeStrikeEligible
     *
     * @return bit 9 of {@link #instAttribValue()}
     */
    public boolean instAttribValueNegativeStrikeEligible() {
        return ((instAttribValue() >>> 9) & 1L) != 0L;
    }

    /**
     * NegativePriceOutrightEligible
     *
     * @return bit 10 of {@link #instAttribValue()}
     */
    public boolean instAttribValueNegativePriceOutrightEligible() {
        return ((instAttribValue() >>> 10) & 1L) != 0L;
    }

    /**
     * IsFractional
     *
     * @return bit 11 of {@link #instAttribValue()}
     */
    public boolean instAttribValueIsFractional() {
        return ((instAttribValue() >>> 11) & 1L) != 0L;
    }

    /**
     * VolatilityQuotedOption
     *
     * @return bit 12 of {@link #instAttribValue()}
     */
    public boolean instAttribValueVolatilityQuotedOption() {
        return ((instAttribValue() >>> 12) & 1L) != 0L;
    }

    /**
     * RFQCrossEligible
     *
     * @return bit 13 of {@link #instAttribValue()}
     */
    public boolean instAttribValueRfqCrossEligible() {
        return ((instAttribValue() >>> 13) & 1L) != 0L;
    }

    /**
     * ZeroPriceOutrightEligible
     *
     * @return bit 14 of {@link #instAttribValue()}
     */
    public boolean instAttribValueZeroPriceOutrightEligible() {
        return ((instAttribValue() >>> 14) & 1L) != 0L;
    }

    /**
     * DecayingProductEligibility
     *
     * @return bit 15 of {@link #instAttribValue()}
     */
    public boolean instAttribValueDecayingProductEligibility() {
        return ((instAttribValue() >>> 15) & 1L) != 0L;
    }

    /**
     * VariableProductEligibility
     *
     * @return bit 16 of {@link #instAttribValue()}
     */
    public boolean instAttribValueVariableProductEligibility() {
        return ((instAttribValue() >>> 16) & 1L) != 0L;
    }

    /**
     * DailyProductEligibility
     *
     * @return bit 17 of {@link #instAttribValue()}
     */
    public boolean instAttribValueDailyProductEligibility() {
        return ((instAttribValue() >>> 17) & 1L) != 0L;
    }

    /**
     * GTOrdersEligibility
     *
     * @return bit 18 of {@link #instAttribValue()}
     */
    public boolean instAttribValueGtOrdersEligibility() {
        return ((instAttribValue() >>> 18) & 1L) != 0L;
    }

    /**
     * ImpliedMatchingEligibility
     *
     * @return bit 19 of {@link #instAttribValue()}
     */
    public boolean instAttribValueImpliedMatchingEligibility() {
        return ((instAttribValue() >>> 19) & 1L) != 0L;
    }

    /**
     * TriangulationEligible
     *
     * @return bit 20 of {@link #instAttribValue()}
     */
    public boolean instAttribValueTriangulationEligible() {
        return ((instAttribValue() >>> 20) & 1L) != 0L;
    }

    /**
     * VariableCabEligible
     *
     * @return bit 21 of {@link #instAttribValue()}
     */
    public boolean instAttribValueVariableCabEligible() {
        return ((instAttribValue() >>> 21) & 1L) != 0L;
    }

    /**
     * InvertedBook
     *
     * @return bit 22 of {@link #instAttribValue()}
     */
    public boolean instAttribValueInvertedBook() {
        return ((instAttribValue() >>> 22) & 1L) != 0L;
    }

    /**
     * IsAoNInstrument
     *
     * @return bit 23 of {@link #instAttribValue()}
     */
    public boolean instAttribValueIsAonInstrument() {
        return ((instAttribValue() >>> 23) & 1L) != 0L;
    }

    /**
     * SEFRegulated
     *
     * @return bit 24 of {@link #instAttribValue()}
     */
    public boolean instAttribValueSefRegulated() {
        return ((instAttribValue() >>> 24) & 1L) != 0L;
    }

    /**
     * MTFRegulated
     *
     * @return bit 25 of {@link #instAttribValue()}
     */
    public boolean instAttribValueMtfRegulated() {
        return ((instAttribValue() >>> 25) & 1L) != 0L;
    }

    /**
     * eFIXInstrument
     *
     * @return bit 26 of {@link #instAttribValue()}
     */
    public boolean instAttribValueEfixInstrument() {
        return ((instAttribValue() >>> 26) & 1L) != 0L;
    }

    /**
     * HedgeInstrument
     *
     * @return bit 27 of {@link #instAttribValue()}
     */
    public boolean instAttribValueHedgeInstrument() {
        return ((instAttribValue() >>> 27) & 1L) != 0L;
    }

    /**
     * 4 reserved bits
     *
     * @return bits 28 through 31 of {@link #instAttribValue()}
     */
    public int instAttribValueReserved29To() {
        return (int) ((instAttribValue() >>> 28) & 0xFL);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("instAttribValue=").append(instAttribValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
