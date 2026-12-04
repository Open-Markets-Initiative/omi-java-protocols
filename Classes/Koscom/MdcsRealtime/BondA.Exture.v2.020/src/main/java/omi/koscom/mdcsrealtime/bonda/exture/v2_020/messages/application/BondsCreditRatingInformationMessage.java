package omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CreditRatingAgencyCodeNo1Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CreditRatingAgencyCodeNo2Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CreditRatingAgencyCodeNo3Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CreditRatingAgencyCodeNo4Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CreditRatingPerAgencyCodeNo1Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CreditRatingPerAgencyCodeNo2Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CreditRatingPerAgencyCodeNo3Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CreditRatingPerAgencyCodeNo4Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.SfRatings1Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.SfRatings2Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.SfRatings3Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.SfRatings4Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.TransmissionDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.PrintOptions;

/**
 * Represents the BondsCreditRatingInformationMessage message from the BondA protocol.
 *
 * <p>Bonds Credit Rating Information.</p>
 */
public final class BondsCreditRatingInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bonds Credit Rating Information Message";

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
     * Credit Rating Agency_Code no. 1.
     */
    private final CreditRatingAgencyCodeNo1Field creditRatingAgencyCodeNo1 = new CreditRatingAgencyCodeNo1Field();

    /**
     * Credit Rating Per Agency_Code no. 1.
     */
    private final CreditRatingPerAgencyCodeNo1Field creditRatingPerAgencyCodeNo1 = new CreditRatingPerAgencyCodeNo1Field();

    /**
     * SF Ratings 1.
     */
    private final SfRatings1Field sfRatings1 = new SfRatings1Field();

    /**
     * Credit Rating Agency_Code no. 2.
     */
    private final CreditRatingAgencyCodeNo2Field creditRatingAgencyCodeNo2 = new CreditRatingAgencyCodeNo2Field();

    /**
     * Credit Rating Per Agency_Code no. 2.
     */
    private final CreditRatingPerAgencyCodeNo2Field creditRatingPerAgencyCodeNo2 = new CreditRatingPerAgencyCodeNo2Field();

    /**
     * SF Ratings 2.
     */
    private final SfRatings2Field sfRatings2 = new SfRatings2Field();

    /**
     * Credit Rating Agency_Code no. 3.
     */
    private final CreditRatingAgencyCodeNo3Field creditRatingAgencyCodeNo3 = new CreditRatingAgencyCodeNo3Field();

    /**
     * Credit Rating Per Agency_Code no. 3.
     */
    private final CreditRatingPerAgencyCodeNo3Field creditRatingPerAgencyCodeNo3 = new CreditRatingPerAgencyCodeNo3Field();

    /**
     * SF Ratings 3.
     */
    private final SfRatings3Field sfRatings3 = new SfRatings3Field();

    /**
     * Credit Rating Agency_Code no. 4.
     */
    private final CreditRatingAgencyCodeNo4Field creditRatingAgencyCodeNo4 = new CreditRatingAgencyCodeNo4Field();

    /**
     * Credit Rating Per Agency_Code no. 4.
     */
    private final CreditRatingPerAgencyCodeNo4Field creditRatingPerAgencyCodeNo4 = new CreditRatingPerAgencyCodeNo4Field();

    /**
     * SF Ratings 4.
     */
    private final SfRatings4Field sfRatings4 = new SfRatings4Field();

    /**
     * A keyword indicating the end of a message. (%HFF)
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, transmissionDate, creditRatingAgencyCodeNo1, creditRatingPerAgencyCodeNo1, sfRatings1, creditRatingAgencyCodeNo2, creditRatingPerAgencyCodeNo2, sfRatings2, creditRatingAgencyCodeNo3, creditRatingPerAgencyCodeNo3, sfRatings3, creditRatingAgencyCodeNo4, creditRatingPerAgencyCodeNo4, sfRatings4, endKeyword);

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
     * Credit Rating Agency_Code no. 1.
     *
     * @return the CreditRatingAgencyCodeNo1 field
     */
    public CreditRatingAgencyCodeNo1Field creditRatingAgencyCodeNo1() {
        return creditRatingAgencyCodeNo1;
    }

    /**
     * Credit Rating Per Agency_Code no. 1.
     *
     * @return the CreditRatingPerAgencyCodeNo1 field
     */
    public CreditRatingPerAgencyCodeNo1Field creditRatingPerAgencyCodeNo1() {
        return creditRatingPerAgencyCodeNo1;
    }

    /**
     * SF Ratings 1.
     *
     * @return the SfRatings1 field
     */
    public SfRatings1Field sfRatings1() {
        return sfRatings1;
    }

    /**
     * Credit Rating Agency_Code no. 2.
     *
     * @return the CreditRatingAgencyCodeNo2 field
     */
    public CreditRatingAgencyCodeNo2Field creditRatingAgencyCodeNo2() {
        return creditRatingAgencyCodeNo2;
    }

    /**
     * Credit Rating Per Agency_Code no. 2.
     *
     * @return the CreditRatingPerAgencyCodeNo2 field
     */
    public CreditRatingPerAgencyCodeNo2Field creditRatingPerAgencyCodeNo2() {
        return creditRatingPerAgencyCodeNo2;
    }

    /**
     * SF Ratings 2.
     *
     * @return the SfRatings2 field
     */
    public SfRatings2Field sfRatings2() {
        return sfRatings2;
    }

    /**
     * Credit Rating Agency_Code no. 3.
     *
     * @return the CreditRatingAgencyCodeNo3 field
     */
    public CreditRatingAgencyCodeNo3Field creditRatingAgencyCodeNo3() {
        return creditRatingAgencyCodeNo3;
    }

    /**
     * Credit Rating Per Agency_Code no. 3.
     *
     * @return the CreditRatingPerAgencyCodeNo3 field
     */
    public CreditRatingPerAgencyCodeNo3Field creditRatingPerAgencyCodeNo3() {
        return creditRatingPerAgencyCodeNo3;
    }

    /**
     * SF Ratings 3.
     *
     * @return the SfRatings3 field
     */
    public SfRatings3Field sfRatings3() {
        return sfRatings3;
    }

    /**
     * Credit Rating Agency_Code no. 4.
     *
     * @return the CreditRatingAgencyCodeNo4 field
     */
    public CreditRatingAgencyCodeNo4Field creditRatingAgencyCodeNo4() {
        return creditRatingAgencyCodeNo4;
    }

    /**
     * Credit Rating Per Agency_Code no. 4.
     *
     * @return the CreditRatingPerAgencyCodeNo4 field
     */
    public CreditRatingPerAgencyCodeNo4Field creditRatingPerAgencyCodeNo4() {
        return creditRatingPerAgencyCodeNo4;
    }

    /**
     * SF Ratings 4.
     *
     * @return the SfRatings4 field
     */
    public SfRatings4Field sfRatings4() {
        return sfRatings4;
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
        if (!creditRatingAgencyCodeNo1.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingAgencyCodeNo1Field.BYTE_LENGTH;
        if (!creditRatingPerAgencyCodeNo1.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingPerAgencyCodeNo1Field.BYTE_LENGTH;
        if (!sfRatings1.parse(data, cursor)) {
            return false;
        }
        cursor += SfRatings1Field.BYTE_LENGTH;
        if (!creditRatingAgencyCodeNo2.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingAgencyCodeNo2Field.BYTE_LENGTH;
        if (!creditRatingPerAgencyCodeNo2.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingPerAgencyCodeNo2Field.BYTE_LENGTH;
        if (!sfRatings2.parse(data, cursor)) {
            return false;
        }
        cursor += SfRatings2Field.BYTE_LENGTH;
        if (!creditRatingAgencyCodeNo3.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingAgencyCodeNo3Field.BYTE_LENGTH;
        if (!creditRatingPerAgencyCodeNo3.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingPerAgencyCodeNo3Field.BYTE_LENGTH;
        if (!sfRatings3.parse(data, cursor)) {
            return false;
        }
        cursor += SfRatings3Field.BYTE_LENGTH;
        if (!creditRatingAgencyCodeNo4.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingAgencyCodeNo4Field.BYTE_LENGTH;
        if (!creditRatingPerAgencyCodeNo4.parse(data, cursor)) {
            return false;
        }
        cursor += CreditRatingPerAgencyCodeNo4Field.BYTE_LENGTH;
        if (!sfRatings4.parse(data, cursor)) {
            return false;
        }
        cursor += SfRatings4Field.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = transmissionDate.encode(data, cursor);
        cursor = creditRatingAgencyCodeNo1.encode(data, cursor);
        cursor = creditRatingPerAgencyCodeNo1.encode(data, cursor);
        cursor = sfRatings1.encode(data, cursor);
        cursor = creditRatingAgencyCodeNo2.encode(data, cursor);
        cursor = creditRatingPerAgencyCodeNo2.encode(data, cursor);
        cursor = sfRatings2.encode(data, cursor);
        cursor = creditRatingAgencyCodeNo3.encode(data, cursor);
        cursor = creditRatingPerAgencyCodeNo3.encode(data, cursor);
        cursor = sfRatings3.encode(data, cursor);
        cursor = creditRatingAgencyCodeNo4.encode(data, cursor);
        cursor = creditRatingPerAgencyCodeNo4.encode(data, cursor);
        cursor = sfRatings4.encode(data, cursor);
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
            case "CreditRatingAgencyCodeNo1" -> Optional.of(creditRatingAgencyCodeNo1);
            case "CreditRatingPerAgencyCodeNo1" -> Optional.of(creditRatingPerAgencyCodeNo1);
            case "SfRatings1" -> Optional.of(sfRatings1);
            case "CreditRatingAgencyCodeNo2" -> Optional.of(creditRatingAgencyCodeNo2);
            case "CreditRatingPerAgencyCodeNo2" -> Optional.of(creditRatingPerAgencyCodeNo2);
            case "SfRatings2" -> Optional.of(sfRatings2);
            case "CreditRatingAgencyCodeNo3" -> Optional.of(creditRatingAgencyCodeNo3);
            case "CreditRatingPerAgencyCodeNo3" -> Optional.of(creditRatingPerAgencyCodeNo3);
            case "SfRatings3" -> Optional.of(sfRatings3);
            case "CreditRatingAgencyCodeNo4" -> Optional.of(creditRatingAgencyCodeNo4);
            case "CreditRatingPerAgencyCodeNo4" -> Optional.of(creditRatingPerAgencyCodeNo4);
            case "SfRatings4" -> Optional.of(sfRatings4);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondsCreditRatingInformationMessage message)) {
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
        if (!(other instanceof BondsCreditRatingInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
