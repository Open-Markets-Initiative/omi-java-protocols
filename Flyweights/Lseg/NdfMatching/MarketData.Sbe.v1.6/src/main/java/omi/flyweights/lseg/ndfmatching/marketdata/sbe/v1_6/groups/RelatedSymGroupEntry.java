package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.ScreenedMdRequestType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Related Sym Group.
 *
 * <p>
 * RelatedSymGrp
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RelatedSymGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #securityIdOptional()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #screenedMdRequestType()} starts, from the entry's start.
     */
    public static final int SCREENED_MD_REQUEST_TYPE_OFFSET = 10;

    private final TextView securityIdOptionalView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RelatedSymGroupEntry() {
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
     * SecurityID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityIdOptional() {
        return securityIdOptionalView.wrap(buffer, offset + SECURITY_ID_OPTIONAL_OFFSET);
    }

    /**
     * ScreenedMDRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #screenedMdRequestTypeRaw()}
     */
    public ScreenedMdRequestType screenedMdRequestType() {
        return ScreenedMdRequestType.get(screenedMdRequestTypeRaw());
    }

    /**
     * ScreenedMDRequestType
     *
     * @return the value as it was sent
     */
    public short screenedMdRequestTypeRaw() {
        return (short) (buffer.getByte(offset + SCREENED_MD_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("securityIdOptional=").append(securityIdOptional());
        ScreenedMdRequestType screenedMdRequestType = screenedMdRequestType();
        if (screenedMdRequestType == null) {
            builder.append(", screenedMdRequestType=").append(screenedMdRequestTypeRaw());
        }
        else {
            builder.append(", screenedMdRequestType=").append(screenedMdRequestType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
