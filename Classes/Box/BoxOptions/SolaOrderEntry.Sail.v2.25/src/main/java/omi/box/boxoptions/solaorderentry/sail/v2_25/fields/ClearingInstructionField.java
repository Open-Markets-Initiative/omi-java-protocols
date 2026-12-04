package omi.box.boxoptions.solaorderentry.sail.v2_25.fields;

import java.util.Objects;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.ByteOps;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.FieldKind;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Client Account Number Following characters are accepted but are not transferred to OCC on trade submissions: &gt; (greater than), &lt; (less than), ‘ (single quote), “ (double quote), &amp; (ampersand)
 *
 * <p>A 12-byte ASCII field, right-justified and padded with zeros. Decode keeps every character, as a zero may be part of the text.</p>
 */
public final class ClearingInstructionField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * This field's declared name.
     */
    public static final String NAME = "ClearingInstruction";

    /**
     * The byte this field is left-padded with (zeros).
     */
    public static final byte PADDING = (byte) '0';

    private String value = "";

    /**
     * Returns the decoded value.
     *
     * @return the decoded value, empty when the field has not decoded
     */
    public String value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode, or null to clear the field
     */
    public void value(String value) {
        this.value = value == null ? "" : value;
        markSet(value != null);
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.STRING;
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

        this.value = ByteOps.ascii(data, offset, BYTE_LENGTH);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.putAsciiRightJustified(data, offset, BYTE_LENGTH, value, PADDING);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = "";
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append('\'').append(value).append('\'');
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClearingInstructionField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && Objects.equals(value, field.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
