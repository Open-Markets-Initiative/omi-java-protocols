package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.BrokerCodeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.CFillerField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.CaLevelField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.CounterBrokerCodeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.ExpiryDateField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.FinalField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.InstrumentNameField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.OptionTypeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.StrikePriceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.SymbolField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TokenField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TradeNumberField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TradePriceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TradeVolumeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.WarningTypeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.PrintOptions;

/**
 * Represents the TurnoverExceededMessage message from the Broadcast protocol.
 *
 * <p>Broadcast when a broker's turnover limit is about to exceed or has exceeded, or when the broker is reactivated</p>
 */
public final class TurnoverExceededMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Turnover Exceeded Message";

    /**
     * Broker about to exceed or exceeding the turnover limit
     */
    private final BrokerCodeField brokerCode = new BrokerCodeField();

    /**
     * Not in use
     */
    private final CounterBrokerCodeField counterBrokerCode = new CounterBrokerCodeField();

    /**
     * Whether the turnover limit is about to exceed or has exceeded
     */
    private final WarningTypeField warningType = new WarningTypeField();

    /**
     * Token number of the security, unique for a symbol and series
     */
    private final TokenField token = new TokenField();

    /**
     * Type of the instrument
     */
    private final InstrumentNameField instrumentName = new InstrumentNameField();

    /**
     * Symbol of the security last traded
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Last date of trading before any corporate action
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * Strike price of the contract last traded
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Option type of the contract last traded
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Corporate action level
     */
    private final CaLevelField caLevel = new CaLevelField();

    /**
     * Trade number the broker last traded in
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
     * Whether it is the final auction trade
     */
    private final FinalField finalValue = new FinalField();

    /**
     * Reserved for future use
     */
    private final CFillerField cFiller = new CFillerField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(brokerCode, counterBrokerCode, warningType, token, instrumentName, symbol, expiryDate, strikePrice, optionType, caLevel, tradeNumber, tradePrice, tradeVolume, finalValue, cFiller);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Broker about to exceed or exceeding the turnover limit
     *
     * @return the BrokerCode field
     */
    public BrokerCodeField brokerCode() {
        return brokerCode;
    }

    /**
     * Not in use
     *
     * @return the CounterBrokerCode field
     */
    public CounterBrokerCodeField counterBrokerCode() {
        return counterBrokerCode;
    }

    /**
     * Whether the turnover limit is about to exceed or has exceeded
     *
     * @return the WarningType field
     */
    public WarningTypeField warningType() {
        return warningType;
    }

    /**
     * Token number of the security, unique for a symbol and series
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Type of the instrument
     *
     * @return the InstrumentName field
     */
    public InstrumentNameField instrumentName() {
        return instrumentName;
    }

    /**
     * Symbol of the security last traded
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Last date of trading before any corporate action
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * Strike price of the contract last traded
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Option type of the contract last traded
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
     * Trade number the broker last traded in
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
     * Whether it is the final auction trade
     *
     * @return the Final field
     */
    public FinalField finalValue() {
        return finalValue;
    }

    /**
     * Reserved for future use
     *
     * @return the CFiller field
     */
    public CFillerField cFiller() {
        return cFiller;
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
        return cFiller.parse(data, cursor);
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
        cursor = cFiller.encode(data, cursor);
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
            case "CFiller" -> Optional.of(cFiller);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TurnoverExceededMessage message)) {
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
        if (!(other instanceof TurnoverExceededMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
