package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BasePriceOfClearingMarginsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BasePriceOfClearingMarginsTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.SettlementPriceAfterExercisingAnOptionField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TypeCodeOfSettlementPriceAfterExercisingAnOptionField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.PrintOptions;

/**
 * Represents the OptionsBasePriceOfClearingMarginsMessage message from the NightDerivatives protocol.
 *
 * <p>Options Base Price of Clearing Margins. Base price used for margin calculation.</p>
 */
public final class OptionsBasePriceOfClearingMarginsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Options Base Price Of Clearing Margins Message";

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Base Price of Clearing Margins.
     */
    private final BasePriceOfClearingMarginsField basePriceOfClearingMargins = new BasePriceOfClearingMarginsField();

    /**
     * 10: No BPMM 11: Today's Closing Price (regular price) 12: Today's quote with no trade (a quote with no trade made after trade) 13: Previous day’s BPMM (no closing price after trade) 14: Today’s theore.
     */
    private final BasePriceOfClearingMarginsTypeCodeField basePriceOfClearingMarginsTypeCode = new BasePriceOfClearingMarginsTypeCodeField();

    /**
     * Settlement Price after Exercising an Option.
     */
    private final SettlementPriceAfterExercisingAnOptionField settlementPriceAfterExercisingAnOption = new SettlementPriceAfterExercisingAnOptionField();

    /**
     * Type Code of Settlement Price after Exercising an Option 1: KOSPI200 Closing Price Index 2: No KOSPI200 3: Sprecial Quotation 4: Adjusted closing price 5: closing price on the recent day.
     */
    private final TypeCodeOfSettlementPriceAfterExercisingAnOptionField typeCodeOfSettlementPriceAfterExercisingAnOption = new TypeCodeOfSettlementPriceAfterExercisingAnOptionField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, aDesignatedNumberForAnIssue, basePriceOfClearingMargins, basePriceOfClearingMarginsTypeCode, settlementPriceAfterExercisingAnOption, typeCodeOfSettlementPriceAfterExercisingAnOption, endKeyword);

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
     * Base Price of Clearing Margins.
     *
     * @return the BasePriceOfClearingMargins field
     */
    public BasePriceOfClearingMarginsField basePriceOfClearingMargins() {
        return basePriceOfClearingMargins;
    }

    /**
     * 10: No BPMM 11: Today's Closing Price (regular price) 12: Today's quote with no trade (a quote with no trade made after trade) 13: Previous day’s BPMM (no closing price after trade) 14: Today’s theore.
     *
     * @return the BasePriceOfClearingMarginsTypeCode field
     */
    public BasePriceOfClearingMarginsTypeCodeField basePriceOfClearingMarginsTypeCode() {
        return basePriceOfClearingMarginsTypeCode;
    }

    /**
     * Settlement Price after Exercising an Option.
     *
     * @return the SettlementPriceAfterExercisingAnOption field
     */
    public SettlementPriceAfterExercisingAnOptionField settlementPriceAfterExercisingAnOption() {
        return settlementPriceAfterExercisingAnOption;
    }

    /**
     * Type Code of Settlement Price after Exercising an Option 1: KOSPI200 Closing Price Index 2: No KOSPI200 3: Sprecial Quotation 4: Adjusted closing price 5: closing price on the recent day.
     *
     * @return the TypeCodeOfSettlementPriceAfterExercisingAnOption field
     */
    public TypeCodeOfSettlementPriceAfterExercisingAnOptionField typeCodeOfSettlementPriceAfterExercisingAnOption() {
        return typeCodeOfSettlementPriceAfterExercisingAnOption;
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
        if (!basePriceOfClearingMargins.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceOfClearingMarginsField.BYTE_LENGTH;
        if (!basePriceOfClearingMarginsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceOfClearingMarginsTypeCodeField.BYTE_LENGTH;
        if (!settlementPriceAfterExercisingAnOption.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPriceAfterExercisingAnOptionField.BYTE_LENGTH;
        if (!typeCodeOfSettlementPriceAfterExercisingAnOption.parse(data, cursor)) {
            return false;
        }
        cursor += TypeCodeOfSettlementPriceAfterExercisingAnOptionField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = basePriceOfClearingMargins.encode(data, cursor);
        cursor = basePriceOfClearingMarginsTypeCode.encode(data, cursor);
        cursor = settlementPriceAfterExercisingAnOption.encode(data, cursor);
        cursor = typeCodeOfSettlementPriceAfterExercisingAnOption.encode(data, cursor);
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
            case "BasePriceOfClearingMargins" -> Optional.of(basePriceOfClearingMargins);
            case "BasePriceOfClearingMarginsTypeCode" -> Optional.of(basePriceOfClearingMarginsTypeCode);
            case "SettlementPriceAfterExercisingAnOption" -> Optional.of(settlementPriceAfterExercisingAnOption);
            case "TypeCodeOfSettlementPriceAfterExercisingAnOption" -> Optional.of(typeCodeOfSettlementPriceAfterExercisingAnOption);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OptionsBasePriceOfClearingMarginsMessage message)) {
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
        if (!(other instanceof OptionsBasePriceOfClearingMarginsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
