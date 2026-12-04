package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultLongExposureActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultLongExposureLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultLongPositionActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultLongPositionLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultMaximumOrderQuantityField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultNetExposureActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultNetExposureLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultNetPositionActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultNetPositionLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultShortExposureActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultShortExposureLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultShortPositionActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DefaultShortPositionLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GlobalNetExposureActionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GlobalNetExposureLimitField;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.IncomingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the SetGlobalRiskLimits message from the SolaOrderEntry protocol.
 */
public final class SetGlobalRiskLimits implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 101;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Set Global Risk Limits";

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final GlobalNetExposureActionField globalNetExposureAction = new GlobalNetExposureActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final DefaultNetExposureActionField defaultNetExposureAction = new DefaultNetExposureActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final DefaultLongExposureActionField defaultLongExposureAction = new DefaultLongExposureActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final DefaultShortExposureActionField defaultShortExposureAction = new DefaultShortExposureActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final DefaultNetPositionActionField defaultNetPositionAction = new DefaultNetPositionActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final DefaultLongPositionActionField defaultLongPositionAction = new DefaultLongPositionActionField();

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     */
    private final DefaultShortPositionActionField defaultShortPositionAction = new DefaultShortPositionActionField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final GlobalNetExposureLimitField globalNetExposureLimit = new GlobalNetExposureLimitField();

    /**
     * Number of contracts or shares
     */
    private final DefaultMaximumOrderQuantityField defaultMaximumOrderQuantity = new DefaultMaximumOrderQuantityField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final DefaultNetExposureLimitField defaultNetExposureLimit = new DefaultNetExposureLimitField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final DefaultLongExposureLimitField defaultLongExposureLimit = new DefaultLongExposureLimitField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final DefaultShortExposureLimitField defaultShortExposureLimit = new DefaultShortExposureLimitField();

    /**
     * Number of contracts or shares
     */
    private final DefaultNetPositionLimitField defaultNetPositionLimit = new DefaultNetPositionLimitField();

    /**
     * Number of contracts or shares
     */
    private final DefaultLongPositionLimitField defaultLongPositionLimit = new DefaultLongPositionLimitField();

    /**
     * Number of contracts or shares
     */
    private final DefaultShortPositionLimitField defaultShortPositionLimit = new DefaultShortPositionLimitField();

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final IncomingMessagesHeader incomingMessagesHeader = new IncomingMessagesHeader();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(incomingMessagesHeader.fields(), List.<Field>of(globalNetExposureAction), List.<Field>of(defaultNetExposureAction), List.<Field>of(defaultLongExposureAction), List.<Field>of(defaultShortExposureAction), List.<Field>of(defaultNetPositionAction), List.<Field>of(defaultLongPositionAction), List.<Field>of(defaultShortPositionAction), List.<Field>of(globalNetExposureLimit), List.<Field>of(defaultMaximumOrderQuantity), List.<Field>of(defaultNetExposureLimit), List.<Field>of(defaultLongExposureLimit), List.<Field>of(defaultShortExposureLimit), List.<Field>of(defaultNetPositionLimit), List.<Field>of(defaultLongPositionLimit), List.<Field>of(defaultShortPositionLimit)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the GlobalNetExposureAction field
     */
    public GlobalNetExposureActionField globalNetExposureAction() {
        return globalNetExposureAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the DefaultNetExposureAction field
     */
    public DefaultNetExposureActionField defaultNetExposureAction() {
        return defaultNetExposureAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the DefaultLongExposureAction field
     */
    public DefaultLongExposureActionField defaultLongExposureAction() {
        return defaultLongExposureAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the DefaultShortExposureAction field
     */
    public DefaultShortExposureActionField defaultShortExposureAction() {
        return defaultShortExposureAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the DefaultNetPositionAction field
     */
    public DefaultNetPositionActionField defaultNetPositionAction() {
        return defaultNetPositionAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the DefaultLongPositionAction field
     */
    public DefaultLongPositionActionField defaultLongPositionAction() {
        return defaultLongPositionAction;
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the DefaultShortPositionAction field
     */
    public DefaultShortPositionActionField defaultShortPositionAction() {
        return defaultShortPositionAction;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the GlobalNetExposureLimit field
     */
    public GlobalNetExposureLimitField globalNetExposureLimit() {
        return globalNetExposureLimit;
    }

    /**
     * Number of contracts or shares
     *
     * @return the DefaultMaximumOrderQuantity field
     */
    public DefaultMaximumOrderQuantityField defaultMaximumOrderQuantity() {
        return defaultMaximumOrderQuantity;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the DefaultNetExposureLimit field
     */
    public DefaultNetExposureLimitField defaultNetExposureLimit() {
        return defaultNetExposureLimit;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the DefaultLongExposureLimit field
     */
    public DefaultLongExposureLimitField defaultLongExposureLimit() {
        return defaultLongExposureLimit;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the DefaultShortExposureLimit field
     */
    public DefaultShortExposureLimitField defaultShortExposureLimit() {
        return defaultShortExposureLimit;
    }

    /**
     * Number of contracts or shares
     *
     * @return the DefaultNetPositionLimit field
     */
    public DefaultNetPositionLimitField defaultNetPositionLimit() {
        return defaultNetPositionLimit;
    }

    /**
     * Number of contracts or shares
     *
     * @return the DefaultLongPositionLimit field
     */
    public DefaultLongPositionLimitField defaultLongPositionLimit() {
        return defaultLongPositionLimit;
    }

    /**
     * Number of contracts or shares
     *
     * @return the DefaultShortPositionLimit field
     */
    public DefaultShortPositionLimitField defaultShortPositionLimit() {
        return defaultShortPositionLimit;
    }

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the IncomingMessagesHeader record
     */
    public IncomingMessagesHeader incomingMessagesHeader() {
        return incomingMessagesHeader;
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
        if (!incomingMessagesHeader.parseFrom(data, cursor, end - 79)) {
            return false;
        }
        cursor += incomingMessagesHeader.byteLength();
        if (!globalNetExposureAction.parse(data, cursor)) {
            return false;
        }
        cursor += GlobalNetExposureActionField.BYTE_LENGTH;
        if (!defaultNetExposureAction.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultNetExposureActionField.BYTE_LENGTH;
        if (!defaultLongExposureAction.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultLongExposureActionField.BYTE_LENGTH;
        if (!defaultShortExposureAction.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultShortExposureActionField.BYTE_LENGTH;
        if (!defaultNetPositionAction.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultNetPositionActionField.BYTE_LENGTH;
        if (!defaultLongPositionAction.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultLongPositionActionField.BYTE_LENGTH;
        if (!defaultShortPositionAction.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultShortPositionActionField.BYTE_LENGTH;
        if (!globalNetExposureLimit.parse(data, cursor)) {
            return false;
        }
        cursor += GlobalNetExposureLimitField.BYTE_LENGTH;
        if (!defaultMaximumOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultMaximumOrderQuantityField.BYTE_LENGTH;
        if (!defaultNetExposureLimit.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultNetExposureLimitField.BYTE_LENGTH;
        if (!defaultLongExposureLimit.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultLongExposureLimitField.BYTE_LENGTH;
        if (!defaultShortExposureLimit.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultShortExposureLimitField.BYTE_LENGTH;
        if (!defaultNetPositionLimit.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultNetPositionLimitField.BYTE_LENGTH;
        if (!defaultLongPositionLimit.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultLongPositionLimitField.BYTE_LENGTH;
        return defaultShortPositionLimit.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = incomingMessagesHeader.encode(data, cursor);
        cursor = globalNetExposureAction.encode(data, cursor);
        cursor = defaultNetExposureAction.encode(data, cursor);
        cursor = defaultLongExposureAction.encode(data, cursor);
        cursor = defaultShortExposureAction.encode(data, cursor);
        cursor = defaultNetPositionAction.encode(data, cursor);
        cursor = defaultLongPositionAction.encode(data, cursor);
        cursor = defaultShortPositionAction.encode(data, cursor);
        cursor = globalNetExposureLimit.encode(data, cursor);
        cursor = defaultMaximumOrderQuantity.encode(data, cursor);
        cursor = defaultNetExposureLimit.encode(data, cursor);
        cursor = defaultLongExposureLimit.encode(data, cursor);
        cursor = defaultShortExposureLimit.encode(data, cursor);
        cursor = defaultNetPositionLimit.encode(data, cursor);
        cursor = defaultLongPositionLimit.encode(data, cursor);
        cursor = defaultShortPositionLimit.encode(data, cursor);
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
        incomingMessagesHeader.clear();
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
            case "GlobalNetExposureAction" -> Optional.of(globalNetExposureAction);
            case "DefaultNetExposureAction" -> Optional.of(defaultNetExposureAction);
            case "DefaultLongExposureAction" -> Optional.of(defaultLongExposureAction);
            case "DefaultShortExposureAction" -> Optional.of(defaultShortExposureAction);
            case "DefaultNetPositionAction" -> Optional.of(defaultNetPositionAction);
            case "DefaultLongPositionAction" -> Optional.of(defaultLongPositionAction);
            case "DefaultShortPositionAction" -> Optional.of(defaultShortPositionAction);
            case "GlobalNetExposureLimit" -> Optional.of(globalNetExposureLimit);
            case "DefaultMaximumOrderQuantity" -> Optional.of(defaultMaximumOrderQuantity);
            case "DefaultNetExposureLimit" -> Optional.of(defaultNetExposureLimit);
            case "DefaultLongExposureLimit" -> Optional.of(defaultLongExposureLimit);
            case "DefaultShortExposureLimit" -> Optional.of(defaultShortExposureLimit);
            case "DefaultNetPositionLimit" -> Optional.of(defaultNetPositionLimit);
            case "DefaultLongPositionLimit" -> Optional.of(defaultLongPositionLimit);
            case "DefaultShortPositionLimit" -> Optional.of(defaultShortPositionLimit);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SetGlobalRiskLimits message)) {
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
        if (!(other instanceof SetGlobalRiskLimits message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
