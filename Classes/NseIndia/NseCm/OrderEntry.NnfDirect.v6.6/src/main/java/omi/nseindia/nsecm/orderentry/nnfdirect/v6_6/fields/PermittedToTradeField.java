package omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.fields;

import java.util.Objects;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.ByteOps;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.FieldKind;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.PrintOptions;

/**
 * This field contains one of the following values: ‘0’ – Listed but not permitted to trade ‘1’ – Permitted to trade ‘2’ - BSE listed (BSE exclusive security will be available, however trading on the same will be allowed only in case of outage at BSE) • ‘0’ - Listed but not permitted to trade • ‘1’ - Permitted to trade • ‘2’ – BSE listed (BSE exclusive security will be available, however trading on the same will be allowed only in case of outage at BSE) This field can have any one of the following value: • ‘0’ - Listed but not permitted to trade 232
 */
public final class PermittedToTradeField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "PermittedToTrade";

    /**
     * Whether the wire value is stored least significant byte first.
     */
    public static final boolean LITTLE_ENDIAN = false;

    private short value;

    /**
     * Returns the decoded value.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public short value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(short value) {
        this.value = value;
        markSet(true);
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.SIGNED_INTEGER;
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

        this.value = (short) ByteOps.signed(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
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
        this.value = (short) 0;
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
        if (!(other instanceof PermittedToTradeField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
