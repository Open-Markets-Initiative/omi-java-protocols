package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_29.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Fill Optional Field Group.
 *
 * <p>
 * OptionalFieldsFill
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class FillOptionalFieldGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #counterpartFirmId()} starts, from the entry's start.
     */
    public static final int COUNTERPART_FIRM_ID_OFFSET = 0;

    /**
     * Where {@link #otherLegLastPx()} starts, from the entry's start.
     */
    public static final int OTHER_LEG_LAST_PX_OFFSET = 8;

    /**
     * Where {@link #packageId()} starts, from the entry's start.
     */
    public static final int PACKAGE_ID_OFFSET = 16;

    /**
     * Where {@link #underlyingInstrumentId()} starts, from the entry's start.
     */
    public static final int UNDERLYING_INSTRUMENT_ID_OFFSET = 28;

    private final TextView counterpartFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView packageIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public FillOptionalFieldGroupEntry() {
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
     * counterpartFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartFirmId() {
        return counterpartFirmIdView.wrap(buffer, offset + COUNTERPART_FIRM_ID_OFFSET);
    }

    /**
     * counterpartFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterpartFirmIdRaw() {
        return Codec.getLongBE(buffer, offset + COUNTERPART_FIRM_ID_OFFSET);
    }

    /**
     * otherLegLastPx
     *
     * @return the value
     */
    public long otherLegLastPx() {
        return Codec.getLongLE(buffer, offset + OTHER_LEG_LAST_PX_OFFSET);
    }

    /**
     * packageID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView packageId() {
        return packageIdView.wrap(buffer, offset + PACKAGE_ID_OFFSET);
    }

    /**
     * underlyingInstrumentID
     *
     * @return the value
     */
    public long underlyingInstrumentId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("counterpartFirmId=").append(counterpartFirmId());
        builder.append(", otherLegLastPx=").append(otherLegLastPx());
        builder.append(", packageId=").append(packageId());
        builder.append(", underlyingInstrumentId=").append(underlyingInstrumentId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
