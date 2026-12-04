package omi.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.FlagsField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.InstrumentIdentificationCodeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.MissingPriceField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.NotationOfTheQuantityInMeasurementUnitField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.NotionalAmountField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.NotionalCurrencyField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.NumberOfTransactionsField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.PriceCurrencyField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.PriceField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.PriceNotationField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.PublicationDateAndTimeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.QuantityField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.QuantityInMeasurementUnitField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.ThirdCountryTradingVenueExecutionField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.TradingDateAndTimeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.TradingSystemField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.TransactionIdentificationCodeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.TransactionToBeClearedField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.VenueOfExecutionField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.fields.VenueOfPublicationField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.types.Field;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.types.Message;
import omi.euronext.optiq.streamproregulatory.sbe.v6_67.types.PrintOptions;

/**
 * Represents the Rts2PostTradeTransparencyMessage message from the StreamProRegulatory protocol.
 *
 * <p>RTS2PostTradeTransparencyMessage</p>
 */
public final class Rts2PostTradeTransparencyMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 359;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Rts 2 Post Trade Transparency Message";

    /**
     * tradingDateAndTime
     */
    private final TradingDateAndTimeField tradingDateAndTime = new TradingDateAndTimeField();

    /**
     * instrumentIdentificationCode
     */
    private final InstrumentIdentificationCodeField instrumentIdentificationCode = new InstrumentIdentificationCodeField();

    /**
     * price
     */
    private final PriceField price = new PriceField();

    /**
     * missingPrice
     */
    private final MissingPriceField missingPrice = new MissingPriceField();

    /**
     * priceCurrency
     */
    private final PriceCurrencyField priceCurrency = new PriceCurrencyField();

    /**
     * priceNotation
     */
    private final PriceNotationField priceNotation = new PriceNotationField();

    /**
     * quantity
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * quantityInMeasurementUnit
     */
    private final QuantityInMeasurementUnitField quantityInMeasurementUnit = new QuantityInMeasurementUnitField();

    /**
     * notationOfTheQuantityInMeasurementUnit
     */
    private final NotationOfTheQuantityInMeasurementUnitField notationOfTheQuantityInMeasurementUnit = new NotationOfTheQuantityInMeasurementUnitField();

    /**
     * notionalAmount
     */
    private final NotionalAmountField notionalAmount = new NotionalAmountField();

    /**
     * notionalCurrency
     */
    private final NotionalCurrencyField notionalCurrency = new NotionalCurrencyField();

    /**
     * venueOfExecution
     */
    private final VenueOfExecutionField venueOfExecution = new VenueOfExecutionField();

    /**
     * thirdCountryTradingVenueExecution
     */
    private final ThirdCountryTradingVenueExecutionField thirdCountryTradingVenueExecution = new ThirdCountryTradingVenueExecutionField();

    /**
     * publicationDateAndTime
     */
    private final PublicationDateAndTimeField publicationDateAndTime = new PublicationDateAndTimeField();

    /**
     * venueOfPublication
     */
    private final VenueOfPublicationField venueOfPublication = new VenueOfPublicationField();

    /**
     * transactionIdentificationCode
     */
    private final TransactionIdentificationCodeField transactionIdentificationCode = new TransactionIdentificationCodeField();

    /**
     * transactionToBeCleared
     */
    private final TransactionToBeClearedField transactionToBeCleared = new TransactionToBeClearedField();

    /**
     * flags
     */
    private final FlagsField flags = new FlagsField();

    /**
     * tradingSystem
     */
    private final TradingSystemField tradingSystem = new TradingSystemField();

    /**
     * numberOfTransactions
     */
    private final NumberOfTransactionsField numberOfTransactions = new NumberOfTransactionsField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(tradingDateAndTime, instrumentIdentificationCode, price, missingPrice, priceCurrency, priceNotation, quantity, quantityInMeasurementUnit, notationOfTheQuantityInMeasurementUnit, notionalAmount, notionalCurrency, venueOfExecution, thirdCountryTradingVenueExecution, publicationDateAndTime, venueOfPublication, transactionIdentificationCode, transactionToBeCleared, flags, tradingSystem, numberOfTransactions);

    private byte[] buffer;

    private boolean decoded;

    /**
     * tradingDateAndTime
     *
     * @return the TradingDateAndTime field
     */
    public TradingDateAndTimeField tradingDateAndTime() {
        return tradingDateAndTime;
    }

    /**
     * instrumentIdentificationCode
     *
     * @return the InstrumentIdentificationCode field
     */
    public InstrumentIdentificationCodeField instrumentIdentificationCode() {
        return instrumentIdentificationCode;
    }

    /**
     * price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * missingPrice
     *
     * @return the MissingPrice field
     */
    public MissingPriceField missingPrice() {
        return missingPrice;
    }

    /**
     * priceCurrency
     *
     * @return the PriceCurrency field
     */
    public PriceCurrencyField priceCurrency() {
        return priceCurrency;
    }

    /**
     * priceNotation
     *
     * @return the PriceNotation field
     */
    public PriceNotationField priceNotation() {
        return priceNotation;
    }

    /**
     * quantity
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * quantityInMeasurementUnit
     *
     * @return the QuantityInMeasurementUnit field
     */
    public QuantityInMeasurementUnitField quantityInMeasurementUnit() {
        return quantityInMeasurementUnit;
    }

    /**
     * notationOfTheQuantityInMeasurementUnit
     *
     * @return the NotationOfTheQuantityInMeasurementUnit field
     */
    public NotationOfTheQuantityInMeasurementUnitField notationOfTheQuantityInMeasurementUnit() {
        return notationOfTheQuantityInMeasurementUnit;
    }

    /**
     * notionalAmount
     *
     * @return the NotionalAmount field
     */
    public NotionalAmountField notionalAmount() {
        return notionalAmount;
    }

    /**
     * notionalCurrency
     *
     * @return the NotionalCurrency field
     */
    public NotionalCurrencyField notionalCurrency() {
        return notionalCurrency;
    }

    /**
     * venueOfExecution
     *
     * @return the VenueOfExecution field
     */
    public VenueOfExecutionField venueOfExecution() {
        return venueOfExecution;
    }

    /**
     * thirdCountryTradingVenueExecution
     *
     * @return the ThirdCountryTradingVenueExecution field
     */
    public ThirdCountryTradingVenueExecutionField thirdCountryTradingVenueExecution() {
        return thirdCountryTradingVenueExecution;
    }

    /**
     * publicationDateAndTime
     *
     * @return the PublicationDateAndTime field
     */
    public PublicationDateAndTimeField publicationDateAndTime() {
        return publicationDateAndTime;
    }

    /**
     * venueOfPublication
     *
     * @return the VenueOfPublication field
     */
    public VenueOfPublicationField venueOfPublication() {
        return venueOfPublication;
    }

    /**
     * transactionIdentificationCode
     *
     * @return the TransactionIdentificationCode field
     */
    public TransactionIdentificationCodeField transactionIdentificationCode() {
        return transactionIdentificationCode;
    }

    /**
     * transactionToBeCleared
     *
     * @return the TransactionToBeCleared field
     */
    public TransactionToBeClearedField transactionToBeCleared() {
        return transactionToBeCleared;
    }

    /**
     * flags
     *
     * @return the Flags field
     */
    public FlagsField flags() {
        return flags;
    }

    /**
     * tradingSystem
     *
     * @return the TradingSystem field
     */
    public TradingSystemField tradingSystem() {
        return tradingSystem;
    }

    /**
     * numberOfTransactions
     *
     * @return the NumberOfTransactions field
     */
    public NumberOfTransactionsField numberOfTransactions() {
        return numberOfTransactions;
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
        if (!tradingDateAndTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateAndTimeField.BYTE_LENGTH;
        if (!instrumentIdentificationCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdentificationCodeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!missingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MissingPriceField.BYTE_LENGTH;
        if (!priceCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += PriceCurrencyField.BYTE_LENGTH;
        if (!priceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += PriceNotationField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!quantityInMeasurementUnit.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityInMeasurementUnitField.BYTE_LENGTH;
        if (!notationOfTheQuantityInMeasurementUnit.parse(data, cursor)) {
            return false;
        }
        cursor += NotationOfTheQuantityInMeasurementUnitField.BYTE_LENGTH;
        if (!notionalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalAmountField.BYTE_LENGTH;
        if (!notionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalCurrencyField.BYTE_LENGTH;
        if (!venueOfExecution.parse(data, cursor)) {
            return false;
        }
        cursor += VenueOfExecutionField.BYTE_LENGTH;
        if (!thirdCountryTradingVenueExecution.parse(data, cursor)) {
            return false;
        }
        cursor += ThirdCountryTradingVenueExecutionField.BYTE_LENGTH;
        if (!publicationDateAndTime.parse(data, cursor)) {
            return false;
        }
        cursor += PublicationDateAndTimeField.BYTE_LENGTH;
        if (!venueOfPublication.parse(data, cursor)) {
            return false;
        }
        cursor += VenueOfPublicationField.BYTE_LENGTH;
        if (!transactionIdentificationCode.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionIdentificationCodeField.BYTE_LENGTH;
        if (!transactionToBeCleared.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionToBeClearedField.BYTE_LENGTH;
        if (!flags.parse(data, cursor)) {
            return false;
        }
        cursor += FlagsField.BYTE_LENGTH;
        if (!tradingSystem.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSystemField.BYTE_LENGTH;
        return numberOfTransactions.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = tradingDateAndTime.encode(data, cursor);
        cursor = instrumentIdentificationCode.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = missingPrice.encode(data, cursor);
        cursor = priceCurrency.encode(data, cursor);
        cursor = priceNotation.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = quantityInMeasurementUnit.encode(data, cursor);
        cursor = notationOfTheQuantityInMeasurementUnit.encode(data, cursor);
        cursor = notionalAmount.encode(data, cursor);
        cursor = notionalCurrency.encode(data, cursor);
        cursor = venueOfExecution.encode(data, cursor);
        cursor = thirdCountryTradingVenueExecution.encode(data, cursor);
        cursor = publicationDateAndTime.encode(data, cursor);
        cursor = venueOfPublication.encode(data, cursor);
        cursor = transactionIdentificationCode.encode(data, cursor);
        cursor = transactionToBeCleared.encode(data, cursor);
        cursor = flags.encode(data, cursor);
        cursor = tradingSystem.encode(data, cursor);
        cursor = numberOfTransactions.encode(data, cursor);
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
            case "TradingDateAndTime" -> Optional.of(tradingDateAndTime);
            case "InstrumentIdentificationCode" -> Optional.of(instrumentIdentificationCode);
            case "Price" -> Optional.of(price);
            case "MissingPrice" -> Optional.of(missingPrice);
            case "PriceCurrency" -> Optional.of(priceCurrency);
            case "PriceNotation" -> Optional.of(priceNotation);
            case "Quantity" -> Optional.of(quantity);
            case "QuantityInMeasurementUnit" -> Optional.of(quantityInMeasurementUnit);
            case "NotationOfTheQuantityInMeasurementUnit" -> Optional.of(notationOfTheQuantityInMeasurementUnit);
            case "NotionalAmount" -> Optional.of(notionalAmount);
            case "NotionalCurrency" -> Optional.of(notionalCurrency);
            case "VenueOfExecution" -> Optional.of(venueOfExecution);
            case "ThirdCountryTradingVenueExecution" -> Optional.of(thirdCountryTradingVenueExecution);
            case "PublicationDateAndTime" -> Optional.of(publicationDateAndTime);
            case "VenueOfPublication" -> Optional.of(venueOfPublication);
            case "TransactionIdentificationCode" -> Optional.of(transactionIdentificationCode);
            case "TransactionToBeCleared" -> Optional.of(transactionToBeCleared);
            case "Flags" -> Optional.of(flags);
            case "TradingSystem" -> Optional.of(tradingSystem);
            case "NumberOfTransactions" -> Optional.of(numberOfTransactions);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof Rts2PostTradeTransparencyMessage message)) {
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
        if (!(other instanceof Rts2PostTradeTransparencyMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
