package omi.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ActionField2;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.AggressorField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.AsOfDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.BoqListField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DealIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DealSourceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DealTimeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ExchangeOrderTypeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderIdBuyField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderIdSellField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ParticipantIdBuyField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ParticipantIdSellField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.PriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.PrintableField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.QuantityField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampNanosecondsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TradeConditionField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TradeReportTypeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TradeSlipNumberField;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Field;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.PrintOptions;

/**
 * Represents the TradeTickerMessage message from the Mdf protocol.
 *
 * <p>Publishes Trade Ticker.</p>
 */
public final class TradeTickerMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'i';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 91;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Ticker Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final TimestampNanosecondsField timestampNanoseconds = new TimestampNanosecondsField();

    /**
     * Denotes the primary identifier of an order book.
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * Deal identifier
     */
    private final DealIdField dealId = new DealIdField();

    /**
     * Deal source
     */
    private final DealSourceField dealSource = new DealSourceField();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * Quantity
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Nano seconds since Epoch
     */
    private final DealTimeField dealTime = new DealTimeField();

    /**
     * Currently set to 0. This field will be used in future releases
     */
    private final ActionField2 action = new ActionField2();

    /**
     * Aggressor side
     */
    private final AggressorField aggressor = new AggressorField();

    /**
     * 0 (zero) indicates not a trade report.
     */
    private final TradeReportTypeField tradeReportType = new TradeReportTypeField();

    /**
     * Printable
     */
    private final PrintableField printable = new PrintableField();

    /**
     * As of Date if populated, else zero
     */
    private final AsOfDateField asOfDate = new AsOfDateField();

    /**
     * Corporate action codes. May be null filled.
     */
    private final BoqListField boqList = new BoqListField();

    /**
     * Participant ID of participant on Buy side if public. Null otherwise.
     */
    private final ParticipantIdBuyField participantIdBuy = new ParticipantIdBuyField();

    /**
     * ID of order on buy side if public. Zero otherwise.
     */
    private final OrderIdBuyField orderIdBuy = new OrderIdBuyField();

    /**
     * Participant ID of participant on Sell side if public. Null otherwise.
     */
    private final ParticipantIdSellField participantIdSell = new ParticipantIdSellField();

    /**
     * ID of order on sell side if public. Zero otherwise.
     */
    private final OrderIdSellField orderIdSell = new OrderIdSellField();

    /**
     * TSN.
     */
    private final TradeSlipNumberField tradeSlipNumber = new TradeSlipNumberField();

    /**
     * Exchange Order Type.
     */
    private final ExchangeOrderTypeField exchangeOrderType = new ExchangeOrderTypeField();

    /**
     * Trade Condition.
     */
    private final TradeConditionField tradeCondition = new TradeConditionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampNanoseconds, orderBookId, dealId, dealSource, price, quantity, dealTime, action, aggressor, tradeReportType, printable, asOfDate, boqList, participantIdBuy, orderIdBuy, participantIdSell, orderIdSell, tradeSlipNumber, exchangeOrderType, tradeCondition);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the TimestampNanoseconds field
     */
    public TimestampNanosecondsField timestampNanoseconds() {
        return timestampNanoseconds;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * Deal identifier
     *
     * @return the DealId field
     */
    public DealIdField dealId() {
        return dealId;
    }

    /**
     * Deal source
     *
     * @return the DealSource field
     */
    public DealSourceField dealSource() {
        return dealSource;
    }

    /**
     * Price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Quantity
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Nano seconds since Epoch
     *
     * @return the DealTime field
     */
    public DealTimeField dealTime() {
        return dealTime;
    }

    /**
     * Currently set to 0. This field will be used in future releases
     *
     * @return the Action field
     */
    public ActionField2 action() {
        return action;
    }

    /**
     * Aggressor side
     *
     * @return the Aggressor field
     */
    public AggressorField aggressor() {
        return aggressor;
    }

    /**
     * 0 (zero) indicates not a trade report.
     *
     * @return the TradeReportType field
     */
    public TradeReportTypeField tradeReportType() {
        return tradeReportType;
    }

    /**
     * Printable
     *
     * @return the Printable field
     */
    public PrintableField printable() {
        return printable;
    }

    /**
     * As of Date if populated, else zero
     *
     * @return the AsOfDate field
     */
    public AsOfDateField asOfDate() {
        return asOfDate;
    }

    /**
     * Corporate action codes. May be null filled.
     *
     * @return the BoqList field
     */
    public BoqListField boqList() {
        return boqList;
    }

    /**
     * Participant ID of participant on Buy side if public. Null otherwise.
     *
     * @return the ParticipantIdBuy field
     */
    public ParticipantIdBuyField participantIdBuy() {
        return participantIdBuy;
    }

    /**
     * ID of order on buy side if public. Zero otherwise.
     *
     * @return the OrderIdBuy field
     */
    public OrderIdBuyField orderIdBuy() {
        return orderIdBuy;
    }

    /**
     * Participant ID of participant on Sell side if public. Null otherwise.
     *
     * @return the ParticipantIdSell field
     */
    public ParticipantIdSellField participantIdSell() {
        return participantIdSell;
    }

    /**
     * ID of order on sell side if public. Zero otherwise.
     *
     * @return the OrderIdSell field
     */
    public OrderIdSellField orderIdSell() {
        return orderIdSell;
    }

    /**
     * TSN.
     *
     * @return the TradeSlipNumber field
     */
    public TradeSlipNumberField tradeSlipNumber() {
        return tradeSlipNumber;
    }

    /**
     * Exchange Order Type.
     *
     * @return the ExchangeOrderType field
     */
    public ExchangeOrderTypeField exchangeOrderType() {
        return exchangeOrderType;
    }

    /**
     * Trade Condition.
     *
     * @return the TradeCondition field
     */
    public TradeConditionField tradeCondition() {
        return tradeCondition;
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
        return Optional.ofNullable(dealTime.value());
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
        if (!timestampNanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampNanosecondsField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!dealId.parse(data, cursor)) {
            return false;
        }
        cursor += DealIdField.BYTE_LENGTH;
        if (!dealSource.parse(data, cursor)) {
            return false;
        }
        cursor += DealSourceField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!dealTime.parse(data, cursor)) {
            return false;
        }
        cursor += DealTimeField.BYTE_LENGTH;
        if (!action.parse(data, cursor)) {
            return false;
        }
        cursor += ActionField2.BYTE_LENGTH;
        if (!aggressor.parse(data, cursor)) {
            return false;
        }
        cursor += AggressorField.BYTE_LENGTH;
        if (!tradeReportType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportTypeField.BYTE_LENGTH;
        if (!printable.parse(data, cursor)) {
            return false;
        }
        cursor += PrintableField.BYTE_LENGTH;
        if (!asOfDate.parse(data, cursor)) {
            return false;
        }
        cursor += AsOfDateField.BYTE_LENGTH;
        if (!boqList.parse(data, cursor)) {
            return false;
        }
        cursor += BoqListField.BYTE_LENGTH;
        if (!participantIdBuy.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdBuyField.BYTE_LENGTH;
        if (!orderIdBuy.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdBuyField.BYTE_LENGTH;
        if (!participantIdSell.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdSellField.BYTE_LENGTH;
        if (!orderIdSell.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdSellField.BYTE_LENGTH;
        if (!tradeSlipNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeSlipNumberField.BYTE_LENGTH;
        if (!exchangeOrderType.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeOrderTypeField.BYTE_LENGTH;
        return tradeCondition.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampNanoseconds.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = dealId.encode(data, cursor);
        cursor = dealSource.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = dealTime.encode(data, cursor);
        cursor = action.encode(data, cursor);
        cursor = aggressor.encode(data, cursor);
        cursor = tradeReportType.encode(data, cursor);
        cursor = printable.encode(data, cursor);
        cursor = asOfDate.encode(data, cursor);
        cursor = boqList.encode(data, cursor);
        cursor = participantIdBuy.encode(data, cursor);
        cursor = orderIdBuy.encode(data, cursor);
        cursor = participantIdSell.encode(data, cursor);
        cursor = orderIdSell.encode(data, cursor);
        cursor = tradeSlipNumber.encode(data, cursor);
        cursor = exchangeOrderType.encode(data, cursor);
        cursor = tradeCondition.encode(data, cursor);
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
            case "TimestampNanoseconds" -> Optional.of(timestampNanoseconds);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "DealId" -> Optional.of(dealId);
            case "DealSource" -> Optional.of(dealSource);
            case "Price" -> Optional.of(price);
            case "Quantity" -> Optional.of(quantity);
            case "DealTime" -> Optional.of(dealTime);
            case "Action" -> Optional.of(action);
            case "Aggressor" -> Optional.of(aggressor);
            case "TradeReportType" -> Optional.of(tradeReportType);
            case "Printable" -> Optional.of(printable);
            case "AsOfDate" -> Optional.of(asOfDate);
            case "BoqList" -> Optional.of(boqList);
            case "ParticipantIdBuy" -> Optional.of(participantIdBuy);
            case "OrderIdBuy" -> Optional.of(orderIdBuy);
            case "ParticipantIdSell" -> Optional.of(participantIdSell);
            case "OrderIdSell" -> Optional.of(orderIdSell);
            case "TradeSlipNumber" -> Optional.of(tradeSlipNumber);
            case "ExchangeOrderType" -> Optional.of(exchangeOrderType);
            case "TradeCondition" -> Optional.of(tradeCondition);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeTickerMessage message)) {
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
        if (!(other instanceof TradeTickerMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
