package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.AdditionalPriceField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.AdditionalQuantityField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.AntiWashIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.AntiWashInstructionField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.DurationTypeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GtdDateField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.InstrumentField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.ModifiedOrderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.PriceField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.PriceTypeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuantityField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuantitySignField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuantityTermField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.SpecialPriceTermField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.VerbSideField;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.ClearingData;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.IncomingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OwnerData;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the OrderModification message from the SolaOrderEntry protocol.
 */
public final class OrderModification implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 190;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Modification";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 78, 4, 82, 1, 106, 5, 170, 20 };

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a group
     */
    private final InstrumentField instrument = new InstrumentField();

    /**
     * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
     */
    private final PriceTypeField priceType = new PriceTypeField();

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     */
    private final VerbSideField verbSide = new VerbSideField();

    /**
     * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
     */
    private final QuantitySignField quantitySign = new QuantitySignField();

    /**
     * Number of contracts or shares
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final PriceField price = new PriceField();

    /**
     * If included, must contain one of the following values: ‘ ’ = None S = Stop order
     */
    private final SpecialPriceTermField specialPriceTerm = new SpecialPriceTermField();

    /**
     * If Special Price Term is equal to ‘S’, this field represents the trigger price: i.e., the price from which a STOP order will be triggered. Note: Mandatory if Special Price Term is different from spaces.
     */
    private final AdditionalPriceField additionalPrice = new AdditionalPriceField();

    /**
     * If included, must contain one of the following values: ‘ ’ = None D = Disclosed M = Minimum
     */
    private final QuantityTermField quantityTerm = new QuantityTermField();

    /**
     * Minimum Quantity Indicates the number of contracts that the trader wishes to trade on the market as soon as the order is introduced. If the market situation allows this minimum amount to be filled immediately, the balance of the order is put in the order book. Otherwise, the order is automatically eliminated. Disclosed Quantity • Indicates the number of contracts that the trader wishes to display on the market sheet • Must be different from ‘0’ if Quantity Term is equal to ‘M’ or ‘D’ • Must be lower than the number in the Quantity field
     */
    private final AdditionalQuantityField additionalQuantity = new AdditionalQuantityField();

    /**
     * Indicates the order validity duration: D = Valid until GTD date (GTD) E = Immediate order, cannot be booked (FAK) F = Valid until Instrument expiration (GTC) J = Valid for the current Day only (Day) P = Valid during current pre-opening W = While Connected
     */
    private final DurationTypeField durationType = new DurationTypeField();

    /**
     * Year, Month and Day (YYYYMMDD)
     */
    private final GtdDateField gtdDate = new GtdDateField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     */
    private final ModifiedOrderIdField modifiedOrderId = new ModifiedOrderIdField();

    /**
     * Anti-Wash ID for the Wash Trade Protection. Note: This field cannot be empty if the AntiWashInstruction is set to a value.
     */
    private final AntiWashIdField antiWashId = new AntiWashIdField();

    /**
     * Anti-Wash instruction to indicate how to handle the trade situation: B = CancelBothInboundOrderAndOpposite RestingOrder I = CancelInboundOrder O = CancelOppositeRestingOrder Note: This field is not provided if the AntiWashId field is empty. Note: This field must be provided if the AntiWashId field is not empty.
     */
    private final AntiWashInstructionField antiWashInstruction = new AntiWashInstructionField();

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final IncomingMessagesHeader incomingMessagesHeader = new IncomingMessagesHeader();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final ClearingData clearingData = new ClearingData();

    /**
     * The guide states this field once, as Owner Data, for every message that carries it.
     */
    private final OwnerData ownerData = new OwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(incomingMessagesHeader.fields(), List.<Field>of(group), List.<Field>of(instrument), List.<Field>of(priceType), List.<Field>of(verbSide), List.<Field>of(quantitySign), List.<Field>of(quantity), List.<Field>of(price), List.<Field>of(specialPriceTerm), List.<Field>of(additionalPrice), List.<Field>of(quantityTerm), List.<Field>of(additionalQuantity), List.<Field>of(durationType), List.<Field>of(gtdDate), List.<Field>of(modifiedOrderId), clearingData.fields(), ownerData.fields(), List.<Field>of(antiWashId), List.<Field>of(antiWashInstruction)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a group
     *
     * @return the Instrument field
     */
    public InstrumentField instrument() {
        return instrument;
    }

    /**
     * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
     *
     * @return the PriceType field
     */
    public PriceTypeField priceType() {
        return priceType;
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the VerbSide field
     */
    public VerbSideField verbSide() {
        return verbSide;
    }

    /**
     * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
     *
     * @return the QuantitySign field
     */
    public QuantitySignField quantitySign() {
        return quantitySign;
    }

    /**
     * Number of contracts or shares
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * If included, must contain one of the following values: ‘ ’ = None S = Stop order
     *
     * @return the SpecialPriceTerm field
     */
    public SpecialPriceTermField specialPriceTerm() {
        return specialPriceTerm;
    }

    /**
     * If Special Price Term is equal to ‘S’, this field represents the trigger price: i.e., the price from which a STOP order will be triggered. Note: Mandatory if Special Price Term is different from spaces.
     *
     * @return the AdditionalPrice field
     */
    public AdditionalPriceField additionalPrice() {
        return additionalPrice;
    }

    /**
     * If included, must contain one of the following values: ‘ ’ = None D = Disclosed M = Minimum
     *
     * @return the QuantityTerm field
     */
    public QuantityTermField quantityTerm() {
        return quantityTerm;
    }

    /**
     * Minimum Quantity Indicates the number of contracts that the trader wishes to trade on the market as soon as the order is introduced. If the market situation allows this minimum amount to be filled immediately, the balance of the order is put in the order book. Otherwise, the order is automatically eliminated. Disclosed Quantity • Indicates the number of contracts that the trader wishes to display on the market sheet • Must be different from ‘0’ if Quantity Term is equal to ‘M’ or ‘D’ • Must be lower than the number in the Quantity field
     *
     * @return the AdditionalQuantity field
     */
    public AdditionalQuantityField additionalQuantity() {
        return additionalQuantity;
    }

    /**
     * Indicates the order validity duration: D = Valid until GTD date (GTD) E = Immediate order, cannot be booked (FAK) F = Valid until Instrument expiration (GTC) J = Valid for the current Day only (Day) P = Valid during current pre-opening W = While Connected
     *
     * @return the DurationType field
     */
    public DurationTypeField durationType() {
        return durationType;
    }

    /**
     * Year, Month and Day (YYYYMMDD)
     *
     * @return the GtdDate field
     */
    public GtdDateField gtdDate() {
        return gtdDate;
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * @return the ModifiedOrderId field
     */
    public ModifiedOrderIdField modifiedOrderId() {
        return modifiedOrderId;
    }

    /**
     * Anti-Wash ID for the Wash Trade Protection. Note: This field cannot be empty if the AntiWashInstruction is set to a value.
     *
     * @return the AntiWashId field
     */
    public AntiWashIdField antiWashId() {
        return antiWashId;
    }

    /**
     * Anti-Wash instruction to indicate how to handle the trade situation: B = CancelBothInboundOrderAndOpposite RestingOrder I = CancelInboundOrder O = CancelOppositeRestingOrder Note: This field is not provided if the AntiWashId field is empty. Note: This field must be provided if the AntiWashId field is not empty.
     *
     * @return the AntiWashInstruction field
     */
    public AntiWashInstructionField antiWashInstruction() {
        return antiWashInstruction;
    }

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the IncomingMessagesHeader record
     */
    public IncomingMessagesHeader incomingMessagesHeader() {
        return incomingMessagesHeader;
    }

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the ClearingData record
     */
    public ClearingData clearingData() {
        return clearingData;
    }

    /**
     * The guide states this field once, as Owner Data, for every message that carries it.
     *
     * @return the OwnerData record
     */
    public OwnerData ownerData() {
        return ownerData;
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
        return PADDING.clone();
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
        if (!incomingMessagesHeader.parseFrom(data, cursor, end - 168)) {
            return false;
        }
        cursor += incomingMessagesHeader.byteLength();
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrument.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentField.BYTE_LENGTH;
        if (!priceType.parse(data, cursor)) {
            return false;
        }
        cursor += PriceTypeField.BYTE_LENGTH;
        if (!verbSide.parse(data, cursor)) {
            return false;
        }
        cursor += VerbSideField.BYTE_LENGTH;
        if (!quantitySign.parse(data, cursor)) {
            return false;
        }
        cursor += QuantitySignField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!specialPriceTerm.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialPriceTermField.BYTE_LENGTH;
        if (!additionalPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalPriceField.BYTE_LENGTH;
        if (!quantityTerm.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityTermField.BYTE_LENGTH;
        if (!additionalQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalQuantityField.BYTE_LENGTH;
        if (!durationType.parse(data, cursor)) {
            return false;
        }
        cursor += DurationTypeField.BYTE_LENGTH;
        if (!gtdDate.parse(data, cursor)) {
            return false;
        }
        cursor += GtdDateField.BYTE_LENGTH;
        cursor += 5; // padding
        if (!modifiedOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ModifiedOrderIdField.BYTE_LENGTH;
        if (!clearingData.parseFrom(data, cursor, end - 79)) {
            return false;
        }
        cursor += clearingData.byteLength();
        if (!ownerData.parseFrom(data, cursor, end - 29)) {
            return false;
        }
        cursor += ownerData.byteLength();
        if (!antiWashId.parse(data, cursor)) {
            return false;
        }
        cursor += AntiWashIdField.BYTE_LENGTH;
        if (!antiWashInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += AntiWashInstructionField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = incomingMessagesHeader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = instrument.encode(data, cursor);
        cursor = priceType.encode(data, cursor);
        cursor = verbSide.encode(data, cursor);
        cursor = quantitySign.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = specialPriceTerm.encode(data, cursor);
        cursor = additionalPrice.encode(data, cursor);
        cursor = quantityTerm.encode(data, cursor);
        cursor = additionalQuantity.encode(data, cursor);
        cursor = durationType.encode(data, cursor);
        cursor = gtdDate.encode(data, cursor);
        if (buffer != null && buffer.length >= 83) {
            System.arraycopy(buffer, 78, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
        cursor = modifiedOrderId.encode(data, cursor);
        cursor = clearingData.encode(data, cursor);
        cursor = ownerData.encode(data, cursor);
        cursor = antiWashId.encode(data, cursor);
        cursor = antiWashInstruction.encode(data, cursor);
        if (buffer != null && buffer.length >= 190) {
            System.arraycopy(buffer, 170, data, cursor, 20); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 20, (byte) 0); // padding
        }
        cursor += 20;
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
        incomingMessagesHeader.clear();
        clearingData.clear();
        ownerData.clear();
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
            case "Group" -> Optional.of(group);
            case "Instrument" -> Optional.of(instrument);
            case "PriceType" -> Optional.of(priceType);
            case "VerbSide" -> Optional.of(verbSide);
            case "QuantitySign" -> Optional.of(quantitySign);
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            case "SpecialPriceTerm" -> Optional.of(specialPriceTerm);
            case "AdditionalPrice" -> Optional.of(additionalPrice);
            case "QuantityTerm" -> Optional.of(quantityTerm);
            case "AdditionalQuantity" -> Optional.of(additionalQuantity);
            case "DurationType" -> Optional.of(durationType);
            case "GtdDate" -> Optional.of(gtdDate);
            case "ModifiedOrderId" -> Optional.of(modifiedOrderId);
            case "AntiWashId" -> Optional.of(antiWashId);
            case "AntiWashInstruction" -> Optional.of(antiWashInstruction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderModification message)) {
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
        if (!(other instanceof OrderModification message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
