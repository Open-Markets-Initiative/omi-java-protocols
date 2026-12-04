package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.FieldKind;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.PrintOptions;

/**
 * Integrity-index weight for the zero re-investment index value (16 ASCII digits with 6 implied decimal places).
 *
 * <p>A 16-byte decimal spelled in right-justified ASCII text writing its own point, 6 places after it. The bytes re-encode as they arrived.</p>
 */
public final class WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeightField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * This field's declared name.
     */
    public static final String NAME = "WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeight";

    /**
     * The number of decimal places the text writes after its point.
     */
    public static final int SCALE = 6;

    private BigDecimal value;

    /**
     * The characters on the wire, retained so the field re-encodes exactly as it arrived.
     */
    private final byte[] text = " ".repeat(BYTE_LENGTH).getBytes(StandardCharsets.US_ASCII);

    /**
     * Returns the decoded value, scaled by the implied decimal places.
     *
     * @return the decoded value, or null when the field has not decoded or its bytes are not a number
     */
    public BigDecimal value() {
        return value;
    }

    /**
     * Sets the value, spelling it with its point right-justified behind zeros, a negative value's sign leading them.
     *
     * @param value the value to encode, or null to clear the field
     * @throws ArithmeticException when the value has more decimal places than the field's scale, or more characters than its width
     */
    public void value(BigDecimal value) {
        BigDecimal unscaled = value == null ? BigDecimal.ZERO : value.setScale(SCALE, RoundingMode.UNNECESSARY);
        String digits = value == null ? "" : unscaled.abs().toPlainString();
        int sign = unscaled.signum() < 0 ? 1 : 0;
        if (sign + digits.length() > BYTE_LENGTH) {
            throw new ArithmeticException(NAME + " holds " + BYTE_LENGTH + " characters, not " + (sign + digits.length()));
        }
        Arrays.fill(text, value == null ? (byte) ' ' : (byte) '0');
        if (sign == 1) {
            text[0] = (byte) '-';
        }
        byte[] spelled = digits.getBytes(StandardCharsets.US_ASCII);
        System.arraycopy(spelled, 0, text, BYTE_LENGTH - spelled.length, spelled.length);
        this.value = value;
        markSet(value != null);
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.DECIMAL;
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

        System.arraycopy(data, offset, text, 0, BYTE_LENGTH);
        String digits = new String(text, StandardCharsets.US_ASCII).strip();
        this.value = digits.matches("[-+]?([0-9]+(\\.[0-9]*)?|\\.[0-9]+)") ? new BigDecimal(digits) : null;
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        System.arraycopy(text, 0, data, offset, BYTE_LENGTH);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = null;
        Arrays.fill(text, (byte) ' ');
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append(value == null ? "'" + new String(text, StandardCharsets.US_ASCII) + "'" : value.toPlainString());
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeightOfZeroReInvestmentIndexValueForIntegrityIndexWeightField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && Arrays.equals(text, field.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), Arrays.hashCode(text));
    }
}
