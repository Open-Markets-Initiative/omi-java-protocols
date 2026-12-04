package omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.fields;

import java.util.Objects;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.ByteOps;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.Field;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.FieldKind;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.PrintOptions;

/**
 * Note codes, logical Or is used to identify multiple note codes
 *
 * <p>A 1-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class NoteCodesBitField1Field extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "NoteCodesBitField1";

    private byte value;

    /**
     * Returns the whole bitfield container. Prefer the named accessors below.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public byte value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(byte value) {
        this.value = value;
        markSet(true);
    }

    /**
     * Nm New Market Company
     *
     * @return bit 0 of the container
     */
    public boolean nmNewMarketCompany() {
        return (value & 1L) != 0L;
    }

    /**
     * Xr Excluding Participating In Rights
     *
     * @return bit 1 of the container
     */
    public boolean xrExcludingParticipatingInRights() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Sp Excluding Participating In Split
     *
     * @return bit 2 of the container
     */
    public boolean spExcludingParticipatingInSplit() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Po Company Subject To Public Offer
     *
     * @return bit 3 of the container
     */
    public boolean poCompanySubjectToPublicOffer() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Ud Under Drawing
     *
     * @return bit 4 of the container
     */
    public boolean udUnderDrawing() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Sr Excluding Comb Split And Issue Rights
     *
     * @return bit 5 of the container
     */
    public boolean srExcludingCombSplitAndIssueRights() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * Ul Un Listed
     *
     * @return bit 6 of the container
     */
    public boolean ulUnListed() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * Wi When Issued
     *
     * @return bit 7 of the container
     */
    public boolean wiWhenIssued() {
        return ((value >>> 7) & 1L) != 0L;
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.BITFIELD;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    @Override
    public boolean parse(byte[] data, int offset) {
        if (offset < 0 || offset + BYTE_LENGTH > data.length) {
            return false;
        }

        this.value = (byte) ByteOps.unsigned(data, offset, BYTE_LENGTH, false);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, value, false);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = (byte) 0;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append("0x").append(Integer.toHexString(value & 0xFF));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteCodesBitField1Field field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
