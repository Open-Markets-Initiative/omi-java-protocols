package omi.koscom.mdcsrealtime.bonda.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ContentsOfUnderlyingAssetField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ElsCondition1Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ElsCondition2Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.EnglishIssueNameField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IssueNameLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ReasonForExercisingACallField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ReasonForExercisingAPutField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TransmissionDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.UnusualIssuanceConditionField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.PrintOptions;

/**
 * Represents the BondsIsinInformationTextMessage message from the BondA protocol.
 *
 * <p>Bonds ISIN Information TEXT (IFMSRID0040) — Bonds A. Free-form text fields: issue name, conditions, ELS conditions.</p>
 */
public final class BondsIsinInformationTextMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 649;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bonds Isin Information Text Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Transmission Date
     */
    private final TransmissionDateField transmissionDate = new TransmissionDateField();

    /**
     * Issue Name
     */
    private final IssueNameLongField issueNameLong = new IssueNameLongField();

    /**
     * English Issue Name
     */
    private final EnglishIssueNameField englishIssueName = new EnglishIssueNameField();

    /**
     * Unusual Issuance Condition
     */
    private final UnusualIssuanceConditionField unusualIssuanceCondition = new UnusualIssuanceConditionField();

    /**
     * Reason for Exercising a Call
     */
    private final ReasonForExercisingACallField reasonForExercisingACall = new ReasonForExercisingACallField();

    /**
     * Reason for Exercising a Put
     */
    private final ReasonForExercisingAPutField reasonForExercisingAPut = new ReasonForExercisingAPutField();

    /**
     * Contents of Underlying Asset
     */
    private final ContentsOfUnderlyingAssetField contentsOfUnderlyingAsset = new ContentsOfUnderlyingAssetField();

    /**
     * ELS Condition 1
     */
    private final ElsCondition1Field elsCondition1 = new ElsCondition1Field();

    /**
     * ELS Condition 2
     */
    private final ElsCondition2Field elsCondition2 = new ElsCondition2Field();

    /**
     * A keyword indicating the end of a message. (%HFF)
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, transmissionDate, issueNameLong, englishIssueName, unusualIssuanceCondition, reasonForExercisingACall, reasonForExercisingAPut, contentsOfUnderlyingAsset, elsCondition1, elsCondition2, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * ISIN Code
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Transmission Date
     *
     * @return the TransmissionDate field
     */
    public TransmissionDateField transmissionDate() {
        return transmissionDate;
    }

    /**
     * Issue Name
     *
     * @return the IssueNameLong field
     */
    public IssueNameLongField issueNameLong() {
        return issueNameLong;
    }

    /**
     * English Issue Name
     *
     * @return the EnglishIssueName field
     */
    public EnglishIssueNameField englishIssueName() {
        return englishIssueName;
    }

    /**
     * Unusual Issuance Condition
     *
     * @return the UnusualIssuanceCondition field
     */
    public UnusualIssuanceConditionField unusualIssuanceCondition() {
        return unusualIssuanceCondition;
    }

    /**
     * Reason for Exercising a Call
     *
     * @return the ReasonForExercisingACall field
     */
    public ReasonForExercisingACallField reasonForExercisingACall() {
        return reasonForExercisingACall;
    }

    /**
     * Reason for Exercising a Put
     *
     * @return the ReasonForExercisingAPut field
     */
    public ReasonForExercisingAPutField reasonForExercisingAPut() {
        return reasonForExercisingAPut;
    }

    /**
     * Contents of Underlying Asset
     *
     * @return the ContentsOfUnderlyingAsset field
     */
    public ContentsOfUnderlyingAssetField contentsOfUnderlyingAsset() {
        return contentsOfUnderlyingAsset;
    }

    /**
     * ELS Condition 1
     *
     * @return the ElsCondition1 field
     */
    public ElsCondition1Field elsCondition1() {
        return elsCondition1;
    }

    /**
     * ELS Condition 2
     *
     * @return the ElsCondition2 field
     */
    public ElsCondition2Field elsCondition2() {
        return elsCondition2;
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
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
        if (!transmissionDate.parse(data, cursor)) {
            return false;
        }
        cursor += TransmissionDateField.BYTE_LENGTH;
        if (!issueNameLong.parse(data, cursor)) {
            return false;
        }
        cursor += IssueNameLongField.BYTE_LENGTH;
        if (!englishIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += EnglishIssueNameField.BYTE_LENGTH;
        if (!unusualIssuanceCondition.parse(data, cursor)) {
            return false;
        }
        cursor += UnusualIssuanceConditionField.BYTE_LENGTH;
        if (!reasonForExercisingACall.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonForExercisingACallField.BYTE_LENGTH;
        if (!reasonForExercisingAPut.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonForExercisingAPutField.BYTE_LENGTH;
        if (!contentsOfUnderlyingAsset.parse(data, cursor)) {
            return false;
        }
        cursor += ContentsOfUnderlyingAssetField.BYTE_LENGTH;
        if (!elsCondition1.parse(data, cursor)) {
            return false;
        }
        cursor += ElsCondition1Field.BYTE_LENGTH;
        if (!elsCondition2.parse(data, cursor)) {
            return false;
        }
        cursor += ElsCondition2Field.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = transmissionDate.encode(data, cursor);
        cursor = issueNameLong.encode(data, cursor);
        cursor = englishIssueName.encode(data, cursor);
        cursor = unusualIssuanceCondition.encode(data, cursor);
        cursor = reasonForExercisingACall.encode(data, cursor);
        cursor = reasonForExercisingAPut.encode(data, cursor);
        cursor = contentsOfUnderlyingAsset.encode(data, cursor);
        cursor = elsCondition1.encode(data, cursor);
        cursor = elsCondition2.encode(data, cursor);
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
            case "TransmissionDate" -> Optional.of(transmissionDate);
            case "IssueNameLong" -> Optional.of(issueNameLong);
            case "EnglishIssueName" -> Optional.of(englishIssueName);
            case "UnusualIssuanceCondition" -> Optional.of(unusualIssuanceCondition);
            case "ReasonForExercisingACall" -> Optional.of(reasonForExercisingACall);
            case "ReasonForExercisingAPut" -> Optional.of(reasonForExercisingAPut);
            case "ContentsOfUnderlyingAsset" -> Optional.of(contentsOfUnderlyingAsset);
            case "ElsCondition1" -> Optional.of(elsCondition1);
            case "ElsCondition2" -> Optional.of(elsCondition2);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondsIsinInformationTextMessage message)) {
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
        if (!(other instanceof BondsIsinInformationTextMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
