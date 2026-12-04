package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BaseDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.DisclosureDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.DisclosureTypeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.IndexedInterestRateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.InterestRate180DayField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.InterestRate30DayField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.InterestRate90DayField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.RfrField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the DailyDisclosedRfrMessage message from the NightDerivatives protocol.
 *
 * <p>Daily disclosed Risk-Free Rate (RFR) reference.</p>
 */
public final class DailyDisclosedRfrMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 82;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Daily Disclosed Rfr Message";

    /**
     * Risk Free Reference rate Base Date.
     */
    private final BaseDateField baseDate = new BaseDateField();

    /**
     * 1: Periodic disclosure 2 or more: Occasional disclosure.
     */
    private final DisclosureTypeField disclosureType = new DisclosureTypeField();

    /**
     * Disclosure date.
     */
    private final DisclosureDateField disclosureDate = new DisclosureDateField();

    /**
     * 999V999999 Based on the previous business day(RP settlement date) of the disclosure date.
     */
    private final RfrField rfr = new RfrField();

    /**
     * Indexed interest rate 9999V99999999.
     */
    private final IndexedInterestRateField indexedInterestRate = new IndexedInterestRateField();

    /**
     * 30 day average interest rate 9999V99999999.
     */
    private final InterestRate30DayField interestRate30Day = new InterestRate30DayField();

    /**
     * 90 day average interest rate 9999V99999999.
     */
    private final InterestRate90DayField interestRate90Day = new InterestRate90DayField();

    /**
     * 180 day average interest rate 9999V99999999.
     */
    private final InterestRate180DayField interestRate180Day = new InterestRate180DayField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(baseDate, disclosureType, disclosureDate, rfr, indexedInterestRate, interestRate30Day, interestRate90Day, interestRate180Day, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Risk Free Reference rate Base Date.
     *
     * @return the BaseDate field
     */
    public BaseDateField baseDate() {
        return baseDate;
    }

    /**
     * 1: Periodic disclosure 2 or more: Occasional disclosure.
     *
     * @return the DisclosureType field
     */
    public DisclosureTypeField disclosureType() {
        return disclosureType;
    }

    /**
     * Disclosure date.
     *
     * @return the DisclosureDate field
     */
    public DisclosureDateField disclosureDate() {
        return disclosureDate;
    }

    /**
     * 999V999999 Based on the previous business day(RP settlement date) of the disclosure date.
     *
     * @return the Rfr field
     */
    public RfrField rfr() {
        return rfr;
    }

    /**
     * Indexed interest rate 9999V99999999.
     *
     * @return the IndexedInterestRate field
     */
    public IndexedInterestRateField indexedInterestRate() {
        return indexedInterestRate;
    }

    /**
     * 30 day average interest rate 9999V99999999.
     *
     * @return the InterestRate30Day field
     */
    public InterestRate30DayField interestRate30Day() {
        return interestRate30Day;
    }

    /**
     * 90 day average interest rate 9999V99999999.
     *
     * @return the InterestRate90Day field
     */
    public InterestRate90DayField interestRate90Day() {
        return interestRate90Day;
    }

    /**
     * 180 day average interest rate 9999V99999999.
     *
     * @return the InterestRate180Day field
     */
    public InterestRate180DayField interestRate180Day() {
        return interestRate180Day;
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
        if (!baseDate.parse(data, cursor)) {
            return false;
        }
        cursor += BaseDateField.BYTE_LENGTH;
        if (!disclosureType.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosureTypeField.BYTE_LENGTH;
        if (!disclosureDate.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosureDateField.BYTE_LENGTH;
        if (!rfr.parse(data, cursor)) {
            return false;
        }
        cursor += RfrField.BYTE_LENGTH;
        if (!indexedInterestRate.parse(data, cursor)) {
            return false;
        }
        cursor += IndexedInterestRateField.BYTE_LENGTH;
        if (!interestRate30Day.parse(data, cursor)) {
            return false;
        }
        cursor += InterestRate30DayField.BYTE_LENGTH;
        if (!interestRate90Day.parse(data, cursor)) {
            return false;
        }
        cursor += InterestRate90DayField.BYTE_LENGTH;
        if (!interestRate180Day.parse(data, cursor)) {
            return false;
        }
        cursor += InterestRate180DayField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = baseDate.encode(data, cursor);
        cursor = disclosureType.encode(data, cursor);
        cursor = disclosureDate.encode(data, cursor);
        cursor = rfr.encode(data, cursor);
        cursor = indexedInterestRate.encode(data, cursor);
        cursor = interestRate30Day.encode(data, cursor);
        cursor = interestRate90Day.encode(data, cursor);
        cursor = interestRate180Day.encode(data, cursor);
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
            case "BaseDate" -> Optional.of(baseDate);
            case "DisclosureType" -> Optional.of(disclosureType);
            case "DisclosureDate" -> Optional.of(disclosureDate);
            case "Rfr" -> Optional.of(rfr);
            case "IndexedInterestRate" -> Optional.of(indexedInterestRate);
            case "InterestRate30Day" -> Optional.of(interestRate30Day);
            case "InterestRate90Day" -> Optional.of(interestRate90Day);
            case "InterestRate180Day" -> Optional.of(interestRate180Day);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DailyDisclosedRfrMessage message)) {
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
        if (!(other instanceof DailyDisclosedRfrMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
