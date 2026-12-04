package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.CurrentTradingSessionField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.GroupField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.GroupTradingEligibilityField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.OpeningTypeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.QuotingWidthField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.QuotingWidthTypeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ScheduledOpeningTimeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.StatusField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.UnderlyingSymbolField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.UniqueGroupIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Represents the TradingStatusMessage message from the BinaryRetransmission protocol.
 *
 * <p>The trading status of Options on a given Underlying.</p>
 */
public final class TradingStatusMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'n';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 18, 6, 35, 5 };

    /**
     * Group identification within the Trading Slice
     */
    private final GroupField group = new GroupField();

    /**
     * System-wide unique identifier of an Option Group related to an Underlying
     */
    private final UniqueGroupIdField uniqueGroupId = new UniqueGroupIdField();

    /**
     * Underlying symbol represented by the Root Symbol of the option
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     */
    private final StatusField status = new StatusField();

    /**
     * Opening Type
     */
    private final OpeningTypeField openingType = new OpeningTypeField();

    /**
     * Group Trading Eligibility, Bit 0 first
     */
    private final GroupTradingEligibilityField groupTradingEligibility = new GroupTradingEligibilityField();

    /**
     * Identifies the current trading session.
     */
    private final CurrentTradingSessionField currentTradingSession = new CurrentTradingSessionField();

    /**
     * Opening Time in Nanoseconds (if Opening Type is 1:Scheduled) otherwise will be zero-filled. Time is number of nano seconds from epoch 1/1/1970, 00:00:00 UTC.
     */
    private final ScheduledOpeningTimeField scheduledOpeningTime = new ScheduledOpeningTimeField();

    /**
     * Maximum Quote Width (in $) allowed for this Group.
     */
    private final QuotingWidthField quotingWidth = new QuotingWidthField();

    /**
     * Quoting Width Type
     */
    private final QuotingWidthTypeField quotingWidthType = new QuotingWidthTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(group, uniqueGroupId, underlyingSymbol, status, openingType, groupTradingEligibility, currentTradingSession, scheduledOpeningTime, quotingWidth, quotingWidthType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the Trading Slice
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * System-wide unique identifier of an Option Group related to an Underlying
     *
     * @return the UniqueGroupId field
     */
    public UniqueGroupIdField uniqueGroupId() {
        return uniqueGroupId;
    }

    /**
     * Underlying symbol represented by the Root Symbol of the option
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the Status field
     */
    public StatusField status() {
        return status;
    }

    /**
     * Opening Type
     *
     * @return the OpeningType field
     */
    public OpeningTypeField openingType() {
        return openingType;
    }

    /**
     * Group Trading Eligibility, Bit 0 first
     *
     * @return the GroupTradingEligibility field
     */
    public GroupTradingEligibilityField groupTradingEligibility() {
        return groupTradingEligibility;
    }

    /**
     * Identifies the current trading session.
     *
     * @return the CurrentTradingSession field
     */
    public CurrentTradingSessionField currentTradingSession() {
        return currentTradingSession;
    }

    /**
     * Opening Time in Nanoseconds (if Opening Type is 1:Scheduled) otherwise will be zero-filled. Time is number of nano seconds from epoch 1/1/1970, 00:00:00 UTC.
     *
     * @return the ScheduledOpeningTime field
     */
    public ScheduledOpeningTimeField scheduledOpeningTime() {
        return scheduledOpeningTime;
    }

    /**
     * Maximum Quote Width (in $) allowed for this Group.
     *
     * @return the QuotingWidth field
     */
    public QuotingWidthField quotingWidth() {
        return quotingWidth;
    }

    /**
     * Quoting Width Type
     *
     * @return the QuotingWidthType field
     */
    public QuotingWidthTypeField quotingWidthType() {
        return quotingWidthType;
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
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(scheduledOpeningTime.value());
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
        if (!uniqueGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += UniqueGroupIdField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!status.parse(data, cursor)) {
            return false;
        }
        cursor += StatusField.BYTE_LENGTH;
        if (!openingType.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningTypeField.BYTE_LENGTH;
        if (!groupTradingEligibility.parse(data, cursor)) {
            return false;
        }
        cursor += GroupTradingEligibilityField.BYTE_LENGTH;
        if (!currentTradingSession.parse(data, cursor)) {
            return false;
        }
        cursor += CurrentTradingSessionField.BYTE_LENGTH;
        cursor += 6; // padding
        if (!scheduledOpeningTime.parse(data, cursor)) {
            return false;
        }
        cursor += ScheduledOpeningTimeField.BYTE_LENGTH;
        if (!quotingWidth.parse(data, cursor)) {
            return false;
        }
        cursor += QuotingWidthField.BYTE_LENGTH;
        if (!quotingWidthType.parse(data, cursor)) {
            return false;
        }
        cursor += QuotingWidthTypeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = uniqueGroupId.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = status.encode(data, cursor);
        cursor = openingType.encode(data, cursor);
        cursor = groupTradingEligibility.encode(data, cursor);
        cursor = currentTradingSession.encode(data, cursor);
        if (buffer != null && buffer.length >= 24) {
            System.arraycopy(buffer, 18, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
        cursor = scheduledOpeningTime.encode(data, cursor);
        cursor = quotingWidth.encode(data, cursor);
        cursor = quotingWidthType.encode(data, cursor);
        if (buffer != null && buffer.length >= 40) {
            System.arraycopy(buffer, 35, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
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
            case "Group" -> Optional.of(group);
            case "UniqueGroupId" -> Optional.of(uniqueGroupId);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "Status" -> Optional.of(status);
            case "OpeningType" -> Optional.of(openingType);
            case "GroupTradingEligibility" -> Optional.of(groupTradingEligibility);
            case "CurrentTradingSession" -> Optional.of(currentTradingSession);
            case "ScheduledOpeningTime" -> Optional.of(scheduledOpeningTime);
            case "QuotingWidth" -> Optional.of(quotingWidth);
            case "QuotingWidthType" -> Optional.of(quotingWidthType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradingStatusMessage message)) {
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
        if (!(other instanceof TradingStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
