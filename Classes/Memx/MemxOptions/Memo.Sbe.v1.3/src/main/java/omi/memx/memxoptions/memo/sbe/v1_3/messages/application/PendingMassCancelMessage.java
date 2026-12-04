package omi.memx.memxoptions.memo.sbe.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.CancelGroupIdField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.ClordidField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.EfidOptionalField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.LockoutIdOptionalField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.MassCancelInstField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.OptionsSecurityIdOptionalField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.SendingTimeField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.UnderlierOptionalField;
import omi.memx.memxoptions.memo.sbe.v1_3.fields.UnderlyingOrSeriesField;
import omi.memx.memxoptions.memo.sbe.v1_3.types.Field;
import omi.memx.memxoptions.memo.sbe.v1_3.types.Message;
import omi.memx.memxoptions.memo.sbe.v1_3.types.PrintOptions;

/**
 * Represents the PendingMassCancelMessage message from the Memo protocol.
 *
 * <p>PendingMassCancelMessage</p>
 */
public final class PendingMassCancelMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0017';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Pending Mass Cancel Message";

    /**
     * Unique identifier of the order as assigned by the client.
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * MassCancelInstType bit set
     */
    private final MassCancelInstField massCancelInst = new MassCancelInstField();

    /**
     * The LockoutID of a previous lockout, returned in a PendingMassCancel message. 5.1.10 MassCancelBulkClearAllLockoutsRequest The mass cancel clear all lockouts request message requests the clearing of previously placed lockouts. A lockout can be requested as part of a MassCancelRequest using the MassCancelInst field. The MassCancelBulkClearAllLockoutsRequest will clear all existing lockouts for the FIRM associated with the port. A MassCancelBulkClearLockoutAccepted message will be sent on the requesting port if the request is deemed valid else a MassCancelBulkClearLockoutReject will be sent instead with the appropriate reject reason code. note: Lockouts initiated via a different port sent in parallel to this request may be cleared as part of this operation as well. MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 49 Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 32
     */
    private final LockoutIdOptionalField lockoutIdOptional = new LockoutIdOptionalField();

    /**
     * Cancel all orders on this EFID.
     */
    private final EfidOptionalField efidOptional = new EfidOptionalField();

    /**
     * If UnderlyingOrSeries is set to CancelAllOnSeries then OptionsSecurityID must be provided to denote the specific option series (root, put/call, expiration, and strike price) to cancel orders on. This option must be a series of the provided underlying symbol. If UnderlyingOrSeries is set to CancelAllOnUnderlying then all orders on that underlying that match the rest of the filter will be canceled.
     */
    private final UnderlyingOrSeriesField underlyingOrSeries = new UnderlyingOrSeriesField();

    /**
     * The Underlying symbol on which to cancel orders. If UnderlyingOrSeries is set to CancelAllOnSeries, cancels will be limited in scope for the OptionsSecurityID provided on this message.
     */
    private final UnderlierOptionalField underlierOptional = new UnderlierOptionalField();

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     */
    private final OptionsSecurityIdOptionalField optionsSecurityIdOptional = new OptionsSecurityIdOptionalField();

    /**
     * Unique identifier of custom cancel group.
     */
    private final CancelGroupIdField cancelGroupId = new CancelGroupIdField();

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clordid, massCancelInst, lockoutIdOptional, efidOptional, underlyingOrSeries, underlierOptional, optionsSecurityIdOptional, cancelGroupId, sendingTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique identifier of the order as assigned by the client.
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * MassCancelInstType bit set
     *
     * @return the MassCancelInst field
     */
    public MassCancelInstField massCancelInst() {
        return massCancelInst;
    }

    /**
     * The LockoutID of a previous lockout, returned in a PendingMassCancel message. 5.1.10 MassCancelBulkClearAllLockoutsRequest The mass cancel clear all lockouts request message requests the clearing of previously placed lockouts. A lockout can be requested as part of a MassCancelRequest using the MassCancelInst field. The MassCancelBulkClearAllLockoutsRequest will clear all existing lockouts for the FIRM associated with the port. A MassCancelBulkClearLockoutAccepted message will be sent on the requesting port if the request is deemed valid else a MassCancelBulkClearLockoutReject will be sent instead with the appropriate reject reason code. note: Lockouts initiated via a different port sent in parallel to this request may be cleared as part of this operation as well. MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 49 Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 32
     *
     * @return the LockoutIdOptional field
     */
    public LockoutIdOptionalField lockoutIdOptional() {
        return lockoutIdOptional;
    }

    /**
     * Cancel all orders on this EFID.
     *
     * @return the EfidOptional field
     */
    public EfidOptionalField efidOptional() {
        return efidOptional;
    }

    /**
     * If UnderlyingOrSeries is set to CancelAllOnSeries then OptionsSecurityID must be provided to denote the specific option series (root, put/call, expiration, and strike price) to cancel orders on. This option must be a series of the provided underlying symbol. If UnderlyingOrSeries is set to CancelAllOnUnderlying then all orders on that underlying that match the rest of the filter will be canceled.
     *
     * @return the UnderlyingOrSeries field
     */
    public UnderlyingOrSeriesField underlyingOrSeries() {
        return underlyingOrSeries;
    }

    /**
     * The Underlying symbol on which to cancel orders. If UnderlyingOrSeries is set to CancelAllOnSeries, cancels will be limited in scope for the OptionsSecurityID provided on this message.
     *
     * @return the UnderlierOptional field
     */
    public UnderlierOptionalField underlierOptional() {
        return underlierOptional;
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * @return the OptionsSecurityIdOptional field
     */
    public OptionsSecurityIdOptionalField optionsSecurityIdOptional() {
        return optionsSecurityIdOptional;
    }

    /**
     * Unique identifier of custom cancel group.
     *
     * @return the CancelGroupId field
     */
    public CancelGroupIdField cancelGroupId() {
        return cancelGroupId;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(sendingTime.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!clordid.parse(data, cursor)) {
            return false;
        }
        cursor += ClordidField.BYTE_LENGTH;
        if (!massCancelInst.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelInstField.BYTE_LENGTH;
        if (!lockoutIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LockoutIdOptionalField.BYTE_LENGTH;
        if (!efidOptional.parse(data, cursor)) {
            return false;
        }
        cursor += EfidOptionalField.BYTE_LENGTH;
        if (!underlyingOrSeries.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingOrSeriesField.BYTE_LENGTH;
        if (!underlierOptional.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlierOptionalField.BYTE_LENGTH;
        if (!optionsSecurityIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OptionsSecurityIdOptionalField.BYTE_LENGTH;
        if (!cancelGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += CancelGroupIdField.BYTE_LENGTH;
        return sendingTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clordid.encode(data, cursor);
        cursor = massCancelInst.encode(data, cursor);
        cursor = lockoutIdOptional.encode(data, cursor);
        cursor = efidOptional.encode(data, cursor);
        cursor = underlyingOrSeries.encode(data, cursor);
        cursor = underlierOptional.encode(data, cursor);
        cursor = optionsSecurityIdOptional.encode(data, cursor);
        cursor = cancelGroupId.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "Clordid" -> Optional.of(clordid);
            case "MassCancelInst" -> Optional.of(massCancelInst);
            case "LockoutIdOptional" -> Optional.of(lockoutIdOptional);
            case "EfidOptional" -> Optional.of(efidOptional);
            case "UnderlyingOrSeries" -> Optional.of(underlyingOrSeries);
            case "UnderlierOptional" -> Optional.of(underlierOptional);
            case "OptionsSecurityIdOptional" -> Optional.of(optionsSecurityIdOptional);
            case "CancelGroupId" -> Optional.of(cancelGroupId);
            case "SendingTime" -> Optional.of(sendingTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof PendingMassCancelMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingMassCancelMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
