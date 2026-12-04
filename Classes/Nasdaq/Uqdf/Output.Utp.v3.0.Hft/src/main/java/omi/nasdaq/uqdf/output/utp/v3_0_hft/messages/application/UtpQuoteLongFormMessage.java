package omi.nasdaq.uqdf.output.utp.v3_0_hft.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.AskPriceLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.AskSizeLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.BidPriceLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.BidSizeLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.FinraAdfMpidAppendageIndicatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.LuldBboIndicatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.LuldNationalBboIndicatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.NbboAppendageIndicatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.QuoteConditionField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.RetailInterestIndicatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.SipGeneratedUpdateFlagField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.SymbolLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.TimestampField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.structs.NationalBboAppendageLongForm;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.structs.NationalBboAppendageShortForm;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.types.Field;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.types.Message;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.types.PrintOptions;

/**
 * Represents the UtpQuoteLongFormMessage message from the Output protocol.
 *
 * <p>Long-format UTP Quotation Message. To be retired with the Odd Lot Release on April 27, 2026.</p>
 */
public final class UtpQuoteLongFormMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 50;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Utp Quote Long Form Message";

    /**
     * FINRA Timestamp, nanoseconds since Epoch. Set to 0 if from an exchange
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Security symbol
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Bid Price, 6 implied decimal places
     */
    private final BidPriceLongField bidPriceLong = new BidPriceLongField();

    /**
     * Bid Size, in number of actual shares
     */
    private final BidSizeLongField bidSizeLong = new BidSizeLongField();

    /**
     * Ask Price, 6 implied decimal places
     */
    private final AskPriceLongField askPriceLong = new AskPriceLongField();

    /**
     * Ask Size, in number of actual shares
     */
    private final AskSizeLongField askSizeLong = new AskSizeLongField();

    /**
     * Quote Condition Code
     */
    private final QuoteConditionField quoteCondition = new QuoteConditionField();

    /**
     * Indicates if the message is the result of a SIP-generated transaction
     */
    private final SipGeneratedUpdateFlagField sipGeneratedUpdateFlag = new SipGeneratedUpdateFlagField();

    /**
     * LULD BBO Indicator
     */
    private final LuldBboIndicatorField luldBboIndicator = new LuldBboIndicatorField();

    /**
     * Retail Interest Code
     */
    private final RetailInterestIndicatorField retailInterestIndicator = new RetailInterestIndicatorField();

    /**
     * NBBO Appendage Indicator
     */
    private final NbboAppendageIndicatorField nbboAppendageIndicator = new NbboAppendageIndicatorField();

    /**
     * LULD National BBO Indicator
     */
    private final LuldNationalBboIndicatorField luldNationalBboIndicator = new LuldNationalBboIndicatorField();

    /**
     * FINRA ADF MPID Appendage Indicator
     */
    private final FinraAdfMpidAppendageIndicatorField finraAdfMpidAppendageIndicator = new FinraAdfMpidAppendageIndicatorField();

    /**
     * National BBO Appendage Short-form
     */
    private final NationalBboAppendageShortForm nationalBboAppendageShortForm = new NationalBboAppendageShortForm();

    /**
     * National BBO Appendage Long-form
     */
    private final NationalBboAppendageLongForm nationalBboAppendageLongForm = new NationalBboAppendageLongForm();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, symbolLong, bidPriceLong, bidSizeLong, askPriceLong, askSizeLong, quoteCondition, sipGeneratedUpdateFlag, luldBboIndicator, retailInterestIndicator, nbboAppendageIndicator, luldNationalBboIndicator, finraAdfMpidAppendageIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * FINRA Timestamp, nanoseconds since Epoch. Set to 0 if from an exchange
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Security symbol
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * Bid Price, 6 implied decimal places
     *
     * @return the BidPriceLong field
     */
    public BidPriceLongField bidPriceLong() {
        return bidPriceLong;
    }

    /**
     * Bid Size, in number of actual shares
     *
     * @return the BidSizeLong field
     */
    public BidSizeLongField bidSizeLong() {
        return bidSizeLong;
    }

    /**
     * Ask Price, 6 implied decimal places
     *
     * @return the AskPriceLong field
     */
    public AskPriceLongField askPriceLong() {
        return askPriceLong;
    }

    /**
     * Ask Size, in number of actual shares
     *
     * @return the AskSizeLong field
     */
    public AskSizeLongField askSizeLong() {
        return askSizeLong;
    }

    /**
     * Quote Condition Code
     *
     * @return the QuoteCondition field
     */
    public QuoteConditionField quoteCondition() {
        return quoteCondition;
    }

    /**
     * Indicates if the message is the result of a SIP-generated transaction
     *
     * @return the SipGeneratedUpdateFlag field
     */
    public SipGeneratedUpdateFlagField sipGeneratedUpdateFlag() {
        return sipGeneratedUpdateFlag;
    }

    /**
     * LULD BBO Indicator
     *
     * @return the LuldBboIndicator field
     */
    public LuldBboIndicatorField luldBboIndicator() {
        return luldBboIndicator;
    }

    /**
     * Retail Interest Code
     *
     * @return the RetailInterestIndicator field
     */
    public RetailInterestIndicatorField retailInterestIndicator() {
        return retailInterestIndicator;
    }

    /**
     * NBBO Appendage Indicator
     *
     * @return the NbboAppendageIndicator field
     */
    public NbboAppendageIndicatorField nbboAppendageIndicator() {
        return nbboAppendageIndicator;
    }

    /**
     * LULD National BBO Indicator
     *
     * @return the LuldNationalBboIndicator field
     */
    public LuldNationalBboIndicatorField luldNationalBboIndicator() {
        return luldNationalBboIndicator;
    }

    /**
     * FINRA ADF MPID Appendage Indicator
     *
     * @return the FinraAdfMpidAppendageIndicator field
     */
    public FinraAdfMpidAppendageIndicatorField finraAdfMpidAppendageIndicator() {
        return finraAdfMpidAppendageIndicator;
    }

    /**
     * National BBO Appendage Short-form
     *
     * @return the NationalBboAppendageShortForm record
     */
    public NationalBboAppendageShortForm nationalBboAppendageShortForm() {
        return nationalBboAppendageShortForm;
    }

    /**
     * National BBO Appendage Long-form
     *
     * @return the NationalBboAppendageLongForm record
     */
    public NationalBboAppendageLongForm nationalBboAppendageLongForm() {
        return nationalBboAppendageLongForm;
    }

    /**
     * Returns whether the fields before the NationalBboAppendageShortForm put it on the wire.
     *
     * <p>Decode reads the NationalBboAppendageShortForm where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBboAppendageShortForm is on the wire
     */
    public boolean nationalBboAppendageShortFormPresent() {
        return nbboAppendageIndicator.rawValue() == '2';
    }

    /**
     * Returns whether the fields before the NationalBboAppendageLongForm put it on the wire.
     *
     * <p>Decode reads the NationalBboAppendageLongForm where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBboAppendageLongForm is on the wire
     */
    public boolean nationalBboAppendageLongFormPresent() {
        return nbboAppendageIndicator.rawValue() == '3';
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + (nationalBboAppendageShortFormPresent() ? nationalBboAppendageShortForm.byteLength() : 0) + (nationalBboAppendageLongFormPresent() ? nationalBboAppendageLongForm.byteLength() : 0);
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(timestampField.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!bidPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceLongField.BYTE_LENGTH;
        if (!bidSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeLongField.BYTE_LENGTH;
        if (!askPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceLongField.BYTE_LENGTH;
        if (!askSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeLongField.BYTE_LENGTH;
        if (!quoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteConditionField.BYTE_LENGTH;
        if (!sipGeneratedUpdateFlag.parse(data, cursor)) {
            return false;
        }
        cursor += SipGeneratedUpdateFlagField.BYTE_LENGTH;
        if (!luldBboIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LuldBboIndicatorField.BYTE_LENGTH;
        if (!retailInterestIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RetailInterestIndicatorField.BYTE_LENGTH;
        if (!nbboAppendageIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += NbboAppendageIndicatorField.BYTE_LENGTH;
        if (!luldNationalBboIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LuldNationalBboIndicatorField.BYTE_LENGTH;
        if (!finraAdfMpidAppendageIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += FinraAdfMpidAppendageIndicatorField.BYTE_LENGTH;
        if (nationalBboAppendageShortFormPresent()) {
            if (!nationalBboAppendageShortForm.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBboAppendageShortForm.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (nationalBboAppendageLongFormPresent()) {
            if (!nationalBboAppendageLongForm.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBboAppendageLongForm.byteLength();
        }

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = bidPriceLong.encode(data, cursor);
        cursor = bidSizeLong.encode(data, cursor);
        cursor = askPriceLong.encode(data, cursor);
        cursor = askSizeLong.encode(data, cursor);
        cursor = quoteCondition.encode(data, cursor);
        cursor = sipGeneratedUpdateFlag.encode(data, cursor);
        cursor = luldBboIndicator.encode(data, cursor);
        cursor = retailInterestIndicator.encode(data, cursor);
        cursor = nbboAppendageIndicator.encode(data, cursor);
        cursor = luldNationalBboIndicator.encode(data, cursor);
        cursor = finraAdfMpidAppendageIndicator.encode(data, cursor);
        if (nationalBboAppendageShortFormPresent()) {
            cursor = nationalBboAppendageShortForm.encode(data, cursor);
        }
        if (nationalBboAppendageLongFormPresent()) {
            cursor = nationalBboAppendageLongForm.encode(data, cursor);
        }
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        nationalBboAppendageShortForm.clear();
        nationalBboAppendageLongForm.clear();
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
        if (nationalBboAppendageShortFormPresent() && !nationalBboAppendageShortForm.isRecognized()) {
            return false;
        }
        return !nationalBboAppendageLongFormPresent() || nationalBboAppendageLongForm.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (nationalBboAppendageShortFormPresent() && !nationalBboAppendageShortForm.isValid()) {
            return false;
        }
        if (nationalBboAppendageLongFormPresent() && !nationalBboAppendageLongForm.isValid()) {
            return false;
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
            case "Timestamp" -> Optional.of(timestampField);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "BidPriceLong" -> Optional.of(bidPriceLong);
            case "BidSizeLong" -> Optional.of(bidSizeLong);
            case "AskPriceLong" -> Optional.of(askPriceLong);
            case "AskSizeLong" -> Optional.of(askSizeLong);
            case "QuoteCondition" -> Optional.of(quoteCondition);
            case "SipGeneratedUpdateFlag" -> Optional.of(sipGeneratedUpdateFlag);
            case "LuldBboIndicator" -> Optional.of(luldBboIndicator);
            case "RetailInterestIndicator" -> Optional.of(retailInterestIndicator);
            case "NbboAppendageIndicator" -> Optional.of(nbboAppendageIndicator);
            case "LuldNationalBboIndicator" -> Optional.of(luldNationalBboIndicator);
            case "FinraAdfMpidAppendageIndicator" -> Optional.of(finraAdfMpidAppendageIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof UtpQuoteLongFormMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(nationalBboAppendageShortForm.diffFields(message.nationalBboAppendageShortForm));
        changed.addAll(nationalBboAppendageLongForm.diffFields(message.nationalBboAppendageLongForm));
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
            if (nationalBboAppendageShortFormPresent()) {
                builder.append(", ");
                nationalBboAppendageShortForm.toFormattedString(builder, options);
            }
            if (nationalBboAppendageLongFormPresent()) {
                builder.append(", ");
                nationalBboAppendageLongForm.toFormattedString(builder, options);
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
        if (nationalBboAppendageShortFormPresent()) {
            nationalBboAppendageShortForm.toFormattedString(builder, nested);
        }
        if (nationalBboAppendageLongFormPresent()) {
            nationalBboAppendageLongForm.toFormattedString(builder, nested);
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
        if (!(other instanceof UtpQuoteLongFormMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && nationalBboAppendageShortForm.equals(message.nationalBboAppendageShortForm) && nationalBboAppendageLongForm.equals(message.nationalBboAppendageLongForm);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, nationalBboAppendageShortForm, nationalBboAppendageLongForm);
    }
}
