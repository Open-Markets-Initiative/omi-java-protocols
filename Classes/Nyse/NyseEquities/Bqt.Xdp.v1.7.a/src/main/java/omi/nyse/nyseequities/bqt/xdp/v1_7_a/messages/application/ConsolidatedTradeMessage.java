package omi.nyse.nyseequities.bqt.xdp.v1_7_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.AskPriceField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.AskVolumeField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.BidPriceField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.BidVolumeField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.LiquidityFlagField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.MarketIdField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.PriceField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.SourceTimeField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.SourceTimeNsField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.SymbolIndexField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.SymbolSeqNumberField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.TradeCondition1Field;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.TradeCondition2Field;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.TradeCondition3Field;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.TradeCondition4Field;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.TradeIdField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.TradeThroughExemptField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.VolumeField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.types.Field;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.types.Message;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.types.PrintOptions;

/**
 * Represents the ConsolidatedTradeMessage message from the Bqt protocol.
 *
 * <p>The Trade messages provided on the Trades feed are the same Trade messages provided to the Cta. All Trades are passed through and marked with the originating Market ID.</p>
 */
public final class ConsolidatedTradeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Consolidated Trade Message";

    /**
     * The time when this msg was generated in the order book, in seconds since Jan 1, 1970 00:00:00 UTC.
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * The nanosecond offset from the SourceTime
     */
    private final SourceTimeNsField sourceTimeNs = new SourceTimeNsField();

    /**
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * The unique ID of this message in the sequence of messages published for this specific symbol.
     */
    private final SymbolSeqNumberField symbolSeqNumber = new SymbolSeqNumberField();

    /**
     * The unique Trade ID assigned by the source system
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * The price. Use the PriceScaleCode in the Symbol Mapping msg). See the XDP Common Client Specification.
     */
    private final PriceField price = new PriceField();

    /**
     * The order quantity in shares.
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Settlement related conditions
     */
    private final TradeCondition1Field tradeCondition1 = new TradeCondition1Field();

    /**
     * The reason for Trade Through Exemptions
     */
    private final TradeCondition2Field tradeCondition2 = new TradeCondition2Field();

    /**
     * Extended hours/sequencing related conditions
     */
    private final TradeCondition3Field tradeCondition3 = new TradeCondition3Field();

    /**
     * SRO Required Detail
     */
    private final TradeCondition4Field tradeCondition4 = new TradeCondition4Field();

    /**
     * Trade Through Exempt
     */
    private final TradeThroughExemptField tradeThroughExempt = new TradeThroughExemptField();

    /**
     * This field indicates which side added liquidity to the trade. Bit Shift values: 0x01 Buy Side, 0x02 Sell Side, 0x04 No Liquidity added. A value of 32 or ' ' denotes information not available from source system.
     */
    private final LiquidityFlagField liquidityFlag = new LiquidityFlagField();

    /**
     * The Ask price. Use the Price scale from the symbol mapping index.
     */
    private final AskPriceField askPrice = new AskPriceField();

    /**
     * The Ask size
     */
    private final AskVolumeField askVolume = new AskVolumeField();

    /**
     * The Bid price. Use the Price scale from the symbol mapping index.
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * The Bid size
     */
    private final BidVolumeField bidVolume = new BidVolumeField();

    /**
     * ID of the Originating Market
     */
    private final MarketIdField marketId = new MarketIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sourceTime, sourceTimeNs, symbolIndex, symbolSeqNumber, tradeId, price, volume, tradeCondition1, tradeCondition2, tradeCondition3, tradeCondition4, tradeThroughExempt, liquidityFlag, askPrice, askVolume, bidPrice, bidVolume, marketId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The time when this msg was generated in the order book, in seconds since Jan 1, 1970 00:00:00 UTC.
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * The nanosecond offset from the SourceTime
     *
     * @return the SourceTimeNs field
     */
    public SourceTimeNsField sourceTimeNs() {
        return sourceTimeNs;
    }

    /**
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * The unique ID of this message in the sequence of messages published for this specific symbol.
     *
     * @return the SymbolSeqNumber field
     */
    public SymbolSeqNumberField symbolSeqNumber() {
        return symbolSeqNumber;
    }

    /**
     * The unique Trade ID assigned by the source system
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * The price. Use the PriceScaleCode in the Symbol Mapping msg). See the XDP Common Client Specification.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * The order quantity in shares.
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Settlement related conditions
     *
     * @return the TradeCondition1 field
     */
    public TradeCondition1Field tradeCondition1() {
        return tradeCondition1;
    }

    /**
     * The reason for Trade Through Exemptions
     *
     * @return the TradeCondition2 field
     */
    public TradeCondition2Field tradeCondition2() {
        return tradeCondition2;
    }

    /**
     * Extended hours/sequencing related conditions
     *
     * @return the TradeCondition3 field
     */
    public TradeCondition3Field tradeCondition3() {
        return tradeCondition3;
    }

    /**
     * SRO Required Detail
     *
     * @return the TradeCondition4 field
     */
    public TradeCondition4Field tradeCondition4() {
        return tradeCondition4;
    }

    /**
     * Trade Through Exempt
     *
     * @return the TradeThroughExempt field
     */
    public TradeThroughExemptField tradeThroughExempt() {
        return tradeThroughExempt;
    }

    /**
     * This field indicates which side added liquidity to the trade. Bit Shift values: 0x01 Buy Side, 0x02 Sell Side, 0x04 No Liquidity added. A value of 32 or ' ' denotes information not available from source system.
     *
     * @return the LiquidityFlag field
     */
    public LiquidityFlagField liquidityFlag() {
        return liquidityFlag;
    }

    /**
     * The Ask price. Use the Price scale from the symbol mapping index.
     *
     * @return the AskPrice field
     */
    public AskPriceField askPrice() {
        return askPrice;
    }

    /**
     * The Ask size
     *
     * @return the AskVolume field
     */
    public AskVolumeField askVolume() {
        return askVolume;
    }

    /**
     * The Bid price. Use the Price scale from the symbol mapping index.
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * The Bid size
     *
     * @return the BidVolume field
     */
    public BidVolumeField bidVolume() {
        return bidVolume;
    }

    /**
     * ID of the Originating Market
     *
     * @return the MarketId field
     */
    public MarketIdField marketId() {
        return marketId;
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
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!sourceTimeNs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeNsField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!symbolSeqNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolSeqNumberField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!tradeCondition1.parse(data, cursor)) {
            return false;
        }
        cursor += TradeCondition1Field.BYTE_LENGTH;
        if (!tradeCondition2.parse(data, cursor)) {
            return false;
        }
        cursor += TradeCondition2Field.BYTE_LENGTH;
        if (!tradeCondition3.parse(data, cursor)) {
            return false;
        }
        cursor += TradeCondition3Field.BYTE_LENGTH;
        if (!tradeCondition4.parse(data, cursor)) {
            return false;
        }
        cursor += TradeCondition4Field.BYTE_LENGTH;
        if (!tradeThroughExempt.parse(data, cursor)) {
            return false;
        }
        cursor += TradeThroughExemptField.BYTE_LENGTH;
        if (!liquidityFlag.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityFlagField.BYTE_LENGTH;
        if (!askPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceField.BYTE_LENGTH;
        if (!askVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AskVolumeField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!bidVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BidVolumeField.BYTE_LENGTH;
        return marketId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceTimeNs.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = symbolSeqNumber.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = tradeCondition1.encode(data, cursor);
        cursor = tradeCondition2.encode(data, cursor);
        cursor = tradeCondition3.encode(data, cursor);
        cursor = tradeCondition4.encode(data, cursor);
        cursor = tradeThroughExempt.encode(data, cursor);
        cursor = liquidityFlag.encode(data, cursor);
        cursor = askPrice.encode(data, cursor);
        cursor = askVolume.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = bidVolume.encode(data, cursor);
        cursor = marketId.encode(data, cursor);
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
            case "SourceTime" -> Optional.of(sourceTime);
            case "SourceTimeNs" -> Optional.of(sourceTimeNs);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SymbolSeqNumber" -> Optional.of(symbolSeqNumber);
            case "TradeId" -> Optional.of(tradeId);
            case "Price" -> Optional.of(price);
            case "Volume" -> Optional.of(volume);
            case "TradeCondition1" -> Optional.of(tradeCondition1);
            case "TradeCondition2" -> Optional.of(tradeCondition2);
            case "TradeCondition3" -> Optional.of(tradeCondition3);
            case "TradeCondition4" -> Optional.of(tradeCondition4);
            case "TradeThroughExempt" -> Optional.of(tradeThroughExempt);
            case "LiquidityFlag" -> Optional.of(liquidityFlag);
            case "AskPrice" -> Optional.of(askPrice);
            case "AskVolume" -> Optional.of(askVolume);
            case "BidPrice" -> Optional.of(bidPrice);
            case "BidVolume" -> Optional.of(bidVolume);
            case "MarketId" -> Optional.of(marketId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ConsolidatedTradeMessage message)) {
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
        if (!(other instanceof ConsolidatedTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
