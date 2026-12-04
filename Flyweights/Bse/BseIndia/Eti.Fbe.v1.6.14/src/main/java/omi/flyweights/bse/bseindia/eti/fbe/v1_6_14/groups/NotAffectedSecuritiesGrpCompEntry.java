package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;

/**
 * One entry of Not Affected Securities Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class NotAffectedSecuritiesGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #notAffectedSecurityId()} starts, from the entry's start.
     */
    public static final int NOT_AFFECTED_SECURITY_ID_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public NotAffectedSecuritiesGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Not Affected Security Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long notAffectedSecurityId() {
        return Codec.getLongLE(buffer, offset + NOT_AFFECTED_SECURITY_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("notAffectedSecurityId=").append(Long.toUnsignedString(notAffectedSecurityId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
