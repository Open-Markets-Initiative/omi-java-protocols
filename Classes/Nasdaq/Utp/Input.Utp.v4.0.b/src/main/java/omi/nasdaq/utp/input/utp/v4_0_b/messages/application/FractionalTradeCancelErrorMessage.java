package omi.nasdaq.utp.input.utp.v4_0_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.CancelTypeField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.FeedSequenceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigPriceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigSideField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigSsdayField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigTradeIdField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigTrcondField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigTtExemptField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigVolumeFractionalField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.PartTokenField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.SymbolLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.Timestamp1Field;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.Timestamp2Field;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Field;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;
import omi.nasdaq.utp.input.utp.v4_0_b.types.PrintOptions;

/**
 * Represents the FractionalTradeCancelErrorMessage message from the Input protocol.
 *
 * <p>Fractional Trade Cancel/Error Message (TO).</p>
 */
public final class FractionalTradeCancelErrorMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'O';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fractional Trade Cancel Error Message";

    /**
     * Originating Participant
     */
    private final OrigField orig = new OrigField();

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     */
    private final Timestamp1Field timestamp1 = new Timestamp1Field();

    /**
     * Message Sequence Number, consecutive positive integers starting at 1
     */
    private final FeedSequenceField feedSequence = new FeedSequenceField();

    /**
     * Participant Token, pass-through value
     */
    private final PartTokenField partToken = new PartTokenField();

    /**
     * FINRA-provided timestamp
     */
    private final Timestamp2Field timestamp2 = new Timestamp2Field();

    /**
     * Security Identifier (long form)
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Trade Cancellation Type (C=Cancel, E=Error)
     */
    private final CancelTypeField cancelType = new CancelTypeField();

    /**
     * Original Trade Id of trade being acted on
     */
    private final OrigTradeIdField origTradeId = new OrigTradeIdField();

    /**
     * Original Trade Through Exempt Flag
     */
    private final OrigTtExemptField origTtExempt = new OrigTtExemptField();

    /**
     * Original Sale Condition
     */
    private final OrigTrcondField origTrcond = new OrigTrcondField();

    /**
     * Original Seller Sales Day
     */
    private final OrigSsdayField origSsday = new OrigSsdayField();

    /**
     * Original Side of execution
     */
    private final OrigSideField origSide = new OrigSideField();

    /**
     * Original Trade Price
     */
    private final OrigPriceField origPrice = new OrigPriceField();

    /**
     * Original Trade Volume (implied 6 decimals)
     */
    private final OrigVolumeFractionalField origVolumeFractional = new OrigVolumeFractionalField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orig, timestamp1, feedSequence, partToken, timestamp2, symbolLong, cancelType, origTradeId, origTtExempt, origTrcond, origSsday, origSide, origPrice, origVolumeFractional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Originating Participant
     *
     * @return the Orig field
     */
    public OrigField orig() {
        return orig;
    }

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     *
     * @return the Timestamp1 field
     */
    public Timestamp1Field timestamp1() {
        return timestamp1;
    }

    /**
     * Message Sequence Number, consecutive positive integers starting at 1
     *
     * @return the FeedSequence field
     */
    public FeedSequenceField feedSequence() {
        return feedSequence;
    }

    /**
     * Participant Token, pass-through value
     *
     * @return the PartToken field
     */
    public PartTokenField partToken() {
        return partToken;
    }

    /**
     * FINRA-provided timestamp
     *
     * @return the Timestamp2 field
     */
    public Timestamp2Field timestamp2() {
        return timestamp2;
    }

    /**
     * Security Identifier (long form)
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * Trade Cancellation Type (C=Cancel, E=Error)
     *
     * @return the CancelType field
     */
    public CancelTypeField cancelType() {
        return cancelType;
    }

    /**
     * Original Trade Id of trade being acted on
     *
     * @return the OrigTradeId field
     */
    public OrigTradeIdField origTradeId() {
        return origTradeId;
    }

    /**
     * Original Trade Through Exempt Flag
     *
     * @return the OrigTtExempt field
     */
    public OrigTtExemptField origTtExempt() {
        return origTtExempt;
    }

    /**
     * Original Sale Condition
     *
     * @return the OrigTrcond field
     */
    public OrigTrcondField origTrcond() {
        return origTrcond;
    }

    /**
     * Original Seller Sales Day
     *
     * @return the OrigSsday field
     */
    public OrigSsdayField origSsday() {
        return origSsday;
    }

    /**
     * Original Side of execution
     *
     * @return the OrigSide field
     */
    public OrigSideField origSide() {
        return origSide;
    }

    /**
     * Original Trade Price
     *
     * @return the OrigPrice field
     */
    public OrigPriceField origPrice() {
        return origPrice;
    }

    /**
     * Original Trade Volume (implied 6 decimals)
     *
     * @return the OrigVolumeFractional field
     */
    public OrigVolumeFractionalField origVolumeFractional() {
        return origVolumeFractional;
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
        return Optional.ofNullable(timestamp1.value());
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
        if (!orig.parse(data, cursor)) {
            return false;
        }
        cursor += OrigField.BYTE_LENGTH;
        if (!timestamp1.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp1Field.BYTE_LENGTH;
        if (!feedSequence.parse(data, cursor)) {
            return false;
        }
        cursor += FeedSequenceField.BYTE_LENGTH;
        if (!partToken.parse(data, cursor)) {
            return false;
        }
        cursor += PartTokenField.BYTE_LENGTH;
        if (!timestamp2.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp2Field.BYTE_LENGTH;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!cancelType.parse(data, cursor)) {
            return false;
        }
        cursor += CancelTypeField.BYTE_LENGTH;
        if (!origTradeId.parse(data, cursor)) {
            return false;
        }
        cursor += OrigTradeIdField.BYTE_LENGTH;
        if (!origTtExempt.parse(data, cursor)) {
            return false;
        }
        cursor += OrigTtExemptField.BYTE_LENGTH;
        if (!origTrcond.parse(data, cursor)) {
            return false;
        }
        cursor += OrigTrcondField.BYTE_LENGTH;
        if (!origSsday.parse(data, cursor)) {
            return false;
        }
        cursor += OrigSsdayField.BYTE_LENGTH;
        if (!origSide.parse(data, cursor)) {
            return false;
        }
        cursor += OrigSideField.BYTE_LENGTH;
        if (!origPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OrigPriceField.BYTE_LENGTH;
        return origVolumeFractional.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orig.encode(data, cursor);
        cursor = timestamp1.encode(data, cursor);
        cursor = feedSequence.encode(data, cursor);
        cursor = partToken.encode(data, cursor);
        cursor = timestamp2.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = cancelType.encode(data, cursor);
        cursor = origTradeId.encode(data, cursor);
        cursor = origTtExempt.encode(data, cursor);
        cursor = origTrcond.encode(data, cursor);
        cursor = origSsday.encode(data, cursor);
        cursor = origSide.encode(data, cursor);
        cursor = origPrice.encode(data, cursor);
        cursor = origVolumeFractional.encode(data, cursor);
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
            case "Orig" -> Optional.of(orig);
            case "Timestamp1" -> Optional.of(timestamp1);
            case "FeedSequence" -> Optional.of(feedSequence);
            case "PartToken" -> Optional.of(partToken);
            case "Timestamp2" -> Optional.of(timestamp2);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "CancelType" -> Optional.of(cancelType);
            case "OrigTradeId" -> Optional.of(origTradeId);
            case "OrigTtExempt" -> Optional.of(origTtExempt);
            case "OrigTrcond" -> Optional.of(origTrcond);
            case "OrigSsday" -> Optional.of(origSsday);
            case "OrigSide" -> Optional.of(origSide);
            case "OrigPrice" -> Optional.of(origPrice);
            case "OrigVolumeFractional" -> Optional.of(origVolumeFractional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FractionalTradeCancelErrorMessage message)) {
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
        if (!(other instanceof FractionalTradeCancelErrorMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
