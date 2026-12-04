package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.CumulativeQuantityField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.HighestPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LowestPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OpeningTradeIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PriceScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.QuoteLinkIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SmallTradeIndicatorField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceSeqNumField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SymbolIndexField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TickDirectionField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TradCond2Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TradCond3Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TradeIdNumberField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TradeOriginField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VariationLastPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VariationScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VolumeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the TradeFullInformationMessage message from the MarketData protocol.
 *
 * <p>A Trade Full Information message carries a trade along with the cumulated statistics of the instrument for the trading day.</p>
 */
public final class TradeFullInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Full Information Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 50, 2 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * Unique numeric and increasing Identifier of the trade, set by the trading engine
     */
    private final TradeIdNumberField tradeIdNumber = new TradeIdNumberField();

    /**
     * Identifies a unique quote that the Trade executed against
     */
    private final QuoteLinkIdField quoteLinkId = new QuoteLinkIdField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * Price of the trade (To be calculated with the PriceScaleCode)
     */
    private final PriceField price = new PriceField();

    /**
     * Number of shares transacted in this trade
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Cumulative number of shares traded on UTP/NSC since the start of the current trading session
     */
    private final CumulativeQuantityField cumulativeQuantity = new CumulativeQuantityField();

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     */
    private final HighestPriceField highestPrice = new HighestPriceField();

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     */
    private final LowestPriceField lowestPrice = new LowestPriceField();

    /**
     * Percentage variation of today’s price/last reference price(To be calculated with the VariationScaleCode)
     */
    private final VariationLastPriceField variationLastPrice = new VariationLastPriceField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * QATAR EXCHANGE ONLY: This field indicates if the trade is a small trade or not
     */
    private final SmallTradeIndicatorField smallTradeIndicator = new SmallTradeIndicatorField();

    /**
     * Sequencing related conditions, Last of a series of trades at the same price
     */
    private final TradCond2Field tradCond2 = new TradCond2Field();

    /**
     * Trade related conditions, Cross trade indicator
     */
    private final TradCond3Field tradCond3 = new TradCond3Field();

    /**
     * QATAR EXCHANGE ONLY: This field indicates the origin of the trade
     */
    private final TradeOriginField tradeOrigin = new TradeOriginField();

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price, valid values: ‘+’ - positive ‘-‘ - negative ‘0’ - no variation or data field not significant Null - not significant
     */
    private final TickDirectionField tickDirection = new TickDirectionField();

    /**
     * If the trade took place during the opening auction or during the core session
     */
    private final OpeningTradeIndicatorField openingTradeIndicator = new OpeningTradeIndicatorField();

    /**
     * To be combined with Variation
     */
    private final VariationScaleCodeField variationScaleCode = new VariationScaleCodeField();

    /**
     * To be combined with IMPrice
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, tradeIdNumber, quoteLinkId, sourceSeqNum, price, volume, cumulativeQuantity, highestPrice, lowestPrice, variationLastPrice, systemId, sourceTimeMicroSecs, smallTradeIndicator, tradCond2, tradCond3, tradeOrigin, tickDirection, openingTradeIndicator, variationScaleCode, priceScaleCode);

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
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * Unique numeric and increasing Identifier of the trade, set by the trading engine
     *
     * @return the TradeIdNumber field
     */
    public TradeIdNumberField tradeIdNumber() {
        return tradeIdNumber;
    }

    /**
     * Identifies a unique quote that the Trade executed against
     *
     * @return the QuoteLinkId field
     */
    public QuoteLinkIdField quoteLinkId() {
        return quoteLinkId;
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
     * Price of the trade (To be calculated with the PriceScaleCode)
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Number of shares transacted in this trade
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Cumulative number of shares traded on UTP/NSC since the start of the current trading session
     *
     * @return the CumulativeQuantity field
     */
    public CumulativeQuantityField cumulativeQuantity() {
        return cumulativeQuantity;
    }

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the HighestPrice field
     */
    public HighestPriceField highestPrice() {
        return highestPrice;
    }

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the LowestPrice field
     */
    public LowestPriceField lowestPrice() {
        return lowestPrice;
    }

    /**
     * Percentage variation of today’s price/last reference price(To be calculated with the VariationScaleCode)
     *
     * @return the VariationLastPrice field
     */
    public VariationLastPriceField variationLastPrice() {
        return variationLastPrice;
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
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * QATAR EXCHANGE ONLY: This field indicates if the trade is a small trade or not
     *
     * @return the SmallTradeIndicator field
     */
    public SmallTradeIndicatorField smallTradeIndicator() {
        return smallTradeIndicator;
    }

    /**
     * Sequencing related conditions, Last of a series of trades at the same price
     *
     * @return the TradCond2 field
     */
    public TradCond2Field tradCond2() {
        return tradCond2;
    }

    /**
     * Trade related conditions, Cross trade indicator
     *
     * @return the TradCond3 field
     */
    public TradCond3Field tradCond3() {
        return tradCond3;
    }

    /**
     * QATAR EXCHANGE ONLY: This field indicates the origin of the trade
     *
     * @return the TradeOrigin field
     */
    public TradeOriginField tradeOrigin() {
        return tradeOrigin;
    }

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price, valid values: ‘+’ - positive ‘-‘ - negative ‘0’ - no variation or data field not significant Null - not significant
     *
     * @return the TickDirection field
     */
    public TickDirectionField tickDirection() {
        return tickDirection;
    }

    /**
     * If the trade took place during the opening auction or during the core session
     *
     * @return the OpeningTradeIndicator field
     */
    public OpeningTradeIndicatorField openingTradeIndicator() {
        return openingTradeIndicator;
    }

    /**
     * To be combined with Variation
     *
     * @return the VariationScaleCode field
     */
    public VariationScaleCodeField variationScaleCode() {
        return variationScaleCode;
    }

    /**
     * To be combined with IMPrice
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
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
        if (!tradeIdNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdNumberField.BYTE_LENGTH;
        if (!quoteLinkId.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteLinkIdField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!cumulativeQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += CumulativeQuantityField.BYTE_LENGTH;
        if (!highestPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighestPriceField.BYTE_LENGTH;
        if (!lowestPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowestPriceField.BYTE_LENGTH;
        if (!variationLastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += VariationLastPriceField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!smallTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SmallTradeIndicatorField.BYTE_LENGTH;
        if (!tradCond2.parse(data, cursor)) {
            return false;
        }
        cursor += TradCond2Field.BYTE_LENGTH;
        if (!tradCond3.parse(data, cursor)) {
            return false;
        }
        cursor += TradCond3Field.BYTE_LENGTH;
        if (!tradeOrigin.parse(data, cursor)) {
            return false;
        }
        cursor += TradeOriginField.BYTE_LENGTH;
        if (!tickDirection.parse(data, cursor)) {
            return false;
        }
        cursor += TickDirectionField.BYTE_LENGTH;
        if (!openingTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningTradeIndicatorField.BYTE_LENGTH;
        if (!variationScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += VariationScaleCodeField.BYTE_LENGTH;
        return priceScaleCode.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = tradeIdNumber.encode(data, cursor);
        cursor = quoteLinkId.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = cumulativeQuantity.encode(data, cursor);
        cursor = highestPrice.encode(data, cursor);
        cursor = lowestPrice.encode(data, cursor);
        cursor = variationLastPrice.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        if (buffer != null && buffer.length >= 52) {
            System.arraycopy(buffer, 50, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = smallTradeIndicator.encode(data, cursor);
        cursor = tradCond2.encode(data, cursor);
        cursor = tradCond3.encode(data, cursor);
        cursor = tradeOrigin.encode(data, cursor);
        cursor = tickDirection.encode(data, cursor);
        cursor = openingTradeIndicator.encode(data, cursor);
        cursor = variationScaleCode.encode(data, cursor);
        cursor = priceScaleCode.encode(data, cursor);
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
            case "TradeIdNumber" -> Optional.of(tradeIdNumber);
            case "QuoteLinkId" -> Optional.of(quoteLinkId);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "Price" -> Optional.of(price);
            case "Volume" -> Optional.of(volume);
            case "CumulativeQuantity" -> Optional.of(cumulativeQuantity);
            case "HighestPrice" -> Optional.of(highestPrice);
            case "LowestPrice" -> Optional.of(lowestPrice);
            case "VariationLastPrice" -> Optional.of(variationLastPrice);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "SmallTradeIndicator" -> Optional.of(smallTradeIndicator);
            case "TradCond2" -> Optional.of(tradCond2);
            case "TradCond3" -> Optional.of(tradCond3);
            case "TradeOrigin" -> Optional.of(tradeOrigin);
            case "TickDirection" -> Optional.of(tickDirection);
            case "OpeningTradeIndicator" -> Optional.of(openingTradeIndicator);
            case "VariationScaleCode" -> Optional.of(variationScaleCode);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeFullInformationMessage message)) {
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
        if (!(other instanceof TradeFullInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
