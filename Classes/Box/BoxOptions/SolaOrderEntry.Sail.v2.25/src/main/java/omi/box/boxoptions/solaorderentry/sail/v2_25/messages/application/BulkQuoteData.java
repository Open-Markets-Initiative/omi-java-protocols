package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.CalculationTimeIntervalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.GroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.MaximumDeltaValueField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.MaximumDeltaVolumeField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.MaximumTotalValueField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.MaximumTotalVolumeField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.PercentOfQuoteField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.PostTradingInstructionsField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.ClearingData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.OwnerData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the BulkQuoteData message from the SolaOrderEntry protocol.
 */
public final class BulkQuoteData implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 203;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bulk Quote Data";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 93, 2, 95, 8, 103, 2 };

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final GroupField group = new GroupField();

    /**
     * Expressed in number of milliseconds
     */
    private final CalculationTimeIntervalField calculationTimeInterval = new CalculationTimeIntervalField();

    /**
     * Stated inline as Numeric (8)
     */
    private final MaximumTotalVolumeField maximumTotalVolume = new MaximumTotalVolumeField();

    /**
     * Stated inline as Numeric (8)
     */
    private final MaximumTotalValueField maximumTotalValue = new MaximumTotalValueField();

    /**
     * Stated inline as Numeric (8)
     */
    private final MaximumDeltaVolumeField maximumDeltaVolume = new MaximumDeltaVolumeField();

    /**
     * Stated inline as Numeric (8)
     */
    private final MaximumDeltaValueField maximumDeltaValue = new MaximumDeltaValueField();

    /**
     * Stated inline as Numeric (8)
     */
    private final PercentOfQuoteField percentOfQuote = new PercentOfQuoteField();

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     */
    private final PostTradingInstructionsField postTradingInstructions = new PostTradingInstructionsField();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final ClearingData clearingData = new ClearingData();

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     */
    private final OwnerData ownerData = new OwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(group), clearingData.fields(), ownerData.fields(), List.<Field>of(calculationTimeInterval), List.<Field>of(maximumTotalVolume), List.<Field>of(maximumTotalValue), List.<Field>of(maximumDeltaVolume), List.<Field>of(maximumDeltaValue), List.<Field>of(percentOfQuote), List.<Field>of(postTradingInstructions)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Expressed in number of milliseconds
     *
     * @return the CalculationTimeInterval field
     */
    public CalculationTimeIntervalField calculationTimeInterval() {
        return calculationTimeInterval;
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the MaximumTotalVolume field
     */
    public MaximumTotalVolumeField maximumTotalVolume() {
        return maximumTotalVolume;
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the MaximumTotalValue field
     */
    public MaximumTotalValueField maximumTotalValue() {
        return maximumTotalValue;
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the MaximumDeltaVolume field
     */
    public MaximumDeltaVolumeField maximumDeltaVolume() {
        return maximumDeltaVolume;
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the MaximumDeltaValue field
     */
    public MaximumDeltaValueField maximumDeltaValue() {
        return maximumDeltaValue;
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the PercentOfQuote field
     */
    public PercentOfQuoteField percentOfQuote() {
        return percentOfQuote;
    }

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     *
     * @return the PostTradingInstructions field
     */
    public PostTradingInstructionsField postTradingInstructions() {
        return postTradingInstructions;
    }

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the ClearingData record
     */
    public ClearingData clearingData() {
        return clearingData;
    }

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     *
     * @return the OwnerData record
     */
    public OwnerData ownerData() {
        return ownerData;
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
        return PADDING.clone();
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
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!clearingData.parseFrom(data, cursor, end - 181)) {
            return false;
        }
        cursor += clearingData.byteLength();
        if (!ownerData.parseFrom(data, cursor, end - 110)) {
            return false;
        }
        cursor += ownerData.byteLength();
        cursor += 12; // padding
        if (!calculationTimeInterval.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationTimeIntervalField.BYTE_LENGTH;
        if (!maximumTotalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumTotalVolumeField.BYTE_LENGTH;
        if (!maximumTotalValue.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumTotalValueField.BYTE_LENGTH;
        if (!maximumDeltaVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumDeltaVolumeField.BYTE_LENGTH;
        if (!maximumDeltaValue.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumDeltaValueField.BYTE_LENGTH;
        if (!percentOfQuote.parse(data, cursor)) {
            return false;
        }
        cursor += PercentOfQuoteField.BYTE_LENGTH;
        return postTradingInstructions.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = clearingData.encode(data, cursor);
        cursor = ownerData.encode(data, cursor);
        if (buffer != null && buffer.length >= 105) {
            System.arraycopy(buffer, 93, data, cursor, 12); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 12, (byte) 0); // padding
        }
        cursor += 12;
        cursor = calculationTimeInterval.encode(data, cursor);
        cursor = maximumTotalVolume.encode(data, cursor);
        cursor = maximumTotalValue.encode(data, cursor);
        cursor = maximumDeltaVolume.encode(data, cursor);
        cursor = maximumDeltaValue.encode(data, cursor);
        cursor = percentOfQuote.encode(data, cursor);
        cursor = postTradingInstructions.encode(data, cursor);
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
        clearingData.clear();
        ownerData.clear();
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
            case "Group" -> Optional.of(group);
            case "CalculationTimeInterval" -> Optional.of(calculationTimeInterval);
            case "MaximumTotalVolume" -> Optional.of(maximumTotalVolume);
            case "MaximumTotalValue" -> Optional.of(maximumTotalValue);
            case "MaximumDeltaVolume" -> Optional.of(maximumDeltaVolume);
            case "MaximumDeltaValue" -> Optional.of(maximumDeltaValue);
            case "PercentOfQuote" -> Optional.of(percentOfQuote);
            case "PostTradingInstructions" -> Optional.of(postTradingInstructions);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BulkQuoteData message)) {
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
        if (!(other instanceof BulkQuoteData message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
