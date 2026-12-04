package omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EarlyRedemptionAppraisalDateField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EarlyRedemptionBaseIndex1Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EarlyRedemptionBaseIndex2Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EarlyRedemptionCriteriaCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EarlyRedemptionPriceField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EarlyRepemptionPaymentDateField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EtnEarlyRedemptionPeriodField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesEtnEarlyRedemptionMessage message from the SecuritiesA protocol.
 *
 * <p>ETN Early Redemption Criteria reference.</p>
 */
public final class SecuritiesEtnEarlyRedemptionMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Etn Early Redemption Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * To identify the period of early redemption for loss protection ETN Available to choose only if ETN Early Redemption Possibility is [Y] ▦▦Code Values▦▦ 01: Permanent(everyday) 02: Every three months 03.
     */
    private final EtnEarlyRedemptionPeriodField etnEarlyRedemptionPeriod = new EtnEarlyRedemptionPeriodField();

    /**
     * Early Redemption Appraisal Date.
     */
    private final EarlyRedemptionAppraisalDateField earlyRedemptionAppraisalDate = new EarlyRedemptionAppraisalDateField();

    /**
     * Criteria-Relation Code between Early Redemption Base Index 1 and Early Redemption Base Index 2 In case of multiple criteria, the constraint is Base Index 1 &lt; Base Index 2 ▦▦Code Values▦▦ 1:Single Crit.
     */
    private final EarlyRedemptionCriteriaCodeField earlyRedemptionCriteriaCode = new EarlyRedemptionCriteriaCodeField();

    /**
     * Early Redemption_Base Index 1.
     */
    private final EarlyRedemptionBaseIndex1Field earlyRedemptionBaseIndex1 = new EarlyRedemptionBaseIndex1Field();

    /**
     * Early Redemption_Base Index 2.
     */
    private final EarlyRedemptionBaseIndex2Field earlyRedemptionBaseIndex2 = new EarlyRedemptionBaseIndex2Field();

    /**
     * Early Redemption Price.
     */
    private final EarlyRedemptionPriceField earlyRedemptionPrice = new EarlyRedemptionPriceField();

    /**
     * Early Repemption Payment Date.
     */
    private final EarlyRepemptionPaymentDateField earlyRepemptionPaymentDate = new EarlyRepemptionPaymentDateField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, etnEarlyRedemptionPeriod, earlyRedemptionAppraisalDate, earlyRedemptionCriteriaCode, earlyRedemptionBaseIndex1, earlyRedemptionBaseIndex2, earlyRedemptionPrice, earlyRepemptionPaymentDate, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * To identify the period of early redemption for loss protection ETN Available to choose only if ETN Early Redemption Possibility is [Y] ▦▦Code Values▦▦ 01: Permanent(everyday) 02: Every three months 03.
     *
     * @return the EtnEarlyRedemptionPeriod field
     */
    public EtnEarlyRedemptionPeriodField etnEarlyRedemptionPeriod() {
        return etnEarlyRedemptionPeriod;
    }

    /**
     * Early Redemption Appraisal Date.
     *
     * @return the EarlyRedemptionAppraisalDate field
     */
    public EarlyRedemptionAppraisalDateField earlyRedemptionAppraisalDate() {
        return earlyRedemptionAppraisalDate;
    }

    /**
     * Criteria-Relation Code between Early Redemption Base Index 1 and Early Redemption Base Index 2 In case of multiple criteria, the constraint is Base Index 1 &lt; Base Index 2 ▦▦Code Values▦▦ 1:Single Crit.
     *
     * @return the EarlyRedemptionCriteriaCode field
     */
    public EarlyRedemptionCriteriaCodeField earlyRedemptionCriteriaCode() {
        return earlyRedemptionCriteriaCode;
    }

    /**
     * Early Redemption_Base Index 1.
     *
     * @return the EarlyRedemptionBaseIndex1 field
     */
    public EarlyRedemptionBaseIndex1Field earlyRedemptionBaseIndex1() {
        return earlyRedemptionBaseIndex1;
    }

    /**
     * Early Redemption_Base Index 2.
     *
     * @return the EarlyRedemptionBaseIndex2 field
     */
    public EarlyRedemptionBaseIndex2Field earlyRedemptionBaseIndex2() {
        return earlyRedemptionBaseIndex2;
    }

    /**
     * Early Redemption Price.
     *
     * @return the EarlyRedemptionPrice field
     */
    public EarlyRedemptionPriceField earlyRedemptionPrice() {
        return earlyRedemptionPrice;
    }

    /**
     * Early Repemption Payment Date.
     *
     * @return the EarlyRepemptionPaymentDate field
     */
    public EarlyRepemptionPaymentDateField earlyRepemptionPaymentDate() {
        return earlyRepemptionPaymentDate;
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!etnEarlyRedemptionPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += EtnEarlyRedemptionPeriodField.BYTE_LENGTH;
        if (!earlyRedemptionAppraisalDate.parse(data, cursor)) {
            return false;
        }
        cursor += EarlyRedemptionAppraisalDateField.BYTE_LENGTH;
        if (!earlyRedemptionCriteriaCode.parse(data, cursor)) {
            return false;
        }
        cursor += EarlyRedemptionCriteriaCodeField.BYTE_LENGTH;
        if (!earlyRedemptionBaseIndex1.parse(data, cursor)) {
            return false;
        }
        cursor += EarlyRedemptionBaseIndex1Field.BYTE_LENGTH;
        if (!earlyRedemptionBaseIndex2.parse(data, cursor)) {
            return false;
        }
        cursor += EarlyRedemptionBaseIndex2Field.BYTE_LENGTH;
        if (!earlyRedemptionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += EarlyRedemptionPriceField.BYTE_LENGTH;
        if (!earlyRepemptionPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += EarlyRepemptionPaymentDateField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = etnEarlyRedemptionPeriod.encode(data, cursor);
        cursor = earlyRedemptionAppraisalDate.encode(data, cursor);
        cursor = earlyRedemptionCriteriaCode.encode(data, cursor);
        cursor = earlyRedemptionBaseIndex1.encode(data, cursor);
        cursor = earlyRedemptionBaseIndex2.encode(data, cursor);
        cursor = earlyRedemptionPrice.encode(data, cursor);
        cursor = earlyRepemptionPaymentDate.encode(data, cursor);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "IsinCode" -> Optional.of(isinCode);
            case "EtnEarlyRedemptionPeriod" -> Optional.of(etnEarlyRedemptionPeriod);
            case "EarlyRedemptionAppraisalDate" -> Optional.of(earlyRedemptionAppraisalDate);
            case "EarlyRedemptionCriteriaCode" -> Optional.of(earlyRedemptionCriteriaCode);
            case "EarlyRedemptionBaseIndex1" -> Optional.of(earlyRedemptionBaseIndex1);
            case "EarlyRedemptionBaseIndex2" -> Optional.of(earlyRedemptionBaseIndex2);
            case "EarlyRedemptionPrice" -> Optional.of(earlyRedemptionPrice);
            case "EarlyRepemptionPaymentDate" -> Optional.of(earlyRepemptionPaymentDate);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesEtnEarlyRedemptionMessage message)) {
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
        if (!(other instanceof SecuritiesEtnEarlyRedemptionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
