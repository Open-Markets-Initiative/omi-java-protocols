package omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.ApplSeqNumField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.AskApplSeqNumField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.BidApplSeqNumField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.ChannelNoField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.ExecTypeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.MdStreamIdField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.SecurityIdField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.SecurityIdSourceField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.SettlPeriodField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.SettlTypeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.TradeMoneyField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.TradePriceField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.TradeQtyField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.TransactTimeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Field;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Message;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.PrintOptions;

/**
 * Represents the BondSpotMatchingLargeTradeTickMessage message from the MulticastMarketData protocol.
 *
 * <p>Trade tick of large lot matching in spot bond trading, market data category 011, published in real time.</p>
 */
public final class BondSpotMatchingLargeTradeTickMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bond Spot Matching Large Trade Tick Message";

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Message sequence number, counting from 1
     */
    private final ApplSeqNumField applSeqNum = new ApplSeqNumField();

    /**
     * Market data category
     */
    private final MdStreamIdField mdStreamId = new MdStreamIdField();

    /**
     * Security code, six digits behind two leading spaces
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Security code source, behind one leading space
     */
    private final SecurityIdSourceField securityIdSource = new SecurityIdSourceField();

    /**
     * Buy order index, counting from 1; 0 means no corresponding order
     */
    private final BidApplSeqNumField bidApplSeqNum = new BidApplSeqNumField();

    /**
     * Sell order index, counting from 1; 0 means no corresponding order
     */
    private final AskApplSeqNumField askApplSeqNum = new AskApplSeqNumField();

    /**
     * Trade price
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * Trade quantity
     */
    private final TradeQtyField tradeQty = new TradeQtyField();

    /**
     * Trade value in yuan
     */
    private final TradeMoneyField tradeMoney = new TradeMoneyField();

    /**
     * Execution type
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * Order time
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * Settlement period
     */
    private final SettlPeriodField settlPeriod = new SettlPeriodField();

    /**
     * Settlement method
     */
    private final SettlTypeField settlType = new SettlTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(channelNo, applSeqNum, mdStreamId, securityId, securityIdSource, bidApplSeqNum, askApplSeqNum, tradePrice, tradeQty, tradeMoney, execType, transactTime, settlPeriod, settlType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Channel code
     *
     * @return the ChannelNo field
     */
    public ChannelNoField channelNo() {
        return channelNo;
    }

    /**
     * Message sequence number, counting from 1
     *
     * @return the ApplSeqNum field
     */
    public ApplSeqNumField applSeqNum() {
        return applSeqNum;
    }

    /**
     * Market data category
     *
     * @return the MdStreamId field
     */
    public MdStreamIdField mdStreamId() {
        return mdStreamId;
    }

    /**
     * Security code, six digits behind two leading spaces
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Security code source, behind one leading space
     *
     * @return the SecurityIdSource field
     */
    public SecurityIdSourceField securityIdSource() {
        return securityIdSource;
    }

    /**
     * Buy order index, counting from 1; 0 means no corresponding order
     *
     * @return the BidApplSeqNum field
     */
    public BidApplSeqNumField bidApplSeqNum() {
        return bidApplSeqNum;
    }

    /**
     * Sell order index, counting from 1; 0 means no corresponding order
     *
     * @return the AskApplSeqNum field
     */
    public AskApplSeqNumField askApplSeqNum() {
        return askApplSeqNum;
    }

    /**
     * Trade price
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * Trade quantity
     *
     * @return the TradeQty field
     */
    public TradeQtyField tradeQty() {
        return tradeQty;
    }

    /**
     * Trade value in yuan
     *
     * @return the TradeMoney field
     */
    public TradeMoneyField tradeMoney() {
        return tradeMoney;
    }

    /**
     * Execution type
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * Order time
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * Settlement period
     *
     * @return the SettlPeriod field
     */
    public SettlPeriodField settlPeriod() {
        return settlPeriod;
    }

    /**
     * Settlement method
     *
     * @return the SettlType field
     */
    public SettlTypeField settlType() {
        return settlType;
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
        if (!channelNo.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelNoField.BYTE_LENGTH;
        if (!applSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += ApplSeqNumField.BYTE_LENGTH;
        if (!mdStreamId.parse(data, cursor)) {
            return false;
        }
        cursor += MdStreamIdField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!securityIdSource.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdSourceField.BYTE_LENGTH;
        if (!bidApplSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += BidApplSeqNumField.BYTE_LENGTH;
        if (!askApplSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += AskApplSeqNumField.BYTE_LENGTH;
        if (!tradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceField.BYTE_LENGTH;
        if (!tradeQty.parse(data, cursor)) {
            return false;
        }
        cursor += TradeQtyField.BYTE_LENGTH;
        if (!tradeMoney.parse(data, cursor)) {
            return false;
        }
        cursor += TradeMoneyField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!settlPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlPeriodField.BYTE_LENGTH;
        return settlType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = channelNo.encode(data, cursor);
        cursor = applSeqNum.encode(data, cursor);
        cursor = mdStreamId.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
        cursor = bidApplSeqNum.encode(data, cursor);
        cursor = askApplSeqNum.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = tradeQty.encode(data, cursor);
        cursor = tradeMoney.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = settlPeriod.encode(data, cursor);
        cursor = settlType.encode(data, cursor);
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
            case "ChannelNo" -> Optional.of(channelNo);
            case "ApplSeqNum" -> Optional.of(applSeqNum);
            case "MdStreamId" -> Optional.of(mdStreamId);
            case "SecurityId" -> Optional.of(securityId);
            case "SecurityIdSource" -> Optional.of(securityIdSource);
            case "BidApplSeqNum" -> Optional.of(bidApplSeqNum);
            case "AskApplSeqNum" -> Optional.of(askApplSeqNum);
            case "TradePrice" -> Optional.of(tradePrice);
            case "TradeQty" -> Optional.of(tradeQty);
            case "TradeMoney" -> Optional.of(tradeMoney);
            case "ExecType" -> Optional.of(execType);
            case "TransactTime" -> Optional.of(transactTime);
            case "SettlPeriod" -> Optional.of(settlPeriod);
            case "SettlType" -> Optional.of(settlType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondSpotMatchingLargeTradeTickMessage message)) {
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
        if (!(other instanceof BondSpotMatchingLargeTradeTickMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
