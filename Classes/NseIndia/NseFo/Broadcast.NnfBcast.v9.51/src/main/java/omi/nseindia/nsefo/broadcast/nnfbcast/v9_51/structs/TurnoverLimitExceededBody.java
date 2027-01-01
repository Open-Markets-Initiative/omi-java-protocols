package omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.BrokerCodeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.CaLevelField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.CounterBrokerCodeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.ExpiryDateField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.FinalField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.InstrumentNameField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.OptionTypeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.StrikePriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.SymbolField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TokenField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TradeNumberField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TradePriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TradeVolumeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.WarningTypeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.GroupEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.PrintOptions;

/**
 * The TurnoverLimitExceededBody record a message holds.
 *
 * <p>Turnover Limit Exceeded Body</p>
 */
public final class TurnoverLimitExceededBody implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "TurnoverLimitExceededBody";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 57, 1 };

    /**
     * Trading member whose limit was exceeded
     */
    private final BrokerCodeField brokerCode = new BrokerCodeField();

    /**
     * Counter party trading member
     */
    private final CounterBrokerCodeField counterBrokerCode = new CounterBrokerCodeField();

    /**
     * Type of warning raised
     */
    private final WarningTypeField warningType = new WarningTypeField();

    /**
     * Token number of the security
     */
    private final TokenField token = new TokenField();

    /**
     * Name of the instrument
     */
    private final InstrumentNameField instrumentName = new InstrumentNameField();

    /**
     * Symbol of the security
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Date the contract expires
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * Strike price of an option
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Whether the option is a call or a put
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Corporate action level
     */
    private final CaLevelField caLevel = new CaLevelField();

    /**
     * Number of the trade
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * Price of the trade
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * Quantity of the trade
     */
    private final TradeVolumeField tradeVolume = new TradeVolumeField();

    /**
     * Whether this is the final message
     */
    private final FinalField finalValue = new FinalField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(brokerCode, counterBrokerCode, warningType, token, instrumentName, symbol, expiryDate, strikePrice, optionType, caLevel, tradeNumber, tradePrice, tradeVolume, finalValue);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Trading member whose limit was exceeded
     *
     * @return the BrokerCode field
     */
    public BrokerCodeField brokerCode() {
        return brokerCode;
    }

    /**
     * Counter party trading member
     *
     * @return the CounterBrokerCode field
     */
    public CounterBrokerCodeField counterBrokerCode() {
        return counterBrokerCode;
    }

    /**
     * Type of warning raised
     *
     * @return the WarningType field
     */
    public WarningTypeField warningType() {
        return warningType;
    }

    /**
     * Token number of the security
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Name of the instrument
     *
     * @return the InstrumentName field
     */
    public InstrumentNameField instrumentName() {
        return instrumentName;
    }

    /**
     * Symbol of the security
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Date the contract expires
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * Strike price of an option
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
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
     * Corporate action level
     *
     * @return the CaLevel field
     */
    public CaLevelField caLevel() {
        return caLevel;
    }

    /**
     * Number of the trade
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * Price of the trade
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * Quantity of the trade
     *
     * @return the TradeVolume field
     */
    public TradeVolumeField tradeVolume() {
        return tradeVolume;
    }

    /**
     * Whether this is the final message
     *
     * @return the Final field
     */
    public FinalField finalValue() {
        return finalValue;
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
        if (!brokerCode.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerCodeField.BYTE_LENGTH;
        if (!counterBrokerCode.parse(data, cursor)) {
            return false;
        }
        cursor += CounterBrokerCodeField.BYTE_LENGTH;
        if (!warningType.parse(data, cursor)) {
            return false;
        }
        cursor += WarningTypeField.BYTE_LENGTH;
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!instrumentName.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNameField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!expiryDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryDateField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!caLevel.parse(data, cursor)) {
            return false;
        }
        cursor += CaLevelField.BYTE_LENGTH;
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!tradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceField.BYTE_LENGTH;
        if (!tradeVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TradeVolumeField.BYTE_LENGTH;
        if (!finalValue.parse(data, cursor)) {
            return false;
        }
        cursor += FinalField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = brokerCode.encode(data, cursor);
        cursor = counterBrokerCode.encode(data, cursor);
        cursor = warningType.encode(data, cursor);
        cursor = token.encode(data, cursor);
        cursor = instrumentName.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = caLevel.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = tradeVolume.encode(data, cursor);
        cursor = finalValue.encode(data, cursor);
        if (buffer != null && buffer.length >= 58) {
            System.arraycopy(buffer, 57, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
            case "BrokerCode" -> Optional.of(brokerCode);
            case "CounterBrokerCode" -> Optional.of(counterBrokerCode);
            case "WarningType" -> Optional.of(warningType);
            case "Token" -> Optional.of(token);
            case "InstrumentName" -> Optional.of(instrumentName);
            case "Symbol" -> Optional.of(symbol);
            case "ExpiryDate" -> Optional.of(expiryDate);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "OptionType" -> Optional.of(optionType);
            case "CaLevel" -> Optional.of(caLevel);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "TradePrice" -> Optional.of(tradePrice);
            case "TradeVolume" -> Optional.of(tradeVolume);
            case "Final" -> Optional.of(finalValue);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof TurnoverLimitExceededBody message)) {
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
        if (!(other instanceof TurnoverLimitExceededBody message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
