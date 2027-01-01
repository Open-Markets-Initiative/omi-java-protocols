package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.AskPriceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.AskSizeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BidPriceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.BidSizeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.CloseField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ExpDayField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ExpMonthField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.ExpYearField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.HighField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.InstrumentNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LastField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LimitHighField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LimitLowField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.LowField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.NseSymbolField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.OpenField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.OpenInterestDoubleField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.OptionTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.PrevCloseField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.StrikePriceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.TokenField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.TotalTradesField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.GroupEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.PrintOptions;

/**
 * The ContractsDetails record a message holds.
 *
 * <p>CONTRACTS_DETAILS</p>
 */
public final class ContractsDetails implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 122;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "ContractsDetails";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 110, 4, 114, 4, 118, 4 };

    /**
     * Token number of the contract
     */
    private final TokenField token = new TokenField();

    /**
     * Nse symbol
     */
    private final NseSymbolField nseSymbol = new NseSymbolField();

    /**
     * Instrument the contract belongs to
     */
    private final InstrumentNameField instrumentName = new InstrumentNameField();

    /**
     * Day the contract expires
     */
    private final ExpDayField expDay = new ExpDayField();

    /**
     * Month the contract expires
     */
    private final ExpMonthField expMonth = new ExpMonthField();

    /**
     * Year the contract expires
     */
    private final ExpYearField expYear = new ExpYearField();

    /**
     * Whether the option is a call or a put
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Strike price of an option contract
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Best bid price
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * Best ask price
     */
    private final AskPriceField askPrice = new AskPriceField();

    /**
     * Quantity at the best bid
     */
    private final BidSizeField bidSize = new BidSizeField();

    /**
     * Quantity at the best ask
     */
    private final AskSizeField askSize = new AskSizeField();

    /**
     * Opening value
     */
    private final OpenField open = new OpenField();

    /**
     * Highest index
     */
    private final HighField high = new HighField();

    /**
     * Lowest index
     */
    private final LowField low = new LowField();

    /**
     * Last value
     */
    private final LastField last = new LastField();

    /**
     * Closing value
     */
    private final CloseField close = new CloseField();

    /**
     * Previous closing value
     */
    private final PrevCloseField prevClose = new PrevCloseField();

    /**
     * Upper price limit
     */
    private final LimitHighField limitHigh = new LimitHighField();

    /**
     * Lower price limit
     */
    private final LimitLowField limitLow = new LimitLowField();

    /**
     * Total number of trades
     */
    private final TotalTradesField totalTrades = new TotalTradesField();

    /**
     * Open interest
     */
    private final OpenInterestDoubleField openInterestDouble = new OpenInterestDoubleField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, nseSymbol, instrumentName, expDay, expMonth, expYear, optionType, strikePrice, bidPrice, askPrice, bidSize, askSize, open, high, low, last, close, prevClose, limitHigh, limitLow, totalTrades, openInterestDouble);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the contract
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Nse symbol
     *
     * @return the NseSymbol field
     */
    public NseSymbolField nseSymbol() {
        return nseSymbol;
    }

    /**
     * Instrument the contract belongs to
     *
     * @return the InstrumentName field
     */
    public InstrumentNameField instrumentName() {
        return instrumentName;
    }

    /**
     * Day the contract expires
     *
     * @return the ExpDay field
     */
    public ExpDayField expDay() {
        return expDay;
    }

    /**
     * Month the contract expires
     *
     * @return the ExpMonth field
     */
    public ExpMonthField expMonth() {
        return expMonth;
    }

    /**
     * Year the contract expires
     *
     * @return the ExpYear field
     */
    public ExpYearField expYear() {
        return expYear;
    }

    /**
     * Whether the option is a call or a put
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * Strike price of an option contract
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Best bid price
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * Best ask price
     *
     * @return the AskPrice field
     */
    public AskPriceField askPrice() {
        return askPrice;
    }

    /**
     * Quantity at the best bid
     *
     * @return the BidSize field
     */
    public BidSizeField bidSize() {
        return bidSize;
    }

    /**
     * Quantity at the best ask
     *
     * @return the AskSize field
     */
    public AskSizeField askSize() {
        return askSize;
    }

    /**
     * Opening value
     *
     * @return the Open field
     */
    public OpenField open() {
        return open;
    }

    /**
     * Highest index
     *
     * @return the High field
     */
    public HighField high() {
        return high;
    }

    /**
     * Lowest index
     *
     * @return the Low field
     */
    public LowField low() {
        return low;
    }

    /**
     * Last value
     *
     * @return the Last field
     */
    public LastField last() {
        return last;
    }

    /**
     * Closing value
     *
     * @return the Close field
     */
    public CloseField close() {
        return close;
    }

    /**
     * Previous closing value
     *
     * @return the PrevClose field
     */
    public PrevCloseField prevClose() {
        return prevClose;
    }

    /**
     * Upper price limit
     *
     * @return the LimitHigh field
     */
    public LimitHighField limitHigh() {
        return limitHigh;
    }

    /**
     * Lower price limit
     *
     * @return the LimitLow field
     */
    public LimitLowField limitLow() {
        return limitLow;
    }

    /**
     * Total number of trades
     *
     * @return the TotalTrades field
     */
    public TotalTradesField totalTrades() {
        return totalTrades;
    }

    /**
     * Open interest
     *
     * @return the OpenInterestDouble field
     */
    public OpenInterestDoubleField openInterestDouble() {
        return openInterestDouble;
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
        return PADDING.clone();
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
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!nseSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += NseSymbolField.BYTE_LENGTH;
        if (!instrumentName.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNameField.BYTE_LENGTH;
        if (!expDay.parse(data, cursor)) {
            return false;
        }
        cursor += ExpDayField.BYTE_LENGTH;
        if (!expMonth.parse(data, cursor)) {
            return false;
        }
        cursor += ExpMonthField.BYTE_LENGTH;
        if (!expYear.parse(data, cursor)) {
            return false;
        }
        cursor += ExpYearField.BYTE_LENGTH;
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!askPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceField.BYTE_LENGTH;
        if (!bidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeField.BYTE_LENGTH;
        if (!askSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeField.BYTE_LENGTH;
        if (!open.parse(data, cursor)) {
            return false;
        }
        cursor += OpenField.BYTE_LENGTH;
        if (!high.parse(data, cursor)) {
            return false;
        }
        cursor += HighField.BYTE_LENGTH;
        if (!low.parse(data, cursor)) {
            return false;
        }
        cursor += LowField.BYTE_LENGTH;
        if (!last.parse(data, cursor)) {
            return false;
        }
        cursor += LastField.BYTE_LENGTH;
        if (!close.parse(data, cursor)) {
            return false;
        }
        cursor += CloseField.BYTE_LENGTH;
        if (!prevClose.parse(data, cursor)) {
            return false;
        }
        cursor += PrevCloseField.BYTE_LENGTH;
        if (!limitHigh.parse(data, cursor)) {
            return false;
        }
        cursor += LimitHighField.BYTE_LENGTH;
        if (!limitLow.parse(data, cursor)) {
            return false;
        }
        cursor += LimitLowField.BYTE_LENGTH;
        if (!totalTrades.parse(data, cursor)) {
            return false;
        }
        cursor += TotalTradesField.BYTE_LENGTH;
        if (!openInterestDouble.parse(data, cursor)) {
            return false;
        }
        cursor += OpenInterestDoubleField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = nseSymbol.encode(data, cursor);
        cursor = instrumentName.encode(data, cursor);
        cursor = expDay.encode(data, cursor);
        cursor = expMonth.encode(data, cursor);
        cursor = expYear.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = askPrice.encode(data, cursor);
        cursor = bidSize.encode(data, cursor);
        cursor = askSize.encode(data, cursor);
        cursor = open.encode(data, cursor);
        cursor = high.encode(data, cursor);
        cursor = low.encode(data, cursor);
        cursor = last.encode(data, cursor);
        cursor = close.encode(data, cursor);
        cursor = prevClose.encode(data, cursor);
        cursor = limitHigh.encode(data, cursor);
        cursor = limitLow.encode(data, cursor);
        cursor = totalTrades.encode(data, cursor);
        cursor = openInterestDouble.encode(data, cursor);
        if (buffer != null && buffer.length >= 122) {
            System.arraycopy(buffer, 110, data, cursor, 12); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 12, (byte) 0); // padding
        }
        cursor += 12;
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
            case "Token" -> Optional.of(token);
            case "NseSymbol" -> Optional.of(nseSymbol);
            case "InstrumentName" -> Optional.of(instrumentName);
            case "ExpDay" -> Optional.of(expDay);
            case "ExpMonth" -> Optional.of(expMonth);
            case "ExpYear" -> Optional.of(expYear);
            case "OptionType" -> Optional.of(optionType);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "BidPrice" -> Optional.of(bidPrice);
            case "AskPrice" -> Optional.of(askPrice);
            case "BidSize" -> Optional.of(bidSize);
            case "AskSize" -> Optional.of(askSize);
            case "Open" -> Optional.of(open);
            case "High" -> Optional.of(high);
            case "Low" -> Optional.of(low);
            case "Last" -> Optional.of(last);
            case "Close" -> Optional.of(close);
            case "PrevClose" -> Optional.of(prevClose);
            case "LimitHigh" -> Optional.of(limitHigh);
            case "LimitLow" -> Optional.of(limitLow);
            case "TotalTrades" -> Optional.of(totalTrades);
            case "OpenInterestDouble" -> Optional.of(openInterestDouble);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof ContractsDetails message)) {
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
        if (!(other instanceof ContractsDetails message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
