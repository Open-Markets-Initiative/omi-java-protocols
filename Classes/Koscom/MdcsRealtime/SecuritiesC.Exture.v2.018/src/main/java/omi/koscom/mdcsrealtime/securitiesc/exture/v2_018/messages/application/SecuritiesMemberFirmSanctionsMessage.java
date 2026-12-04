package omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.fields.DisclosingDataTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.fields.DisclosureTimeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.fields.MemberFirmTrustPrincipalTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.fields.MemberNumberField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_018.types.PrintOptions;

/**
 * Represents the SecuritiesMemberFirmSanctionsMessage message from the SecuritiesC protocol.
 *
 * <p>Securities Member Firm Imposing/Lifting of Sanctions.</p>
 */
public final class SecuritiesMemberFirmSanctionsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Member Firm Sanctions Message";

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     */
    private final DisclosingDataTypeCodeField disclosingDataTypeCode = new DisclosingDataTypeCodeField();

    /**
     * The time to disclose market operation information and market measures for trade such as corrections for the previous day's notice, and today's notice.
     */
    private final DisclosureTimeField disclosureTime = new DisclosureTimeField();

    /**
     * A designated number for each member firm.
     */
    private final MemberNumberField memberNumber = new MemberNumberField();

    /**
     * Allowance or sanctions for member's trading. Bitwise operation. 1: Ask Trust 2: Ask Principal 4: Bid Trust 8: Bid Principal.
     */
    private final MemberFirmTrustPrincipalTypeCodeField memberFirmTrustPrincipalTypeCode = new MemberFirmTrustPrincipalTypeCodeField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, aDesignatedNumberForAnIssue, disclosingDataTypeCode, disclosureTime, memberNumber, memberFirmTrustPrincipalTypeCode, endKeyword);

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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     *
     * @return the DisclosingDataTypeCode field
     */
    public DisclosingDataTypeCodeField disclosingDataTypeCode() {
        return disclosingDataTypeCode;
    }

    /**
     * The time to disclose market operation information and market measures for trade such as corrections for the previous day's notice, and today's notice.
     *
     * @return the DisclosureTime field
     */
    public DisclosureTimeField disclosureTime() {
        return disclosureTime;
    }

    /**
     * A designated number for each member firm.
     *
     * @return the MemberNumber field
     */
    public MemberNumberField memberNumber() {
        return memberNumber;
    }

    /**
     * Allowance or sanctions for member's trading. Bitwise operation. 1: Ask Trust 2: Ask Principal 4: Bid Trust 8: Bid Principal.
     *
     * @return the MemberFirmTrustPrincipalTypeCode field
     */
    public MemberFirmTrustPrincipalTypeCodeField memberFirmTrustPrincipalTypeCode() {
        return memberFirmTrustPrincipalTypeCode;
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
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!disclosingDataTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosingDataTypeCodeField.BYTE_LENGTH;
        if (!disclosureTime.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosureTimeField.BYTE_LENGTH;
        if (!memberNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumberField.BYTE_LENGTH;
        if (!memberFirmTrustPrincipalTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += MemberFirmTrustPrincipalTypeCodeField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = disclosingDataTypeCode.encode(data, cursor);
        cursor = disclosureTime.encode(data, cursor);
        cursor = memberNumber.encode(data, cursor);
        cursor = memberFirmTrustPrincipalTypeCode.encode(data, cursor);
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
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "DisclosingDataTypeCode" -> Optional.of(disclosingDataTypeCode);
            case "DisclosureTime" -> Optional.of(disclosureTime);
            case "MemberNumber" -> Optional.of(memberNumber);
            case "MemberFirmTrustPrincipalTypeCode" -> Optional.of(memberFirmTrustPrincipalTypeCode);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesMemberFirmSanctionsMessage message)) {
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
        if (!(other instanceof SecuritiesMemberFirmSanctionsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
