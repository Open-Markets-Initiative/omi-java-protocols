package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.LegId;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.LegSecurityIdSource;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Legs Group.
 *
 * <p>
 * LegsGrp
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #legId()} starts, from the entry's start.
     */
    public static final int LEG_ID_OFFSET = 0;

    /**
     * Where {@link #legSettlType()} starts, from the entry's start.
     */
    public static final int LEG_SETTL_TYPE_OFFSET = 1;

    /**
     * Where {@link #legSettlDate()} starts, from the entry's start.
     */
    public static final int LEG_SETTL_DATE_OFFSET = 5;

    /**
     * Where {@link #legSecurityId()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_OFFSET = 7;

    /**
     * Where {@link #legSecurityIdSource()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_SOURCE_OFFSET = 19;

    private final TextView legSettlTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView legSecurityIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegsGroupEntry() {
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
     * LegID
     *
     * @return the value, or null when the protocol declares none for {@link #legIdRaw()}
     */
    public LegId legId() {
        return LegId.get(legIdRaw());
    }

    /**
     * LegID
     *
     * @return the value as it was sent
     */
    public short legIdRaw() {
        return (short) (buffer.getByte(offset + LEG_ID_OFFSET) & 0xFF);
    }

    /**
     * LegSettlType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSettlType() {
        return legSettlTypeView.wrap(buffer, offset + LEG_SETTL_TYPE_OFFSET);
    }

    /**
     * LegSettlType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legSettlTypeRaw() {
        return (Codec.getIntBE(buffer, offset + LEG_SETTL_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * LegSettlDate
     *
     * @return the value
     */
    public int legSettlDate() {
        return Codec.getShortBE(buffer, offset + LEG_SETTL_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * LegSecurityID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSecurityId() {
        return legSecurityIdView.wrap(buffer, offset + LEG_SECURITY_ID_OFFSET);
    }

    /**
     * LegSecurityIDSource
     *
     * @return the value, or null when the protocol declares none for {@link #legSecurityIdSourceRaw()}
     */
    public LegSecurityIdSource legSecurityIdSource() {
        return LegSecurityIdSource.get(legSecurityIdSourceRaw());
    }

    /**
     * LegSecurityIDSource
     *
     * @return the value as it was sent
     */
    public char legSecurityIdSourceRaw() {
        return (char) (buffer.getByte(offset + LEG_SECURITY_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LegId legId = legId();
        if (legId == null) {
            builder.append("legId=").append(legIdRaw());
        }
        else {
            builder.append("legId=").append(legId.name());
        }
        builder.append(", legSettlType=").append(legSettlType());
        builder.append(", legSettlDate=").append(legSettlDate());
        builder.append(", legSecurityId=").append(legSecurityId());
        LegSecurityIdSource legSecurityIdSource = legSecurityIdSource();
        if (legSecurityIdSource == null) {
            builder.append(", legSecurityIdSource=").append(legSecurityIdSourceRaw());
        }
        else {
            builder.append(", legSecurityIdSource=").append(legSecurityIdSource.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
