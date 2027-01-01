package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Trd Reg Publications Group.
 *
 * <p>
 * Number of regulatory publication rules in repeating group. Should always be set to 1 if being used otherwise set to 0
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TrdRegPublicationsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #trdRegPublicationType()} starts, from the entry's start.
     */
    public static final int TRD_REG_PUBLICATION_TYPE_OFFSET = 0;

    /**
     * Where {@link #trdRegPublicationReason()} starts, from the entry's start.
     */
    public static final int TRD_REG_PUBLICATION_REASON_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TrdRegPublicationsGroupEntry() {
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
     * Specifies the type of regulatory trade publication. Additional reasons for the publication type will be specified in TrdRegPublicationReason (2670). 2=Exempt from Publication. There are allowable exemptions for the post-trade publication of trade transactions
     *
     * @return the value
     */
    public short trdRegPublicationType() {
        return (short) (buffer.getByte(offset + TRD_REG_PUBLICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Additional reason for trade publication type specified in TrdRegPublicationType (2669). Reasons may be specific to regulatory trade publication rules. 12=Exempted due to European System of Central Banks (ESCB) policy transaction
     *
     * @return the value
     */
    public short trdRegPublicationReason() {
        return (short) (buffer.getByte(offset + TRD_REG_PUBLICATION_REASON_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("trdRegPublicationType=").append(trdRegPublicationType());
        builder.append(", trdRegPublicationReason=").append(trdRegPublicationReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
