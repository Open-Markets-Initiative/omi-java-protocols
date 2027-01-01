package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Non Modifiable Short Codes Group.
 *
 * <p>
 * NonModifiableShortCodes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class NonModifiableShortCodesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #originalClientIdShortCode()} starts, from the entry's start.
     */
    public static final int ORIGINAL_CLIENT_ID_SHORT_CODE_OFFSET = 0;

    /**
     * Where {@link #originalExecWFirmShortCode()} starts, from the entry's start.
     */
    public static final int ORIGINAL_EXEC_W_FIRM_SHORT_CODE_OFFSET = 4;

    /**
     * Where {@link #originalInvestDecisWFirmShortCode()} starts, from the entry's start.
     */
    public static final int ORIGINAL_INVEST_DECIS_W_FIRM_SHORT_CODE_OFFSET = 8;

    /**
     * Where {@link #originalNonExecBrokerShortCode()} starts, from the entry's start.
     */
    public static final int ORIGINAL_NON_EXEC_BROKER_SHORT_CODE_OFFSET = 12;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public NonModifiableShortCodesGroupEntry() {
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
     * originalClientIDShortCode
     *
     * @return the value
     */
    public int originalClientIdShortCode() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_CLIENT_ID_SHORT_CODE_OFFSET);
    }

    /**
     * originalExecWFirmShortCode
     *
     * @return the value
     */
    public int originalExecWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_EXEC_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * originalInvestDecisWFirmShortCode
     *
     * @return the value
     */
    public int originalInvestDecisWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_INVEST_DECIS_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * originalNonExecBrokerShortCode
     *
     * @return the value
     */
    public int originalNonExecBrokerShortCode() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_NON_EXEC_BROKER_SHORT_CODE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("originalClientIdShortCode=").append(originalClientIdShortCode());
        builder.append(", originalExecWFirmShortCode=").append(originalExecWFirmShortCode());
        builder.append(", originalInvestDecisWFirmShortCode=").append(originalInvestDecisWFirmShortCode());
        builder.append(", originalNonExecBrokerShortCode=").append(originalNonExecBrokerShortCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
