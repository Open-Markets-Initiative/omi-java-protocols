package omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields;

import java.util.Objects;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.ByteOps;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Field;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.FieldKind;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.PrintOptions;

/**
 * When eQuote Type = “O” or “P”: - Event ID must be zero. Otherwise, eQuote will be rejected. When eQuote Type = “A”: - For Opening event, Event ID must be zero. Otherwise, eQuote will be rejected. - For other Auction/Timer events, Event ID must match the Event ID of the event in progress (Emerald Event ID that was published in the Liquidity seeking event notification) When eQuote Type = “I”, “F” or “S”: Emerald will ignore Event ID. Firms can send an Event ID of zero. This can be changed in a replacement eQuote.
 *
 * <p>An unsigned 32-bit little-endian integer, widened to long.</p>
 */
public final class EventIdField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * This field's declared name.
     */
    public static final String NAME = "EventId";

    /**
     * Whether the wire value is stored least significant byte first.
     */
    public static final boolean LITTLE_ENDIAN = true;

    private long value;

    /**
     * Returns the decoded value.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public long value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(long value) {
        this.value = value;
        markSet(true);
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

        this.value = ByteOps.unsigned(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, value, LITTLE_ENDIAN);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = 0L;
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
        if (!(other instanceof EventIdField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
