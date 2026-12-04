package omi.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.AggressorFlagField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.ClOrderIdField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.ExecBrokerField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.ExecTypeField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.ExecutionIdField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.FillAmtField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.FillRateField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.InstrumentIndexField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.LeavesAmtField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.OrderIdField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.SettleDateField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.SideField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.TradeDateField;
import omi.currenex.currenexforex.orderservice.cbp.v26.fields.TransactTimeField;
import omi.currenex.currenexforex.orderservice.cbp.v26.types.Field;
import omi.currenex.currenexforex.orderservice.cbp.v26.types.Message;
import omi.currenex.currenexforex.orderservice.cbp.v26.types.PrintOptions;

/**
 * Represents the Trade message from the OrderService protocol.
 *
 * <p>Trade execution notification</p>
 */
public final class Trade implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'T';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 85;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade";

    /**
     * Client order ID
     */
    private final ClOrderIdField clOrderId = new ClOrderIdField();

    /**
     * Assigned server order ID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Numeric instrument identifier
     */
    private final InstrumentIndexField instrumentIndex = new InstrumentIndexField();

    /**
     * B=Buy,S=Sell
     */
    private final SideField side = new SideField();

    /**
     * Filled amount
     */
    private final FillAmtField fillAmt = new FillAmtField();

    /**
     * Filled rate
     */
    private final FillRateField fillRate = new FillRateField();

    /**
     * Broker code
     */
    private final ExecBrokerField execBroker = new ExecBrokerField();

    /**
     * Trade identifier
     */
    private final ExecutionIdField executionId = new ExecutionIdField();

    /**
     * Execution Type
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * Settlement timestamp ms
     */
    private final SettleDateField settleDate = new SettleDateField();

    /**
     * Trade date timestamp ms
     */
    private final TradeDateField tradeDate = new TradeDateField();

    /**
     * Transaction timestamp ms
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * Remaining amount
     */
    private final LeavesAmtField leavesAmt = new LeavesAmtField();

    /**
     * Aggressor Flag
     */
    private final AggressorFlagField aggressorFlag = new AggressorFlagField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clOrderId, orderId, instrumentIndex, side, fillAmt, fillRate, execBroker, executionId, execType, settleDate, tradeDate, transactTime, leavesAmt, aggressorFlag);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Client order ID
     *
     * @return the ClOrderId field
     */
    public ClOrderIdField clOrderId() {
        return clOrderId;
    }

    /**
     * Assigned server order ID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Numeric instrument identifier
     *
     * @return the InstrumentIndex field
     */
    public InstrumentIndexField instrumentIndex() {
        return instrumentIndex;
    }

    /**
     * B=Buy,S=Sell
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Filled amount
     *
     * @return the FillAmt field
     */
    public FillAmtField fillAmt() {
        return fillAmt;
    }

    /**
     * Filled rate
     *
     * @return the FillRate field
     */
    public FillRateField fillRate() {
        return fillRate;
    }

    /**
     * Broker code
     *
     * @return the ExecBroker field
     */
    public ExecBrokerField execBroker() {
        return execBroker;
    }

    /**
     * Trade identifier
     *
     * @return the ExecutionId field
     */
    public ExecutionIdField executionId() {
        return executionId;
    }

    /**
     * Execution Type
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * Settlement timestamp ms
     *
     * @return the SettleDate field
     */
    public SettleDateField settleDate() {
        return settleDate;
    }

    /**
     * Trade date timestamp ms
     *
     * @return the TradeDate field
     */
    public TradeDateField tradeDate() {
        return tradeDate;
    }

    /**
     * Transaction timestamp ms
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * Remaining amount
     *
     * @return the LeavesAmt field
     */
    public LeavesAmtField leavesAmt() {
        return leavesAmt;
    }

    /**
     * Aggressor Flag
     *
     * @return the AggressorFlag field
     */
    public AggressorFlagField aggressorFlag() {
        return aggressorFlag;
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
        if (!clOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrderIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!instrumentIndex.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIndexField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!fillAmt.parse(data, cursor)) {
            return false;
        }
        cursor += FillAmtField.BYTE_LENGTH;
        if (!fillRate.parse(data, cursor)) {
            return false;
        }
        cursor += FillRateField.BYTE_LENGTH;
        if (!execBroker.parse(data, cursor)) {
            return false;
        }
        cursor += ExecBrokerField.BYTE_LENGTH;
        if (!executionId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionIdField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!settleDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettleDateField.BYTE_LENGTH;
        if (!tradeDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradeDateField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!leavesAmt.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesAmtField.BYTE_LENGTH;
        return aggressorFlag.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clOrderId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = instrumentIndex.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = fillAmt.encode(data, cursor);
        cursor = fillRate.encode(data, cursor);
        cursor = execBroker.encode(data, cursor);
        cursor = executionId.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = settleDate.encode(data, cursor);
        cursor = tradeDate.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = leavesAmt.encode(data, cursor);
        cursor = aggressorFlag.encode(data, cursor);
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
            case "ClOrderId" -> Optional.of(clOrderId);
            case "OrderId" -> Optional.of(orderId);
            case "InstrumentIndex" -> Optional.of(instrumentIndex);
            case "Side" -> Optional.of(side);
            case "FillAmt" -> Optional.of(fillAmt);
            case "FillRate" -> Optional.of(fillRate);
            case "ExecBroker" -> Optional.of(execBroker);
            case "ExecutionId" -> Optional.of(executionId);
            case "ExecType" -> Optional.of(execType);
            case "SettleDate" -> Optional.of(settleDate);
            case "TradeDate" -> Optional.of(tradeDate);
            case "TransactTime" -> Optional.of(transactTime);
            case "LeavesAmt" -> Optional.of(leavesAmt);
            case "AggressorFlag" -> Optional.of(aggressorFlag);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof Trade message)) {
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
        if (!(other instanceof Trade message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
