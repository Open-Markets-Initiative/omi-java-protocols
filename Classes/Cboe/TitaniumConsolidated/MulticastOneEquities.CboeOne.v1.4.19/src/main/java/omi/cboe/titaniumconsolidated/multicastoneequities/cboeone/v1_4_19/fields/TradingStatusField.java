package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.fields;

import java.util.Objects;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.enums.TradingStatus;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.ByteOps;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.Field;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.FieldKind;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.PrintOptions;

/**
 * A=Accepting Orders for Queuing E=Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27) H=Halted L=Late / Post-Market Trading (Effective 02/01/27) O=Overnight Trading (EDGX only) (Effective 02/01/27) P=Pre-Market Trading(Effective 02/01/27) Q=Quote-Only (Cboe listings) S=Exchange Specific Suspension T=Trading(Effective 02/01/27, Regular Trading Hours)
 */
public final class TradingStatusField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "TradingStatus";

    private TradingStatus value;

    /**
     * The undecoded wire value, retained so the field re-encodes exactly as it arrived.
     */
    private char rawValue;

    /**
     * Returns the declared value this field decoded to.
     *
     * @return the decoded value, or null when the field has not decoded or holds an undeclared value
     */
    public TradingStatus value() {
        return value;
    }

    /**
     * Sets the value, deriving the wire encoding from it.
     *
     * @param value the value to encode, or null to clear the field
     */
    public void value(TradingStatus value) {
        this.value = value;
        this.rawValue = value == null ? '\0' : value.wire();
        markSet(value != null);
    }

    /**
     * Returns the undecoded wire value.
     *
     * @return the value exactly as it appeared on the wire
     */
    public char rawValue() {
        return rawValue;
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.ENUM;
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

        this.rawValue = (char) ByteOps.unsigned(data, offset, BYTE_LENGTH, false);
        this.value = TradingStatus.fromWire(rawValue).orElse(null);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, rawValue, false);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = null;
        this.rawValue = '\0';
    }

    /**
     * Returns whether the decoded wire value is one the protocol declares.
     *
     * <p>An undeclared value still decodes: the wire encoding is available from {@link #rawValue()} and re-encodes unchanged.</p>
     *
     * @return true when the value is a declared one
     */
    @Override
    public boolean isRecognized() {
        return hasValue() && value != null;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        if (value == null) {
            builder.append("<undeclared ").append(rawValue).append('>');
        } else {
            builder.append(value.name());
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingStatusField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && rawValue == field.rawValue;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), rawValue);
    }
}
