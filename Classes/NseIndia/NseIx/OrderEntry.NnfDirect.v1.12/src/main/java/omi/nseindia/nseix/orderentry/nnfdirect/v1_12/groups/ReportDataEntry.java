package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.CaLevel1Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.CaLevel2Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.ExpiryDate1Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.ExpiryDate2Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.HighPriceDiffField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.InstrumentName1Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.InstrumentName2Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.LastTradePriceDiffField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.LowPriceDiffField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.MktField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.NumOfContractsTrdField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.OpenPriceDiffField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.OptionType1Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.OptionType2Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.StrikePrice1Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.StrikePrice2Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.Symbol1Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.Symbol2Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.types.GroupEntry;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.types.PrintOptions;

/**
 * One entry of the ReportData repeating group.
 *
 * <p>REPORT_DATA</p>
 */
public final class ReportDataEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "ReportData";

    /**
     * Market type, one for the normal market
     */
    private final MktField mkt = new MktField();

    /**
     * Instrument name of the first leg
     */
    private final InstrumentName1Field instrumentName1 = new InstrumentName1Field();

    /**
     * Symbol of the first leg
     */
    private final Symbol1Field symbol1 = new Symbol1Field();

    /**
     * Expiry date of the first leg
     */
    private final ExpiryDate1Field expiryDate1 = new ExpiryDate1Field();

    /**
     * Strike price of the first leg
     */
    private final StrikePrice1Field strikePrice1 = new StrikePrice1Field();

    /**
     * Option type of the first leg
     */
    private final OptionType1Field optionType1 = new OptionType1Field();

    /**
     * Corporate action level of the first leg
     */
    private final CaLevel1Field caLevel1 = new CaLevel1Field();

    /**
     * Instrument name of the second leg
     */
    private final InstrumentName2Field instrumentName2 = new InstrumentName2Field();

    /**
     * Symbol of the second leg
     */
    private final Symbol2Field symbol2 = new Symbol2Field();

    /**
     * Expiry date of the second leg
     */
    private final ExpiryDate2Field expiryDate2 = new ExpiryDate2Field();

    /**
     * Strike price of the second leg
     */
    private final StrikePrice2Field strikePrice2 = new StrikePrice2Field();

    /**
     * Option type of the second leg
     */
    private final OptionType2Field optionType2 = new OptionType2Field();

    /**
     * Corporate action level of the second leg
     */
    private final CaLevel2Field caLevel2 = new CaLevel2Field();

    /**
     * Opening price of the combination
     */
    private final OpenPriceDiffField openPriceDiff = new OpenPriceDiffField();

    /**
     * High price of the combination
     */
    private final HighPriceDiffField highPriceDiff = new HighPriceDiffField();

    /**
     * Low price of the combination
     */
    private final LowPriceDiffField lowPriceDiff = new LowPriceDiffField();

    /**
     * Last traded price of the combination
     */
    private final LastTradePriceDiffField lastTradePriceDiff = new LastTradePriceDiffField();

    /**
     * Total number of contracts traded
     */
    private final NumOfContractsTrdField numOfContractsTrd = new NumOfContractsTrdField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(mkt, instrumentName1, symbol1, expiryDate1, strikePrice1, optionType1, caLevel1, instrumentName2, symbol2, expiryDate2, strikePrice2, optionType2, caLevel2, openPriceDiff, highPriceDiff, lowPriceDiff, lastTradePriceDiff, numOfContractsTrd);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market type, one for the normal market
     *
     * @return the Mkt field
     */
    public MktField mkt() {
        return mkt;
    }

    /**
     * Instrument name of the first leg
     *
     * @return the InstrumentName1 field
     */
    public InstrumentName1Field instrumentName1() {
        return instrumentName1;
    }

    /**
     * Symbol of the first leg
     *
     * @return the Symbol1 field
     */
    public Symbol1Field symbol1() {
        return symbol1;
    }

    /**
     * Expiry date of the first leg
     *
     * @return the ExpiryDate1 field
     */
    public ExpiryDate1Field expiryDate1() {
        return expiryDate1;
    }

    /**
     * Strike price of the first leg
     *
     * @return the StrikePrice1 field
     */
    public StrikePrice1Field strikePrice1() {
        return strikePrice1;
    }

    /**
     * Option type of the first leg
     *
     * @return the OptionType1 field
     */
    public OptionType1Field optionType1() {
        return optionType1;
    }

    /**
     * Corporate action level of the first leg
     *
     * @return the CaLevel1 field
     */
    public CaLevel1Field caLevel1() {
        return caLevel1;
    }

    /**
     * Instrument name of the second leg
     *
     * @return the InstrumentName2 field
     */
    public InstrumentName2Field instrumentName2() {
        return instrumentName2;
    }

    /**
     * Symbol of the second leg
     *
     * @return the Symbol2 field
     */
    public Symbol2Field symbol2() {
        return symbol2;
    }

    /**
     * Expiry date of the second leg
     *
     * @return the ExpiryDate2 field
     */
    public ExpiryDate2Field expiryDate2() {
        return expiryDate2;
    }

    /**
     * Strike price of the second leg
     *
     * @return the StrikePrice2 field
     */
    public StrikePrice2Field strikePrice2() {
        return strikePrice2;
    }

    /**
     * Option type of the second leg
     *
     * @return the OptionType2 field
     */
    public OptionType2Field optionType2() {
        return optionType2;
    }

    /**
     * Corporate action level of the second leg
     *
     * @return the CaLevel2 field
     */
    public CaLevel2Field caLevel2() {
        return caLevel2;
    }

    /**
     * Opening price of the combination
     *
     * @return the OpenPriceDiff field
     */
    public OpenPriceDiffField openPriceDiff() {
        return openPriceDiff;
    }

    /**
     * High price of the combination
     *
     * @return the HighPriceDiff field
     */
    public HighPriceDiffField highPriceDiff() {
        return highPriceDiff;
    }

    /**
     * Low price of the combination
     *
     * @return the LowPriceDiff field
     */
    public LowPriceDiffField lowPriceDiff() {
        return lowPriceDiff;
    }

    /**
     * Last traded price of the combination
     *
     * @return the LastTradePriceDiff field
     */
    public LastTradePriceDiffField lastTradePriceDiff() {
        return lastTradePriceDiff;
    }

    /**
     * Total number of contracts traded
     *
     * @return the NumOfContractsTrd field
     */
    public NumOfContractsTrdField numOfContractsTrd() {
        return numOfContractsTrd;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!mkt.parse(data, cursor)) {
            return false;
        }
        cursor += MktField.BYTE_LENGTH;
        if (!instrumentName1.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentName1Field.BYTE_LENGTH;
        if (!symbol1.parse(data, cursor)) {
            return false;
        }
        cursor += Symbol1Field.BYTE_LENGTH;
        if (!expiryDate1.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryDate1Field.BYTE_LENGTH;
        if (!strikePrice1.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePrice1Field.BYTE_LENGTH;
        if (!optionType1.parse(data, cursor)) {
            return false;
        }
        cursor += OptionType1Field.BYTE_LENGTH;
        if (!caLevel1.parse(data, cursor)) {
            return false;
        }
        cursor += CaLevel1Field.BYTE_LENGTH;
        if (!instrumentName2.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentName2Field.BYTE_LENGTH;
        if (!symbol2.parse(data, cursor)) {
            return false;
        }
        cursor += Symbol2Field.BYTE_LENGTH;
        if (!expiryDate2.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryDate2Field.BYTE_LENGTH;
        if (!strikePrice2.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePrice2Field.BYTE_LENGTH;
        if (!optionType2.parse(data, cursor)) {
            return false;
        }
        cursor += OptionType2Field.BYTE_LENGTH;
        if (!caLevel2.parse(data, cursor)) {
            return false;
        }
        cursor += CaLevel2Field.BYTE_LENGTH;
        if (!openPriceDiff.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPriceDiffField.BYTE_LENGTH;
        if (!highPriceDiff.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceDiffField.BYTE_LENGTH;
        if (!lowPriceDiff.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceDiffField.BYTE_LENGTH;
        if (!lastTradePriceDiff.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradePriceDiffField.BYTE_LENGTH;
        return numOfContractsTrd.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mkt.encode(data, cursor);
        cursor = instrumentName1.encode(data, cursor);
        cursor = symbol1.encode(data, cursor);
        cursor = expiryDate1.encode(data, cursor);
        cursor = strikePrice1.encode(data, cursor);
        cursor = optionType1.encode(data, cursor);
        cursor = caLevel1.encode(data, cursor);
        cursor = instrumentName2.encode(data, cursor);
        cursor = symbol2.encode(data, cursor);
        cursor = expiryDate2.encode(data, cursor);
        cursor = strikePrice2.encode(data, cursor);
        cursor = optionType2.encode(data, cursor);
        cursor = caLevel2.encode(data, cursor);
        cursor = openPriceDiff.encode(data, cursor);
        cursor = highPriceDiff.encode(data, cursor);
        cursor = lowPriceDiff.encode(data, cursor);
        cursor = lastTradePriceDiff.encode(data, cursor);
        cursor = numOfContractsTrd.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "Mkt" -> Optional.of(mkt);
            case "InstrumentName1" -> Optional.of(instrumentName1);
            case "Symbol1" -> Optional.of(symbol1);
            case "ExpiryDate1" -> Optional.of(expiryDate1);
            case "StrikePrice1" -> Optional.of(strikePrice1);
            case "OptionType1" -> Optional.of(optionType1);
            case "CaLevel1" -> Optional.of(caLevel1);
            case "InstrumentName2" -> Optional.of(instrumentName2);
            case "Symbol2" -> Optional.of(symbol2);
            case "ExpiryDate2" -> Optional.of(expiryDate2);
            case "StrikePrice2" -> Optional.of(strikePrice2);
            case "OptionType2" -> Optional.of(optionType2);
            case "CaLevel2" -> Optional.of(caLevel2);
            case "OpenPriceDiff" -> Optional.of(openPriceDiff);
            case "HighPriceDiff" -> Optional.of(highPriceDiff);
            case "LowPriceDiff" -> Optional.of(lowPriceDiff);
            case "LastTradePriceDiff" -> Optional.of(lastTradePriceDiff);
            case "NumOfContractsTrd" -> Optional.of(numOfContractsTrd);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof ReportDataEntry message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof ReportDataEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
