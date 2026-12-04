package omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesForMovementCalculationField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesHavingQuotesField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesOfGoingDownField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesOfGoingUpField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesOfLowerLimitField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesOfSteadinessField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesOfUpperLimitField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesOfWhichQuotesAreDecreasingField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NumberOfIssuesOfWhichQuotesAreIncreasingField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.TotalNumberOfIssuesField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesCurrentMovementMessage message from the SecuritiesA protocol.
 *
 * <p>Current Movement (IFMSSTD0007) — Securities A KOSPI variant. Aggregate counts of issues by movement/trading state.</p>
 */
public final class SecuritiesCurrentMovementMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Current Movement Message";

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * A number of issues subjec to calculation of movement
     */
    private final TotalNumberOfIssuesField totalNumberOfIssues = new TotalNumberOfIssuesField();

    /**
     * Number of Issues for Movement Calculation
     */
    private final NumberOfIssuesForMovementCalculationField numberOfIssuesForMovementCalculation = new NumberOfIssuesForMovementCalculationField();

    /**
     * Number of Issues of Upper Limit
     */
    private final NumberOfIssuesOfUpperLimitField numberOfIssuesOfUpperLimit = new NumberOfIssuesOfUpperLimitField();

    /**
     * Number of Issues of Going Up
     */
    private final NumberOfIssuesOfGoingUpField numberOfIssuesOfGoingUp = new NumberOfIssuesOfGoingUpField();

    /**
     * Number of Issues of steadiness
     */
    private final NumberOfIssuesOfSteadinessField numberOfIssuesOfSteadiness = new NumberOfIssuesOfSteadinessField();

    /**
     * Number of Issues of Lower Limit
     */
    private final NumberOfIssuesOfLowerLimitField numberOfIssuesOfLowerLimit = new NumberOfIssuesOfLowerLimitField();

    /**
     * Number of Issues of Going Down
     */
    private final NumberOfIssuesOfGoingDownField numberOfIssuesOfGoingDown = new NumberOfIssuesOfGoingDownField();

    /**
     * Number of Issues having Quotes
     */
    private final NumberOfIssuesHavingQuotesField numberOfIssuesHavingQuotes = new NumberOfIssuesHavingQuotesField();

    /**
     * Number of Issues of which Quotes are Increasing
     */
    private final NumberOfIssuesOfWhichQuotesAreIncreasingField numberOfIssuesOfWhichQuotesAreIncreasing = new NumberOfIssuesOfWhichQuotesAreIncreasingField();

    /**
     * Number of Issues of which Quotes are Decreasing
     */
    private final NumberOfIssuesOfWhichQuotesAreDecreasingField numberOfIssuesOfWhichQuotesAreDecreasing = new NumberOfIssuesOfWhichQuotesAreDecreasingField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(boardId, totalNumberOfIssues, numberOfIssuesForMovementCalculation, numberOfIssuesOfUpperLimit, numberOfIssuesOfGoingUp, numberOfIssuesOfSteadiness, numberOfIssuesOfLowerLimit, numberOfIssuesOfGoingDown, numberOfIssuesHavingQuotes, numberOfIssuesOfWhichQuotesAreIncreasing, numberOfIssuesOfWhichQuotesAreDecreasing, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * @return the BoardId field
     */
    public BoardIdField boardId() {
        return boardId;
    }

    /**
     * A number of issues subjec to calculation of movement
     *
     * @return the TotalNumberOfIssues field
     */
    public TotalNumberOfIssuesField totalNumberOfIssues() {
        return totalNumberOfIssues;
    }

    /**
     * Number of Issues for Movement Calculation
     *
     * @return the NumberOfIssuesForMovementCalculation field
     */
    public NumberOfIssuesForMovementCalculationField numberOfIssuesForMovementCalculation() {
        return numberOfIssuesForMovementCalculation;
    }

    /**
     * Number of Issues of Upper Limit
     *
     * @return the NumberOfIssuesOfUpperLimit field
     */
    public NumberOfIssuesOfUpperLimitField numberOfIssuesOfUpperLimit() {
        return numberOfIssuesOfUpperLimit;
    }

    /**
     * Number of Issues of Going Up
     *
     * @return the NumberOfIssuesOfGoingUp field
     */
    public NumberOfIssuesOfGoingUpField numberOfIssuesOfGoingUp() {
        return numberOfIssuesOfGoingUp;
    }

    /**
     * Number of Issues of steadiness
     *
     * @return the NumberOfIssuesOfSteadiness field
     */
    public NumberOfIssuesOfSteadinessField numberOfIssuesOfSteadiness() {
        return numberOfIssuesOfSteadiness;
    }

    /**
     * Number of Issues of Lower Limit
     *
     * @return the NumberOfIssuesOfLowerLimit field
     */
    public NumberOfIssuesOfLowerLimitField numberOfIssuesOfLowerLimit() {
        return numberOfIssuesOfLowerLimit;
    }

    /**
     * Number of Issues of Going Down
     *
     * @return the NumberOfIssuesOfGoingDown field
     */
    public NumberOfIssuesOfGoingDownField numberOfIssuesOfGoingDown() {
        return numberOfIssuesOfGoingDown;
    }

    /**
     * Number of Issues having Quotes
     *
     * @return the NumberOfIssuesHavingQuotes field
     */
    public NumberOfIssuesHavingQuotesField numberOfIssuesHavingQuotes() {
        return numberOfIssuesHavingQuotes;
    }

    /**
     * Number of Issues of which Quotes are Increasing
     *
     * @return the NumberOfIssuesOfWhichQuotesAreIncreasing field
     */
    public NumberOfIssuesOfWhichQuotesAreIncreasingField numberOfIssuesOfWhichQuotesAreIncreasing() {
        return numberOfIssuesOfWhichQuotesAreIncreasing;
    }

    /**
     * Number of Issues of which Quotes are Decreasing
     *
     * @return the NumberOfIssuesOfWhichQuotesAreDecreasing field
     */
    public NumberOfIssuesOfWhichQuotesAreDecreasingField numberOfIssuesOfWhichQuotesAreDecreasing() {
        return numberOfIssuesOfWhichQuotesAreDecreasing;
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
        if (!boardId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardIdField.BYTE_LENGTH;
        if (!totalNumberOfIssues.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfIssuesField.BYTE_LENGTH;
        if (!numberOfIssuesForMovementCalculation.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesForMovementCalculationField.BYTE_LENGTH;
        if (!numberOfIssuesOfUpperLimit.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesOfUpperLimitField.BYTE_LENGTH;
        if (!numberOfIssuesOfGoingUp.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesOfGoingUpField.BYTE_LENGTH;
        if (!numberOfIssuesOfSteadiness.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesOfSteadinessField.BYTE_LENGTH;
        if (!numberOfIssuesOfLowerLimit.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesOfLowerLimitField.BYTE_LENGTH;
        if (!numberOfIssuesOfGoingDown.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesOfGoingDownField.BYTE_LENGTH;
        if (!numberOfIssuesHavingQuotes.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesHavingQuotesField.BYTE_LENGTH;
        if (!numberOfIssuesOfWhichQuotesAreIncreasing.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesOfWhichQuotesAreIncreasingField.BYTE_LENGTH;
        if (!numberOfIssuesOfWhichQuotesAreDecreasing.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIssuesOfWhichQuotesAreDecreasingField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = boardId.encode(data, cursor);
        cursor = totalNumberOfIssues.encode(data, cursor);
        cursor = numberOfIssuesForMovementCalculation.encode(data, cursor);
        cursor = numberOfIssuesOfUpperLimit.encode(data, cursor);
        cursor = numberOfIssuesOfGoingUp.encode(data, cursor);
        cursor = numberOfIssuesOfSteadiness.encode(data, cursor);
        cursor = numberOfIssuesOfLowerLimit.encode(data, cursor);
        cursor = numberOfIssuesOfGoingDown.encode(data, cursor);
        cursor = numberOfIssuesHavingQuotes.encode(data, cursor);
        cursor = numberOfIssuesOfWhichQuotesAreIncreasing.encode(data, cursor);
        cursor = numberOfIssuesOfWhichQuotesAreDecreasing.encode(data, cursor);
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
            case "BoardId" -> Optional.of(boardId);
            case "TotalNumberOfIssues" -> Optional.of(totalNumberOfIssues);
            case "NumberOfIssuesForMovementCalculation" -> Optional.of(numberOfIssuesForMovementCalculation);
            case "NumberOfIssuesOfUpperLimit" -> Optional.of(numberOfIssuesOfUpperLimit);
            case "NumberOfIssuesOfGoingUp" -> Optional.of(numberOfIssuesOfGoingUp);
            case "NumberOfIssuesOfSteadiness" -> Optional.of(numberOfIssuesOfSteadiness);
            case "NumberOfIssuesOfLowerLimit" -> Optional.of(numberOfIssuesOfLowerLimit);
            case "NumberOfIssuesOfGoingDown" -> Optional.of(numberOfIssuesOfGoingDown);
            case "NumberOfIssuesHavingQuotes" -> Optional.of(numberOfIssuesHavingQuotes);
            case "NumberOfIssuesOfWhichQuotesAreIncreasing" -> Optional.of(numberOfIssuesOfWhichQuotesAreIncreasing);
            case "NumberOfIssuesOfWhichQuotesAreDecreasing" -> Optional.of(numberOfIssuesOfWhichQuotesAreDecreasing);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesCurrentMovementMessage message)) {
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
        if (!(other instanceof SecuritiesCurrentMovementMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
