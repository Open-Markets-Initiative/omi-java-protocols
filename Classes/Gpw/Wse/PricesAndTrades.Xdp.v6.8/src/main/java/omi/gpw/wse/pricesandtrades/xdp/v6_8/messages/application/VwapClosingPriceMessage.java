package omi.gpw.wse.pricesandtrades.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.AdjustedClosingPriceField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.AmountTradedField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.ClosingPriceField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.ClosingPriceRuleField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.NbTradesField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.QtySharesField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.ScaleCodeField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.SendingIndicatorField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.fields.SystemIdField;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.types.Field;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.types.Message;
import omi.gpw.wse.pricesandtrades.xdp.v6_8.types.PrintOptions;

/**
 * Represents the VwapClosingPriceMessage message from the PricesAndTrades protocol.
 *
 * <p>This message contains the Volume-Weighted Average Price for an instrument, along with few statistical information related to the cumulated traded value and volume</p>
 */
public final class VwapClosingPriceMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Vwap Closing Price Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 47, 5 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the Trade generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * Indicates the "sending mode"
     */
    private final SendingIndicatorField sendingIndicator = new SendingIndicatorField();

    /**
     * Indicates the Closing Price calculation rule
     */
    private final ClosingPriceRuleField closingPriceRule = new ClosingPriceRuleField();

    /**
     * Current VWAP/Closing Price (To be calculated with the ScaleCode) Not Provided for Derivatives
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Adjusted VWAP/Closing Price (To be calculated with the ScaleCode)
     */
    private final AdjustedClosingPriceField adjustedClosingPrice = new AdjustedClosingPriceField();

    /**
     * Number of Trades executed on this Instrument since the beginning of the Trading Day
     */
    private final NbTradesField nbTrades = new NbTradesField();

    /**
     * Total cumulated amount traded on this instrument since the beginning of the Trading day (To be calculated with the ScaleCode) Not Provided for Derivatives
     */
    private final AmountTradedField amountTraded = new AmountTradedField();

    /**
     * Cumulated Quantity traded (number of securities) on this instrument since the beginning of the Trading Day Not Provided for Derivatives
     */
    private final QtySharesField qtyShares = new QtySharesField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Applicable to ClosingPrice, AdjustedClosingPrice and AmountTraded
     */
    private final ScaleCodeField scaleCode = new ScaleCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, sendingIndicator, closingPriceRule, closingPrice, adjustedClosingPrice, nbTrades, amountTraded, qtyShares, systemId, sourceTimeMicroSecs, scaleCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the Trade generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * Indicates the "sending mode"
     *
     * @return the SendingIndicator field
     */
    public SendingIndicatorField sendingIndicator() {
        return sendingIndicator;
    }

    /**
     * Indicates the Closing Price calculation rule
     *
     * @return the ClosingPriceRule field
     */
    public ClosingPriceRuleField closingPriceRule() {
        return closingPriceRule;
    }

    /**
     * Current VWAP/Closing Price (To be calculated with the ScaleCode) Not Provided for Derivatives
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Adjusted VWAP/Closing Price (To be calculated with the ScaleCode)
     *
     * @return the AdjustedClosingPrice field
     */
    public AdjustedClosingPriceField adjustedClosingPrice() {
        return adjustedClosingPrice;
    }

    /**
     * Number of Trades executed on this Instrument since the beginning of the Trading Day
     *
     * @return the NbTrades field
     */
    public NbTradesField nbTrades() {
        return nbTrades;
    }

    /**
     * Total cumulated amount traded on this instrument since the beginning of the Trading day (To be calculated with the ScaleCode) Not Provided for Derivatives
     *
     * @return the AmountTraded field
     */
    public AmountTradedField amountTraded() {
        return amountTraded;
    }

    /**
     * Cumulated Quantity traded (number of securities) on this instrument since the beginning of the Trading Day Not Provided for Derivatives
     *
     * @return the QtyShares field
     */
    public QtySharesField qtyShares() {
        return qtyShares;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of micro seconds
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Applicable to ClosingPrice, AdjustedClosingPrice and AmountTraded
     *
     * @return the ScaleCode field
     */
    public ScaleCodeField scaleCode() {
        return scaleCode;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!sendingIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SendingIndicatorField.BYTE_LENGTH;
        if (!closingPriceRule.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceRuleField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!adjustedClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AdjustedClosingPriceField.BYTE_LENGTH;
        if (!nbTrades.parse(data, cursor)) {
            return false;
        }
        cursor += NbTradesField.BYTE_LENGTH;
        if (!amountTraded.parse(data, cursor)) {
            return false;
        }
        cursor += AmountTradedField.BYTE_LENGTH;
        if (!qtyShares.parse(data, cursor)) {
            return false;
        }
        cursor += QtySharesField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!scaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += ScaleCodeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = sendingIndicator.encode(data, cursor);
        cursor = closingPriceRule.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = adjustedClosingPrice.encode(data, cursor);
        cursor = nbTrades.encode(data, cursor);
        cursor = amountTraded.encode(data, cursor);
        cursor = qtyShares.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = scaleCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 52) {
            System.arraycopy(buffer, 47, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SendingIndicator" -> Optional.of(sendingIndicator);
            case "ClosingPriceRule" -> Optional.of(closingPriceRule);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "AdjustedClosingPrice" -> Optional.of(adjustedClosingPrice);
            case "NbTrades" -> Optional.of(nbTrades);
            case "AmountTraded" -> Optional.of(amountTraded);
            case "QtyShares" -> Optional.of(qtyShares);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "ScaleCode" -> Optional.of(scaleCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof VwapClosingPriceMessage message)) {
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
        if (!(other instanceof VwapClosingPriceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
