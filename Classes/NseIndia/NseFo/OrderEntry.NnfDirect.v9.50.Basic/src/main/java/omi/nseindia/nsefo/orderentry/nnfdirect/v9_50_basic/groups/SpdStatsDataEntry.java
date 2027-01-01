package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Calevel1Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Calevel2Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Expirydate1Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Expirydate2Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.HipdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Instrumentname1Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Instrumentname2Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.LasttradedpdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.LowpdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.MarketTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.NoofcontractstradedField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.OpenpdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Optiontype1Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Optiontype2Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Strikeprice1Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Strikeprice2Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Symbol1Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.Symbol2Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.GroupEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.PrintOptions;

/**
 * One entry of the SpdStatsData repeating group.
 *
 * <p>SPD_STATS_DATA</p>
 */
public final class SpdStatsDataEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "SpdStatsData";

    /**
     * Market the contract trades in
     */
    private final MarketTypeField marketType = new MarketTypeField();

    /**
     * Instrument of the first leg
     */
    private final Instrumentname1Field instrumentname1 = new Instrumentname1Field();

    /**
     * Symbol of the first leg
     */
    private final Symbol1Field symbol1 = new Symbol1Field();

    /**
     * Expiry of the first leg
     */
    private final Expirydate1Field expirydate1 = new Expirydate1Field();

    /**
     * Strike price of the first leg
     */
    private final Strikeprice1Field strikeprice1 = new Strikeprice1Field();

    /**
     * Option type of the first leg
     */
    private final Optiontype1Field optiontype1 = new Optiontype1Field();

    /**
     * Corporate action level of the first leg
     */
    private final Calevel1Field calevel1 = new Calevel1Field();

    /**
     * Instrument of the second leg
     */
    private final Instrumentname2Field instrumentname2 = new Instrumentname2Field();

    /**
     * Symbol of the second leg
     */
    private final Symbol2Field symbol2 = new Symbol2Field();

    /**
     * Expiry of the second leg
     */
    private final Expirydate2Field expirydate2 = new Expirydate2Field();

    /**
     * Strike price of the second leg
     */
    private final Strikeprice2Field strikeprice2 = new Strikeprice2Field();

    /**
     * Option type of the second leg
     */
    private final Optiontype2Field optiontype2 = new Optiontype2Field();

    /**
     * Corporate action level of the second leg
     */
    private final Calevel2Field calevel2 = new Calevel2Field();

    /**
     * Opening price difference
     */
    private final OpenpdField openpd = new OpenpdField();

    /**
     * Highest price difference
     */
    private final HipdField hipd = new HipdField();

    /**
     * Lowest price difference
     */
    private final LowpdField lowpd = new LowpdField();

    /**
     * Last traded price difference
     */
    private final LasttradedpdField lasttradedpd = new LasttradedpdField();

    /**
     * Number of contracts traded
     */
    private final NoofcontractstradedField noofcontractstraded = new NoofcontractstradedField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketType, instrumentname1, symbol1, expirydate1, strikeprice1, optiontype1, calevel1, instrumentname2, symbol2, expirydate2, strikeprice2, optiontype2, calevel2, openpd, hipd, lowpd, lasttradedpd, noofcontractstraded);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market the contract trades in
     *
     * @return the MarketType field
     */
    public MarketTypeField marketType() {
        return marketType;
    }

    /**
     * Instrument of the first leg
     *
     * @return the Instrumentname1 field
     */
    public Instrumentname1Field instrumentname1() {
        return instrumentname1;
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
     * Expiry of the first leg
     *
     * @return the Expirydate1 field
     */
    public Expirydate1Field expirydate1() {
        return expirydate1;
    }

    /**
     * Strike price of the first leg
     *
     * @return the Strikeprice1 field
     */
    public Strikeprice1Field strikeprice1() {
        return strikeprice1;
    }

    /**
     * Option type of the first leg
     *
     * @return the Optiontype1 field
     */
    public Optiontype1Field optiontype1() {
        return optiontype1;
    }

    /**
     * Corporate action level of the first leg
     *
     * @return the Calevel1 field
     */
    public Calevel1Field calevel1() {
        return calevel1;
    }

    /**
     * Instrument of the second leg
     *
     * @return the Instrumentname2 field
     */
    public Instrumentname2Field instrumentname2() {
        return instrumentname2;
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
     * Expiry of the second leg
     *
     * @return the Expirydate2 field
     */
    public Expirydate2Field expirydate2() {
        return expirydate2;
    }

    /**
     * Strike price of the second leg
     *
     * @return the Strikeprice2 field
     */
    public Strikeprice2Field strikeprice2() {
        return strikeprice2;
    }

    /**
     * Option type of the second leg
     *
     * @return the Optiontype2 field
     */
    public Optiontype2Field optiontype2() {
        return optiontype2;
    }

    /**
     * Corporate action level of the second leg
     *
     * @return the Calevel2 field
     */
    public Calevel2Field calevel2() {
        return calevel2;
    }

    /**
     * Opening price difference
     *
     * @return the Openpd field
     */
    public OpenpdField openpd() {
        return openpd;
    }

    /**
     * Highest price difference
     *
     * @return the Hipd field
     */
    public HipdField hipd() {
        return hipd;
    }

    /**
     * Lowest price difference
     *
     * @return the Lowpd field
     */
    public LowpdField lowpd() {
        return lowpd;
    }

    /**
     * Last traded price difference
     *
     * @return the Lasttradedpd field
     */
    public LasttradedpdField lasttradedpd() {
        return lasttradedpd;
    }

    /**
     * Number of contracts traded
     *
     * @return the Noofcontractstraded field
     */
    public NoofcontractstradedField noofcontractstraded() {
        return noofcontractstraded;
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
        if (!marketType.parse(data, cursor)) {
            return false;
        }
        cursor += MarketTypeField.BYTE_LENGTH;
        if (!instrumentname1.parse(data, cursor)) {
            return false;
        }
        cursor += Instrumentname1Field.BYTE_LENGTH;
        if (!symbol1.parse(data, cursor)) {
            return false;
        }
        cursor += Symbol1Field.BYTE_LENGTH;
        if (!expirydate1.parse(data, cursor)) {
            return false;
        }
        cursor += Expirydate1Field.BYTE_LENGTH;
        if (!strikeprice1.parse(data, cursor)) {
            return false;
        }
        cursor += Strikeprice1Field.BYTE_LENGTH;
        if (!optiontype1.parse(data, cursor)) {
            return false;
        }
        cursor += Optiontype1Field.BYTE_LENGTH;
        if (!calevel1.parse(data, cursor)) {
            return false;
        }
        cursor += Calevel1Field.BYTE_LENGTH;
        if (!instrumentname2.parse(data, cursor)) {
            return false;
        }
        cursor += Instrumentname2Field.BYTE_LENGTH;
        if (!symbol2.parse(data, cursor)) {
            return false;
        }
        cursor += Symbol2Field.BYTE_LENGTH;
        if (!expirydate2.parse(data, cursor)) {
            return false;
        }
        cursor += Expirydate2Field.BYTE_LENGTH;
        if (!strikeprice2.parse(data, cursor)) {
            return false;
        }
        cursor += Strikeprice2Field.BYTE_LENGTH;
        if (!optiontype2.parse(data, cursor)) {
            return false;
        }
        cursor += Optiontype2Field.BYTE_LENGTH;
        if (!calevel2.parse(data, cursor)) {
            return false;
        }
        cursor += Calevel2Field.BYTE_LENGTH;
        if (!openpd.parse(data, cursor)) {
            return false;
        }
        cursor += OpenpdField.BYTE_LENGTH;
        if (!hipd.parse(data, cursor)) {
            return false;
        }
        cursor += HipdField.BYTE_LENGTH;
        if (!lowpd.parse(data, cursor)) {
            return false;
        }
        cursor += LowpdField.BYTE_LENGTH;
        if (!lasttradedpd.parse(data, cursor)) {
            return false;
        }
        cursor += LasttradedpdField.BYTE_LENGTH;
        return noofcontractstraded.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marketType.encode(data, cursor);
        cursor = instrumentname1.encode(data, cursor);
        cursor = symbol1.encode(data, cursor);
        cursor = expirydate1.encode(data, cursor);
        cursor = strikeprice1.encode(data, cursor);
        cursor = optiontype1.encode(data, cursor);
        cursor = calevel1.encode(data, cursor);
        cursor = instrumentname2.encode(data, cursor);
        cursor = symbol2.encode(data, cursor);
        cursor = expirydate2.encode(data, cursor);
        cursor = strikeprice2.encode(data, cursor);
        cursor = optiontype2.encode(data, cursor);
        cursor = calevel2.encode(data, cursor);
        cursor = openpd.encode(data, cursor);
        cursor = hipd.encode(data, cursor);
        cursor = lowpd.encode(data, cursor);
        cursor = lasttradedpd.encode(data, cursor);
        cursor = noofcontractstraded.encode(data, cursor);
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
            case "MarketType" -> Optional.of(marketType);
            case "Instrumentname1" -> Optional.of(instrumentname1);
            case "Symbol1" -> Optional.of(symbol1);
            case "Expirydate1" -> Optional.of(expirydate1);
            case "Strikeprice1" -> Optional.of(strikeprice1);
            case "Optiontype1" -> Optional.of(optiontype1);
            case "Calevel1" -> Optional.of(calevel1);
            case "Instrumentname2" -> Optional.of(instrumentname2);
            case "Symbol2" -> Optional.of(symbol2);
            case "Expirydate2" -> Optional.of(expirydate2);
            case "Strikeprice2" -> Optional.of(strikeprice2);
            case "Optiontype2" -> Optional.of(optiontype2);
            case "Calevel2" -> Optional.of(calevel2);
            case "Openpd" -> Optional.of(openpd);
            case "Hipd" -> Optional.of(hipd);
            case "Lowpd" -> Optional.of(lowpd);
            case "Lasttradedpd" -> Optional.of(lasttradedpd);
            case "Noofcontractstraded" -> Optional.of(noofcontractstraded);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof SpdStatsDataEntry message)) {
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
        if (!(other instanceof SpdStatsDataEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
