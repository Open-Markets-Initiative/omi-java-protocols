package omi.cnsx.cse.retransmission.mmd.v2_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.AnonymousSettingField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.GmfSettingField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.GmfVolumeField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocEligibleField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.SettlementTermField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.SymbolField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.TimeOffsetField;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.Field;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.Message;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.PrintOptions;

/**
 * Represents the SymbolDynamicsMessage message from the Retransmission protocol.
 *
 * <p>Values and rules for a symbol that can be updated intra-day. Sent for every symbol in the morning, and again during the day if a symbol changes.</p>
 */
public final class SymbolDynamicsMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'O';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Symbol Dynamics Message";

    /**
     * Nanoseconds since last Timestamp-Seconds message.
     */
    private final TimeOffsetField timeOffset = new TimeOffsetField();

    /**
     * Symbol.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     */
    private final SettlementTermField settlementTerm = new SettlementTermField();

    /**
     * "Y" = GMF enabled, "N" = GMF disabled.
     */
    private final GmfSettingField gmfSetting = new GmfSettingField();

    /**
     * Volume of GMF order.
     */
    private final GmfVolumeField gmfVolume = new GmfVolumeField();

    /**
     * "Y" = Anonymous enabled, "N" = Anonymous disabled.
     */
    private final AnonymousSettingField anonymousSetting = new AnonymousSettingField();

    /**
     * "Y" = MOC Eligible, "N" = Not MOC Eligible.
     */
    private final MocEligibleField mocEligible = new MocEligibleField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timeOffset, symbol, settlementTerm, gmfSetting, gmfVolume, anonymousSetting, mocEligible);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the TimeOffset field
     */
    public TimeOffsetField timeOffset() {
        return timeOffset;
    }

    /**
     * Symbol.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * @return the SettlementTerm field
     */
    public SettlementTermField settlementTerm() {
        return settlementTerm;
    }

    /**
     * "Y" = GMF enabled, "N" = GMF disabled.
     *
     * @return the GmfSetting field
     */
    public GmfSettingField gmfSetting() {
        return gmfSetting;
    }

    /**
     * Volume of GMF order.
     *
     * @return the GmfVolume field
     */
    public GmfVolumeField gmfVolume() {
        return gmfVolume;
    }

    /**
     * "Y" = Anonymous enabled, "N" = Anonymous disabled.
     *
     * @return the AnonymousSetting field
     */
    public AnonymousSettingField anonymousSetting() {
        return anonymousSetting;
    }

    /**
     * "Y" = MOC Eligible, "N" = Not MOC Eligible.
     *
     * @return the MocEligible field
     */
    public MocEligibleField mocEligible() {
        return mocEligible;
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
        return Optional.empty();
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
        if (!timeOffset.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOffsetField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!settlementTerm.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementTermField.BYTE_LENGTH;
        if (!gmfSetting.parse(data, cursor)) {
            return false;
        }
        cursor += GmfSettingField.BYTE_LENGTH;
        if (!gmfVolume.parse(data, cursor)) {
            return false;
        }
        cursor += GmfVolumeField.BYTE_LENGTH;
        if (!anonymousSetting.parse(data, cursor)) {
            return false;
        }
        cursor += AnonymousSettingField.BYTE_LENGTH;
        return mocEligible.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timeOffset.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = settlementTerm.encode(data, cursor);
        cursor = gmfSetting.encode(data, cursor);
        cursor = gmfVolume.encode(data, cursor);
        cursor = anonymousSetting.encode(data, cursor);
        cursor = mocEligible.encode(data, cursor);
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
            case "TimeOffset" -> Optional.of(timeOffset);
            case "Symbol" -> Optional.of(symbol);
            case "SettlementTerm" -> Optional.of(settlementTerm);
            case "GmfSetting" -> Optional.of(gmfSetting);
            case "GmfVolume" -> Optional.of(gmfVolume);
            case "AnonymousSetting" -> Optional.of(anonymousSetting);
            case "MocEligible" -> Optional.of(mocEligible);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SymbolDynamicsMessage message)) {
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
        if (!(other instanceof SymbolDynamicsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
