package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields;

import java.util.Objects;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.ByteOps;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Field;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.FieldKind;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.PrintOptions;

/**
 * A list of notification types to be included in the current session, 0 or more types padded with spaces on the right: U=Underlying Permission Notification, M=Opening Spread Multiplier Notification, F=MM Parameter Definition Notification, f=ActiveQP/Self-Replenishment Parameter Definition Notification, R=Rapid-Fire Configuration Notification (to be deprecated), H=Simple Instrument Trading Action, h=Complex Instrument Trading Action, A=Auction Notification, Z=Underlying and Instrument Purge Notifications (NU/ND), E=Market Reentry Notification, Q=Simple Quote Execution Notification, q=Complex Quote Execution Notification, e=Complex Quote Leg Execution Notification, O=Simple MSAR Notification, o=Complex MSAR Notification, L=Complex MSAR Leg Notification, I=Order Exposure Notification (Auction Notification for Order Exposure only)
 *
 * <p>A 24-byte ASCII field padded with spaces. Trailing padding is stripped on decode.</p>
 */
public final class SubscriptionField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * This field's declared name.
     */
    public static final String NAME = "Subscription";

    /**
     * The byte this field is right-padded with (spaces).
     */
    public static final byte PADDING = (byte) ' ';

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

        this.value = ByteOps.ascii(data, offset, BYTE_LENGTH, PADDING);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.putAscii(data, offset, BYTE_LENGTH, value, PADDING);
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
        if (!(other instanceof SubscriptionField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && Objects.equals(value, field.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
