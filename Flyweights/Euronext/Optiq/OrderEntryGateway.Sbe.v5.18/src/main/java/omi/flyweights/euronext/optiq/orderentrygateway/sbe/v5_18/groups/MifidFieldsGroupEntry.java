package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_18.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_18.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_18.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Mifid Fields Group.
 *
 * <p>
 * MiFIDFields
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MifidFieldsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #executionWithinFirmShortCodeOptional()} starts, from the entry's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #clientIdentificationShortcode()} starts, from the entry's start.
     */
    public static final int CLIENT_IDENTIFICATION_SHORTCODE_OFFSET = 4;

    /**
     * Where {@link #mifidIndicatorsOptional()} starts, from the entry's start.
     */
    public static final int MIFID_INDICATORS_OPTIONAL_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MifidFieldsGroupEntry() {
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
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCodeOptional() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OPTIONAL_OFFSET);
    }

    /**
     * clientIdentificationShortcode
     *
     * @return the value
     */
    public int clientIdentificationShortcode() {
        return Codec.getIntLE(buffer, offset + CLIENT_IDENTIFICATION_SHORTCODE_OFFSET);
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mifidIndicatorsOptional() {
        return buffer.getByte(offset + MIFID_INDICATORS_OPTIONAL_OFFSET);
    }

    /**
     * DEAIndicator
     *
     * @return bit 0 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalDeaIndicator() {
        return (mifidIndicatorsOptional() & 1L) != 0L;
    }

    /**
     * InvestmentAlgoIndicator
     *
     * @return bit 1 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalInvestmentAlgoIndicator() {
        return ((mifidIndicatorsOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * ExecutionAlgoIndicator
     *
     * @return bit 2 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalExecutionAlgoIndicator() {
        return ((mifidIndicatorsOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * CommodityDerivativeIndicator
     *
     * @return bit 3 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalCommodityDerivativeIndicator() {
        return ((mifidIndicatorsOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * DeferralIndicator
     *
     * @return bit 4 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalDeferralIndicator() {
        return ((mifidIndicatorsOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * FRMARAMPLP
     *
     * @return bit 5 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalFrmaramplp() {
        return ((mifidIndicatorsOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 6 through 7 of {@link #mifidIndicatorsOptional()}
     */
    public int mifidIndicatorsOptionalReserved7To() {
        return (int) ((mifidIndicatorsOptional() >>> 6) & 0x3L);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("executionWithinFirmShortCodeOptional=").append(executionWithinFirmShortCodeOptional());
        builder.append(", clientIdentificationShortcode=").append(clientIdentificationShortcode());
        builder.append(", mifidIndicatorsOptional=").append(mifidIndicatorsOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
