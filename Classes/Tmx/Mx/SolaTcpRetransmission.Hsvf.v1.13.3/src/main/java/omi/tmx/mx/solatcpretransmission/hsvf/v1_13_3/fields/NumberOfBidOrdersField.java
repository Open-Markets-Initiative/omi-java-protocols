package omi.tmx.mx.solatcpretransmission.hsvf.v1_13_3.fields;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import omi.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.Field;
import omi.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.FieldKind;
import omi.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.PrintOptions;

/**
 * Number of bid orders, present at a given moment, in the order book. For Implied, it represents the indicative number of implied bid orders making up the implied bid size at that implied bid price. If greater than 99-&gt; the 2nd character becomes an exponent.
 *
 * <p>A 2-character whole number spelled in right-justified ASCII digits, whose last character, where it is C (10^2), D (10^3), E (10^4), F (10^5), G (10^6), H (10^7), I (10^8), J (10^9), raises the digits before it by that power of ten. The bytes re-encode as they arrived.</p>
 */
public final class NumberOfBidOrdersField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "NumberOfBidOrders";

    /**
     * The character the digits are right-justified behind.
     */
    public static final byte FILL = (byte) '0';

    /**
     * The codes the last character may be, smallest power first.
     */
    public static final String CODES = "CDEFGHIJ";

    /**
     * The power of ten each code raises the digits before it by, in the order of CODES.
     */
    private static final long[] SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    private Long value;

    /**
     * The characters on the wire, retained so the field re-encodes exactly as it arrived.
     */
    private final byte[] text = " ".repeat(BYTE_LENGTH).getBytes(StandardCharsets.US_ASCII);

    /**
     * Returns the number the characters spell, raised by the power of ten a code ending them states.
     *
     * @return the decoded value, or null when the field has not decoded or its characters are blank, not digits, or end in no code
     */
    public Long value() {
        return value;
    }

    /**
     * Sets the value, spelling its digits right-justified behind the fill, ending in a code where they do not fit.
     *
     * @param value the value to encode, or null to clear the field
     * @throws IllegalArgumentException when the value is negative, as digits are unsigned
     * @throws ArithmeticException when no spelling of the value fits the field's width
     */
    public void value(Long value) {
        if (value != null && value < 0) {
            throw new IllegalArgumentException(NAME + " holds digits only, not " + value);
        }
        String spelled = value == null ? "" : spell(value);
        Arrays.fill(text, value == null ? (byte) ' ' : FILL);
        byte[] characters = spelled.getBytes(StandardCharsets.US_ASCII);
        System.arraycopy(characters, 0, text, BYTE_LENGTH - characters.length, characters.length);
        this.value = value;
        markSet(value != null);
    }

    /**
     * Reads the number the characters spell: digits, or digits ending in a code raising them by its power of ten.
     *
     * @param text the characters
     * @return the number, or null when they are blank, not digits, or end in no code
     */
    private static Long number(byte[] text) {
        String written = new String(text, StandardCharsets.US_ASCII).strip();
        if (written.matches("[0-9]+")) {
            return Long.valueOf(written);
        }
        int code = written.isEmpty() ? -1 : CODES.indexOf(written.charAt(written.length() - 1));
        String digits = code < 0 ? "" : written.substring(0, written.length() - 1);
        return digits.matches("[0-9]+") ? Math.multiplyExact(Long.parseLong(digits), SCALES[code]) : null;
    }

    /**
     * Spells a number: its digits where they fit, otherwise the digits it holds before the code of the smallest power that divides it exactly.
     *
     * @param value the number, not negative
     * @return the characters, without fill
     * @throws ArithmeticException when no spelling fits the field's width
     */
    private static String spell(long value) {
        String digits = Long.toString(value);
        if (digits.length() <= BYTE_LENGTH) {
            return digits;
        }
        for (int code = 0; code < SCALES.length; code++) {
            if (value % SCALES[code] == 0 && Long.toString(value / SCALES[code]).length() < BYTE_LENGTH) {
                return Long.toString(value / SCALES[code]) + CODES.charAt(code);
            }
        }
        throw new ArithmeticException(NAME + " cannot spell " + value + " in " + BYTE_LENGTH + " characters");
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

        System.arraycopy(data, offset, text, 0, BYTE_LENGTH);
        this.value = number(text);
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

        builder.append(value == null ? "'" + new String(text, StandardCharsets.US_ASCII) + "'" : value.toString());
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NumberOfBidOrdersField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && Arrays.equals(text, field.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), Arrays.hashCode(text));
    }
}
