package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Mifid Short Codes Group.
 *
 * <p>
 * MiFIDShortcodes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MifidShortCodesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #investmentDecisionWFirmShortCode()} starts, from the entry's start.
     */
    public static final int INVESTMENT_DECISION_W_FIRM_SHORT_CODE_OFFSET = 0;

    /**
     * Where {@link #nonExecutingBrokerShortCode()} starts, from the entry's start.
     */
    public static final int NON_EXECUTING_BROKER_SHORT_CODE_OFFSET = 4;

    /**
     * Where {@link #clientIdentificationShortcode()} starts, from the entry's start.
     */
    public static final int CLIENT_IDENTIFICATION_SHORTCODE_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MifidShortCodesGroupEntry() {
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
     * investmentDecisionWFirmShortCode
     *
     * @return the value
     */
    public int investmentDecisionWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * nonExecutingBrokerShortCode
     *
     * @return the value
     */
    public int nonExecutingBrokerShortCode() {
        return Codec.getIntLE(buffer, offset + NON_EXECUTING_BROKER_SHORT_CODE_OFFSET);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("investmentDecisionWFirmShortCode=").append(investmentDecisionWFirmShortCode());
        builder.append(", nonExecutingBrokerShortCode=").append(nonExecutingBrokerShortCode());
        builder.append(", clientIdentificationShortcode=").append(clientIdentificationShortcode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
