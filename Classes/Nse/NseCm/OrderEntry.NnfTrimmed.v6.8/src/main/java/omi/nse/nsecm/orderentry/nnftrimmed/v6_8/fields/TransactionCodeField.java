package omi.nse.nsecm.orderentry.nnftrimmed.v6_8.fields;

import java.util.Objects;
import omi.nse.nsecm.orderentry.nnftrimmed.v6_8.enums.TransactionCode;
import omi.nse.nsecm.orderentry.nnftrimmed.v6_8.types.ByteOps;
import omi.nse.nsecm.orderentry.nnftrimmed.v6_8.types.Field;
import omi.nse.nsecm.orderentry.nnftrimmed.v6_8.types.FieldKind;
import omi.nse.nsecm.orderentry.nnftrimmed.v6_8.types.PrintOptions;

/**
 * The transaction code is ORDER_MOD_IN_TR (20040), TRIMMED_ORDER_MOD_ACK_IN (20402), ORDER_CANCEL_IN_TR (20070) or TRIMMED_ORDER_CANCEL_ACK_IN (20404)
 */
public final class TransactionCodeField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "TransactionCode";

    /**
     * Whether the wire value is stored least significant byte first.
     */
    public static final boolean LITTLE_ENDIAN = false;

    private TransactionCode value;

    /**
     * The undecoded wire value, retained so the field re-encodes exactly as it arrived.
     */
    private short rawValue;

    /**
     * Returns the declared value this field decoded to.
     *
     * @return the decoded value, or null when the field has not decoded or holds an undeclared value
     */
    public TransactionCode value() {
        return value;
    }

    /**
     * Sets the value, deriving the wire encoding from it.
     *
     * @param value the value to encode, or null to clear the field
     */
    public void value(TransactionCode value) {
        this.value = value;
        this.rawValue = value == null ? (short) 0 : value.wire();
        markSet(value != null);
    }

    /**
     * Returns the undecoded wire value.
     *
     * @return the value exactly as it appeared on the wire
     */
    public short rawValue() {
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

        this.rawValue = (short) ByteOps.signed(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
        this.value = TransactionCode.fromWire(rawValue).orElse(null);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, rawValue, LITTLE_ENDIAN);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = null;
        this.rawValue = (short) 0;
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
        if (!(other instanceof TransactionCodeField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && rawValue == field.rawValue;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), rawValue);
    }
}
