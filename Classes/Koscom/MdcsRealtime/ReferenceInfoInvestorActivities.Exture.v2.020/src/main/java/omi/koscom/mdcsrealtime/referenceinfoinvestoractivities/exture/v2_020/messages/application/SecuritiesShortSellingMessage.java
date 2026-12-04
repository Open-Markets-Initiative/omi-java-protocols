package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CoveredShortSellingTradingValueField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.CoveredShortSellingTradingVolumeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.UptickRuleAppliedCoveredShortSellingTradingValueField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.UptickRuleAppliedCoveredShortSellingTradingVolumeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.UptickRuleUnappliedCoveredShortSellingTradingValueField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.fields.UptickRuleUnappliedCoveredShortSellingTradingVolumeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesShortSellingMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>Short Selling activity per issue.</p>
 */
public final class SecuritiesShortSellingMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 115;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Short Selling Message";

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Covered Short Selling_Trading Volume.
     */
    private final CoveredShortSellingTradingVolumeField coveredShortSellingTradingVolume = new CoveredShortSellingTradingVolumeField();

    /**
     * Covered Short Selling_Trading Value.
     */
    private final CoveredShortSellingTradingValueField coveredShortSellingTradingValue = new CoveredShortSellingTradingValueField();

    /**
     * Uptick Rule Applied Covered Short Selling Trading Volume.
     */
    private final UptickRuleAppliedCoveredShortSellingTradingVolumeField uptickRuleAppliedCoveredShortSellingTradingVolume = new UptickRuleAppliedCoveredShortSellingTradingVolumeField();

    /**
     * Uptick Rule Applied Covered Short Selling Trading Value.
     */
    private final UptickRuleAppliedCoveredShortSellingTradingValueField uptickRuleAppliedCoveredShortSellingTradingValue = new UptickRuleAppliedCoveredShortSellingTradingValueField();

    /**
     * Uptick Rule Unapplied Covered Short Selling Trading Volume.
     */
    private final UptickRuleUnappliedCoveredShortSellingTradingVolumeField uptickRuleUnappliedCoveredShortSellingTradingVolume = new UptickRuleUnappliedCoveredShortSellingTradingVolumeField();

    /**
     * Uptick Rule Unapplied Covered Short Selling Trading Value.
     */
    private final UptickRuleUnappliedCoveredShortSellingTradingValueField uptickRuleUnappliedCoveredShortSellingTradingValue = new UptickRuleUnappliedCoveredShortSellingTradingValueField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, coveredShortSellingTradingVolume, coveredShortSellingTradingValue, uptickRuleAppliedCoveredShortSellingTradingVolume, uptickRuleAppliedCoveredShortSellingTradingValue, uptickRuleUnappliedCoveredShortSellingTradingVolume, uptickRuleUnappliedCoveredShortSellingTradingValue, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Covered Short Selling_Trading Volume.
     *
     * @return the CoveredShortSellingTradingVolume field
     */
    public CoveredShortSellingTradingVolumeField coveredShortSellingTradingVolume() {
        return coveredShortSellingTradingVolume;
    }

    /**
     * Covered Short Selling_Trading Value.
     *
     * @return the CoveredShortSellingTradingValue field
     */
    public CoveredShortSellingTradingValueField coveredShortSellingTradingValue() {
        return coveredShortSellingTradingValue;
    }

    /**
     * Uptick Rule Applied Covered Short Selling Trading Volume.
     *
     * @return the UptickRuleAppliedCoveredShortSellingTradingVolume field
     */
    public UptickRuleAppliedCoveredShortSellingTradingVolumeField uptickRuleAppliedCoveredShortSellingTradingVolume() {
        return uptickRuleAppliedCoveredShortSellingTradingVolume;
    }

    /**
     * Uptick Rule Applied Covered Short Selling Trading Value.
     *
     * @return the UptickRuleAppliedCoveredShortSellingTradingValue field
     */
    public UptickRuleAppliedCoveredShortSellingTradingValueField uptickRuleAppliedCoveredShortSellingTradingValue() {
        return uptickRuleAppliedCoveredShortSellingTradingValue;
    }

    /**
     * Uptick Rule Unapplied Covered Short Selling Trading Volume.
     *
     * @return the UptickRuleUnappliedCoveredShortSellingTradingVolume field
     */
    public UptickRuleUnappliedCoveredShortSellingTradingVolumeField uptickRuleUnappliedCoveredShortSellingTradingVolume() {
        return uptickRuleUnappliedCoveredShortSellingTradingVolume;
    }

    /**
     * Uptick Rule Unapplied Covered Short Selling Trading Value.
     *
     * @return the UptickRuleUnappliedCoveredShortSellingTradingValue field
     */
    public UptickRuleUnappliedCoveredShortSellingTradingValueField uptickRuleUnappliedCoveredShortSellingTradingValue() {
        return uptickRuleUnappliedCoveredShortSellingTradingValue;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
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
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!coveredShortSellingTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += CoveredShortSellingTradingVolumeField.BYTE_LENGTH;
        if (!coveredShortSellingTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += CoveredShortSellingTradingValueField.BYTE_LENGTH;
        if (!uptickRuleAppliedCoveredShortSellingTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += UptickRuleAppliedCoveredShortSellingTradingVolumeField.BYTE_LENGTH;
        if (!uptickRuleAppliedCoveredShortSellingTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += UptickRuleAppliedCoveredShortSellingTradingValueField.BYTE_LENGTH;
        if (!uptickRuleUnappliedCoveredShortSellingTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += UptickRuleUnappliedCoveredShortSellingTradingVolumeField.BYTE_LENGTH;
        if (!uptickRuleUnappliedCoveredShortSellingTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += UptickRuleUnappliedCoveredShortSellingTradingValueField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = coveredShortSellingTradingVolume.encode(data, cursor);
        cursor = coveredShortSellingTradingValue.encode(data, cursor);
        cursor = uptickRuleAppliedCoveredShortSellingTradingVolume.encode(data, cursor);
        cursor = uptickRuleAppliedCoveredShortSellingTradingValue.encode(data, cursor);
        cursor = uptickRuleUnappliedCoveredShortSellingTradingVolume.encode(data, cursor);
        cursor = uptickRuleUnappliedCoveredShortSellingTradingValue.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "IsinCode" -> Optional.of(isinCode);
            case "CoveredShortSellingTradingVolume" -> Optional.of(coveredShortSellingTradingVolume);
            case "CoveredShortSellingTradingValue" -> Optional.of(coveredShortSellingTradingValue);
            case "UptickRuleAppliedCoveredShortSellingTradingVolume" -> Optional.of(uptickRuleAppliedCoveredShortSellingTradingVolume);
            case "UptickRuleAppliedCoveredShortSellingTradingValue" -> Optional.of(uptickRuleAppliedCoveredShortSellingTradingValue);
            case "UptickRuleUnappliedCoveredShortSellingTradingVolume" -> Optional.of(uptickRuleUnappliedCoveredShortSellingTradingVolume);
            case "UptickRuleUnappliedCoveredShortSellingTradingValue" -> Optional.of(uptickRuleUnappliedCoveredShortSellingTradingValue);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesShortSellingMessage message)) {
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
        if (!(other instanceof SecuritiesShortSellingMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
