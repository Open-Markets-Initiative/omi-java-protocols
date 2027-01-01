package omi.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.ContractStreamIdField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.DailyContractIndicatorField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.ExpiryDateField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.HighPriceRangeField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.InstrumentField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.LowPriceRangeField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.OptionTypeField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.StrikePriceField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.SymbolField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TimestampField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.fields.TokenNumberField;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.Field;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;
import omi.nseindia.nseix.mtbtndal.tbt.v1_5.types.PrintOptions;

/**
 * Represents the ContractInformationMessage message from the MtbtNdal protocol.
 *
 * <p>Beginning of day contract master information, sent before the market opens on Stream Id no. 99, for contracts valid in the NSE IX market.</p>
 */
public final class ContractInformationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'c';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Contract Information Message";

    /**
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Availability of this contract on a particular stream
     */
    private final ContractStreamIdField contractStreamId = new ContractStreamIdField();

    /**
     * Unique identifier for contract
     */
    private final TokenNumberField tokenNumber = new TokenNumberField();

    /**
     * Security instrument, e.g. FUTIDX, FUTSTK; commodity instrument, e.g. FUTCOM
     */
    private final InstrumentField instrument = new InstrumentField();

    /**
     * Contract Symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Expiry date of contract in seconds from 01-Jan-1980 00:00:00
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * Strike Price of Contract (In Cents), divided by 10000 for converting into USD; zero for a futures contract
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Option Type for the contract
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Minimum price at which an order can be placed without causing a price freeze; divided by 10000 for all contracts except INRUSD, which is divided by 100
     */
    private final LowPriceRangeField lowPriceRange = new LowPriceRangeField();

    /**
     * Maximum price at which an order can be placed without causing a price freeze; divided by 10000 for all contracts except INRUSD, which is divided by 100
     */
    private final HighPriceRangeField highPriceRange = new HighPriceRangeField();

    /**
     * Indicates whether the contract is categorized as a Daily contract
     */
    private final DailyContractIndicatorField dailyContractIndicator = new DailyContractIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, contractStreamId, tokenNumber, instrument, symbol, expiryDate, strikePrice, optionType, lowPriceRange, highPriceRange, dailyContractIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Availability of this contract on a particular stream
     *
     * @return the ContractStreamId field
     */
    public ContractStreamIdField contractStreamId() {
        return contractStreamId;
    }

    /**
     * Unique identifier for contract
     *
     * @return the TokenNumber field
     */
    public TokenNumberField tokenNumber() {
        return tokenNumber;
    }

    /**
     * Security instrument, e.g. FUTIDX, FUTSTK; commodity instrument, e.g. FUTCOM
     *
     * @return the Instrument field
     */
    public InstrumentField instrument() {
        return instrument;
    }

    /**
     * Contract Symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Expiry date of contract in seconds from 01-Jan-1980 00:00:00
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * Strike Price of Contract (In Cents), divided by 10000 for converting into USD; zero for a futures contract
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Option Type for the contract
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * Minimum price at which an order can be placed without causing a price freeze; divided by 10000 for all contracts except INRUSD, which is divided by 100
     *
     * @return the LowPriceRange field
     */
    public LowPriceRangeField lowPriceRange() {
        return lowPriceRange;
    }

    /**
     * Maximum price at which an order can be placed without causing a price freeze; divided by 10000 for all contracts except INRUSD, which is divided by 100
     *
     * @return the HighPriceRange field
     */
    public HighPriceRangeField highPriceRange() {
        return highPriceRange;
    }

    /**
     * Indicates whether the contract is categorized as a Daily contract
     *
     * @return the DailyContractIndicator field
     */
    public DailyContractIndicatorField dailyContractIndicator() {
        return dailyContractIndicator;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!contractStreamId.parse(data, cursor)) {
            return false;
        }
        cursor += ContractStreamIdField.BYTE_LENGTH;
        if (!tokenNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TokenNumberField.BYTE_LENGTH;
        if (!instrument.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentField.BYTE_LENGTH;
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
        if (!lowPriceRange.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceRangeField.BYTE_LENGTH;
        if (!highPriceRange.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceRangeField.BYTE_LENGTH;
        return dailyContractIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = contractStreamId.encode(data, cursor);
        cursor = tokenNumber.encode(data, cursor);
        cursor = instrument.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = lowPriceRange.encode(data, cursor);
        cursor = highPriceRange.encode(data, cursor);
        cursor = dailyContractIndicator.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "ContractStreamId" -> Optional.of(contractStreamId);
            case "TokenNumber" -> Optional.of(tokenNumber);
            case "Instrument" -> Optional.of(instrument);
            case "Symbol" -> Optional.of(symbol);
            case "ExpiryDate" -> Optional.of(expiryDate);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "OptionType" -> Optional.of(optionType);
            case "LowPriceRange" -> Optional.of(lowPriceRange);
            case "HighPriceRange" -> Optional.of(highPriceRange);
            case "DailyContractIndicator" -> Optional.of(dailyContractIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ContractInformationMessage message)) {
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
        if (!(other instanceof ContractInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
