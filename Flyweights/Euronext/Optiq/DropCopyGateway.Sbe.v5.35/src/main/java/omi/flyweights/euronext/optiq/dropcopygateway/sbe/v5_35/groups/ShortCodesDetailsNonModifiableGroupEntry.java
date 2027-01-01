package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.OriginalShortCodeType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.ShortCodeRole;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums.ShortCodeRoleQualifier;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Short Codes Details Non Modifiable Group.
 *
 * <p>
 * ShortCodesDetailsNonModifiable
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ShortCodesDetailsNonModifiableGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 3;

    /**
     * Where {@link #originalShortCodeType()} starts, from the entry's start.
     */
    public static final int ORIGINAL_SHORT_CODE_TYPE_OFFSET = 0;

    /**
     * Where {@link #shortCodeRole()} starts, from the entry's start.
     */
    public static final int SHORT_CODE_ROLE_OFFSET = 1;

    /**
     * Where {@link #shortCodeRoleQualifier()} starts, from the entry's start.
     */
    public static final int SHORT_CODE_ROLE_QUALIFIER_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ShortCodesDetailsNonModifiableGroupEntry() {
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
     * originalShortCodeType
     *
     * @return the value, or null when the protocol declares none for {@link #originalShortCodeTypeRaw()}
     */
    public OriginalShortCodeType originalShortCodeType() {
        return OriginalShortCodeType.get(originalShortCodeTypeRaw());
    }

    /**
     * originalShortCodeType
     *
     * @return the value as it was sent
     */
    public short originalShortCodeTypeRaw() {
        return (short) (buffer.getByte(offset + ORIGINAL_SHORT_CODE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * shortCodeRole
     *
     * @return the value, or null when the protocol declares none for {@link #shortCodeRoleRaw()}
     */
    public ShortCodeRole shortCodeRole() {
        return ShortCodeRole.get(shortCodeRoleRaw());
    }

    /**
     * shortCodeRole
     *
     * @return the value as it was sent
     */
    public short shortCodeRoleRaw() {
        return (short) (buffer.getByte(offset + SHORT_CODE_ROLE_OFFSET) & 0xFF);
    }

    /**
     * shortCodeRoleQualifier
     *
     * @return the value, or null when the protocol declares none for {@link #shortCodeRoleQualifierRaw()}
     */
    public ShortCodeRoleQualifier shortCodeRoleQualifier() {
        return ShortCodeRoleQualifier.get(shortCodeRoleQualifierRaw());
    }

    /**
     * shortCodeRoleQualifier
     *
     * @return the value as it was sent
     */
    public short shortCodeRoleQualifierRaw() {
        return (short) (buffer.getByte(offset + SHORT_CODE_ROLE_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        OriginalShortCodeType originalShortCodeType = originalShortCodeType();
        if (originalShortCodeType == null) {
            builder.append("originalShortCodeType=").append(originalShortCodeTypeRaw());
        }
        else {
            builder.append("originalShortCodeType=").append(originalShortCodeType.name());
        }
        ShortCodeRole shortCodeRole = shortCodeRole();
        if (shortCodeRole == null) {
            builder.append(", shortCodeRole=").append(shortCodeRoleRaw());
        }
        else {
            builder.append(", shortCodeRole=").append(shortCodeRole.name());
        }
        ShortCodeRoleQualifier shortCodeRoleQualifier = shortCodeRoleQualifier();
        if (shortCodeRoleQualifier == null) {
            builder.append(", shortCodeRoleQualifier=").append(shortCodeRoleQualifierRaw());
        }
        else {
            builder.append(", shortCodeRoleQualifier=").append(shortCodeRoleQualifier.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
