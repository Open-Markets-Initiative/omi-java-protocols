package omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.AlgorithmicTradeIndicatorField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.CounterpartyCodeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ExecTypeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.InstrumentIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.LastPxField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.LastQtyField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.SecondaryTradeReportIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.SettlementDateField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.SideField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TradeIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TradeReportIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TradeReportRefIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TradeReportTransTypeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TradeReportTypeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TradeTypeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.structs.TcrParty;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * Represents the TradeCaptureReportSingle message from the OrderEntry protocol.
 *
 * <p>Trade Capture Report - single side</p>
 */
public final class TradeCaptureReportSingle implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 182;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Capture Report Single";

    /**
     * ID of the instrument being traded
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Unique identifier of the trade capture report
     */
    private final TradeReportIdField tradeReportId = new TradeReportIdField();

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     */
    private final SecondaryTradeReportIdField secondaryTradeReportId = new SecondaryTradeReportIdField();

    /**
     * ID of the trade
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Identifies Trade Report message transaction type
     */
    private final TradeReportTransTypeField tradeReportTransType = new TradeReportTransTypeField();

    /**
     * Type of Trade Report
     */
    private final TradeReportTypeField tradeReportType = new TradeReportTypeField();

    /**
     * Type of trade
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * Indicates algorithmic trader
     */
    private final AlgorithmicTradeIndicatorField algorithmicTradeIndicator = new AlgorithmicTradeIndicatorField();

    /**
     * Type of execution being reported. Uses subset of ExecType for trade capture reports
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * Reference identifier used with Cancel and Replace transaction types. The TradeReportID that is being referenced for trade correction or cancelation
     */
    private final TradeReportRefIdField tradeReportRefId = new TradeReportRefIdField();

    /**
     * Quantity (e.g. shares) bought/sold on this (last) fill
     */
    private final LastQtyField lastQty = new LastQtyField();

    /**
     * Price of this (last) fill
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * Settlement date of the trade is equal to current date plus actual settlement offset calendar days
     */
    private final SettlementDateField settlementDate = new SettlementDateField();

    /**
     * Indicates the order's side (buy or sell)
     */
    private final SideField side = new SideField();

    /**
     * Participant code of the counterparty
     */
    private final CounterpartyCodeField counterpartyCode = new CounterpartyCodeField();

    /**
     * TcrParty
     */
    private final TcrParty tcrParty = new TcrParty();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(instrumentId), List.<Field>of(tradeReportId), List.<Field>of(secondaryTradeReportId), List.<Field>of(tradeId), List.<Field>of(tradeReportTransType), List.<Field>of(tradeReportType), List.<Field>of(tradeType), List.<Field>of(algorithmicTradeIndicator), List.<Field>of(execType), List.<Field>of(tradeReportRefId), List.<Field>of(lastQty), List.<Field>of(lastPx), List.<Field>of(settlementDate), List.<Field>of(side), List.<Field>of(counterpartyCode), tcrParty.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * ID of the instrument being traded
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Unique identifier of the trade capture report
     *
     * @return the TradeReportId field
     */
    public TradeReportIdField tradeReportId() {
        return tradeReportId;
    }

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the SecondaryTradeReportId field
     */
    public SecondaryTradeReportIdField secondaryTradeReportId() {
        return secondaryTradeReportId;
    }

    /**
     * ID of the trade
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Identifies Trade Report message transaction type
     *
     * @return the TradeReportTransType field
     */
    public TradeReportTransTypeField tradeReportTransType() {
        return tradeReportTransType;
    }

    /**
     * Type of Trade Report
     *
     * @return the TradeReportType field
     */
    public TradeReportTypeField tradeReportType() {
        return tradeReportType;
    }

    /**
     * Type of trade
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * Indicates algorithmic trader
     *
     * @return the AlgorithmicTradeIndicator field
     */
    public AlgorithmicTradeIndicatorField algorithmicTradeIndicator() {
        return algorithmicTradeIndicator;
    }

    /**
     * Type of execution being reported. Uses subset of ExecType for trade capture reports
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * Reference identifier used with Cancel and Replace transaction types. The TradeReportID that is being referenced for trade correction or cancelation
     *
     * @return the TradeReportRefId field
     */
    public TradeReportRefIdField tradeReportRefId() {
        return tradeReportRefId;
    }

    /**
     * Quantity (e.g. shares) bought/sold on this (last) fill
     *
     * @return the LastQty field
     */
    public LastQtyField lastQty() {
        return lastQty;
    }

    /**
     * Price of this (last) fill
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * Settlement date of the trade is equal to current date plus actual settlement offset calendar days
     *
     * @return the SettlementDate field
     */
    public SettlementDateField settlementDate() {
        return settlementDate;
    }

    /**
     * Indicates the order's side (buy or sell)
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Participant code of the counterparty
     *
     * @return the CounterpartyCode field
     */
    public CounterpartyCodeField counterpartyCode() {
        return counterpartyCode;
    }

    /**
     * TcrParty
     *
     * @return the TcrParty record
     */
    public TcrParty tcrParty() {
        return tcrParty;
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
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!tradeReportId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportIdField.BYTE_LENGTH;
        if (!secondaryTradeReportId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryTradeReportIdField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!tradeReportTransType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportTransTypeField.BYTE_LENGTH;
        if (!tradeReportType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportTypeField.BYTE_LENGTH;
        if (!tradeType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTypeField.BYTE_LENGTH;
        if (!algorithmicTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AlgorithmicTradeIndicatorField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!tradeReportRefId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportRefIdField.BYTE_LENGTH;
        if (!lastQty.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!settlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDateField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!counterpartyCode.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartyCodeField.BYTE_LENGTH;
        return tcrParty.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentId.encode(data, cursor);
        cursor = tradeReportId.encode(data, cursor);
        cursor = secondaryTradeReportId.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = tradeReportTransType.encode(data, cursor);
        cursor = tradeReportType.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        cursor = algorithmicTradeIndicator.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = tradeReportRefId.encode(data, cursor);
        cursor = lastQty.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = settlementDate.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = counterpartyCode.encode(data, cursor);
        cursor = tcrParty.encode(data, cursor);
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
        tcrParty.clear();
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
            case "InstrumentId" -> Optional.of(instrumentId);
            case "TradeReportId" -> Optional.of(tradeReportId);
            case "SecondaryTradeReportId" -> Optional.of(secondaryTradeReportId);
            case "TradeId" -> Optional.of(tradeId);
            case "TradeReportTransType" -> Optional.of(tradeReportTransType);
            case "TradeReportType" -> Optional.of(tradeReportType);
            case "TradeType" -> Optional.of(tradeType);
            case "AlgorithmicTradeIndicator" -> Optional.of(algorithmicTradeIndicator);
            case "ExecType" -> Optional.of(execType);
            case "TradeReportRefId" -> Optional.of(tradeReportRefId);
            case "LastQty" -> Optional.of(lastQty);
            case "LastPx" -> Optional.of(lastPx);
            case "SettlementDate" -> Optional.of(settlementDate);
            case "Side" -> Optional.of(side);
            case "CounterpartyCode" -> Optional.of(counterpartyCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeCaptureReportSingle message)) {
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
        if (!(other instanceof TradeCaptureReportSingle message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
