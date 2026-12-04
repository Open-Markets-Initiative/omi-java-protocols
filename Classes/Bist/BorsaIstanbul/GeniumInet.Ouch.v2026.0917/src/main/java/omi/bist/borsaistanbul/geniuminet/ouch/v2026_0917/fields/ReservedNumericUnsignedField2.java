package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields;

import java.math.BigInteger;
import java.util.Objects;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Field;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.FieldKind;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.PrintOptions;

/**
 * Reserved for future use
 *
 * <p>An unsigned 128-bit big-endian integer, widened to BigInteger.</p>
 */
public final class ReservedNumericUnsignedField2 extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * This field's declared name.
     */
    public static final String NAME = "ReservedNumericUnsigned";

    /**
     * Whether the wire value is stored least significant byte first.
     */
    public static final boolean LITTLE_ENDIAN = false;

    private BigInteger value;

    /**
     * Returns the decoded value.
     *
     * @return the decoded value, or null when the field has not decoded
     */
    public BigInteger value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode, or null to clear the field
     * @throws IllegalArgumentException when the value does not fit the field's width or is negative
     */
    public void value(BigInteger value) {
        if (value != null && (value.signum() < 0 || value.bitLength() > BYTE_LENGTH * 8)) {
            throw new IllegalArgumentException(NAME + " holds " + BYTE_LENGTH + " bytes, not " + value);
        }
        this.value = value;
        markSet(value != null);
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.UNSIGNED_INTEGER;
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

        byte[] wire = new byte[BYTE_LENGTH];
        for (int i = 0; i < BYTE_LENGTH; i++) {
            wire[i] = data[offset + (LITTLE_ENDIAN ? BYTE_LENGTH - 1 - i : i)];
        }
        this.value = new BigInteger(1, wire);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        byte[] wire = value == null ? new byte[0] : value.toByteArray();
        byte extension = (byte) (value != null && value.signum() < 0 ? -1 : 0);
        for (int i = 0; i < BYTE_LENGTH; i++) {
            int from = wire.length - 1 - i;
            data[offset + (LITTLE_ENDIAN ? i : BYTE_LENGTH - 1 - i)] = from >= 0 ? wire[from] : extension;
        }
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = null;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append(value);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservedNumericUnsignedField2 field)) {
            return false;
        }
        return hasValue() == field.hasValue() && Objects.equals(value, field.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), Objects.hashCode(value));
    }
}
