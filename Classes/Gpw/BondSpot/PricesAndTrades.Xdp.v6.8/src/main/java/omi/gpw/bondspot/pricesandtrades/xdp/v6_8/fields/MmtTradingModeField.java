package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields;

import java.util.Objects;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.Field;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.FieldKind;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.PrintOptions;

/**
 * Defines the trading Mode mechanism following MMT level 2 Possible values: - '1': Undefined Auction (not used) - 'O': Scheduled Opening Auction - 'K': Scheduled Closing Auction - 'I': Scheduled Intraday Auction (not used) - 'U': Unscheduled Auction - '2': Continuous Trading - '3': At Market Close Trading - '4': Out of Main Session Trading (not used) - '5': Trade Reporting (On Exchange) - '6': Trade Reporting (Off Exchange) - '7': Trade Reporting (Systematic Internaliser) (not used)
 *
 * <p>A single ASCII character stored as one byte.</p>
 */
public final class MmtTradingModeField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "MmtTradingMode";

    private char value;

    /**
     * Returns the decoded value.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public char value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(char value) {
        this.value = value;
        markSet(true);
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.CHAR;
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

        this.value = (char) (data[offset] & 0xFF);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        data[offset] = (byte) value;
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = '\0';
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
        if (!(other instanceof MmtTradingModeField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
