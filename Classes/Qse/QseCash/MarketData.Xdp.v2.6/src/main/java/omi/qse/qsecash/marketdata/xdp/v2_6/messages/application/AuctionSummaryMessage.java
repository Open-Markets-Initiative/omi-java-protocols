package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.CumulativeQuantityField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.FirstPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.HighestPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.InstrumentValuationPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LastPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LowestPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PriceScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceSeqNumField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SymbolIndexField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TickDirectionField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.TypeOfLastPriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VariationField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VariationScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the AuctionSummaryMessage message from the MarketData protocol.
 *
 * <p>An Auction Summary message summarises the trades resulting from an auction.</p>
 */
public final class AuctionSummaryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Auction Summary Message";

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * First traded price for the current trading day (To be calculated with the PriceScaleCode)
     */
    private final FirstPriceField firstPrice = new FirstPriceField();

    /**
     * Most recent traded price for the current trading day (To be calculated with the PriceScaleCode)
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     */
    private final HighestPriceField highestPrice = new HighestPriceField();

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     */
    private final LowestPriceField lowestPrice = new LowestPriceField();

    /**
     * Cumulative number of shares traded on UTP/NSC since the start of the current trading session
     */
    private final CumulativeQuantityField cumulativeQuantity = new CumulativeQuantityField();

    /**
     * Percentage variation of the last IMP against the previous day’s reference price for the stock concerned, ie the last known price can be the last adjusted closing price or the last price indication (if an indication was entered after the last traded price).(To be calculated with the VariationScaleCode)
     */
    private final VariationField variation = new VariationField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Indicates the message trade type
     */
    private final TypeOfLastPriceField typeOfLastPrice = new TypeOfLastPriceField();

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price, valid values: ‘+’ - positive ‘-‘ - negative ‘0’ - no variation or data field not significant Null - not significant
     */
    private final TickDirectionField tickDirection = new TickDirectionField();

    /**
     * Indicates whether the data item “last price” is a valuation price
     */
    private final InstrumentValuationPriceField instrumentValuationPrice = new InstrumentValuationPriceField();

    /**
     * To be combined with IMPrice
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * To be combined with Variation
     */
    private final VariationScaleCodeField variationScaleCode = new VariationScaleCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, firstPrice, lastPrice, highestPrice, lowestPrice, cumulativeQuantity, variation, systemId, sourceTimeMicroSecs, typeOfLastPrice, tickDirection, instrumentValuationPrice, priceScaleCode, variationScaleCode);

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
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * First traded price for the current trading day (To be calculated with the PriceScaleCode)
     *
     * @return the FirstPrice field
     */
    public FirstPriceField firstPrice() {
        return firstPrice;
    }

    /**
     * Most recent traded price for the current trading day (To be calculated with the PriceScaleCode)
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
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
     * Cumulative number of shares traded on UTP/NSC since the start of the current trading session
     *
     * @return the CumulativeQuantity field
     */
    public CumulativeQuantityField cumulativeQuantity() {
        return cumulativeQuantity;
    }

    /**
     * Percentage variation of the last IMP against the previous day’s reference price for the stock concerned, ie the last known price can be the last adjusted closing price or the last price indication (if an indication was entered after the last traded price).(To be calculated with the VariationScaleCode)
     *
     * @return the Variation field
     */
    public VariationField variation() {
        return variation;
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
     * Indicates the message trade type
     *
     * @return the TypeOfLastPrice field
     */
    public TypeOfLastPriceField typeOfLastPrice() {
        return typeOfLastPrice;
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
     * Indicates whether the data item “last price” is a valuation price
     *
     * @return the InstrumentValuationPrice field
     */
    public InstrumentValuationPriceField instrumentValuationPrice() {
        return instrumentValuationPrice;
    }

    /**
     * To be combined with IMPrice
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
    }

    /**
     * To be combined with Variation
     *
     * @return the VariationScaleCode field
     */
    public VariationScaleCodeField variationScaleCode() {
        return variationScaleCode;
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
        if (!firstPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FirstPriceField.BYTE_LENGTH;
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!highestPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighestPriceField.BYTE_LENGTH;
        if (!lowestPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowestPriceField.BYTE_LENGTH;
        if (!cumulativeQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += CumulativeQuantityField.BYTE_LENGTH;
        if (!variation.parse(data, cursor)) {
            return false;
        }
        cursor += VariationField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!typeOfLastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfLastPriceField.BYTE_LENGTH;
        if (!tickDirection.parse(data, cursor)) {
            return false;
        }
        cursor += TickDirectionField.BYTE_LENGTH;
        if (!instrumentValuationPrice.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentValuationPriceField.BYTE_LENGTH;
        if (!priceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleCodeField.BYTE_LENGTH;
        return variationScaleCode.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = firstPrice.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = highestPrice.encode(data, cursor);
        cursor = lowestPrice.encode(data, cursor);
        cursor = cumulativeQuantity.encode(data, cursor);
        cursor = variation.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = typeOfLastPrice.encode(data, cursor);
        cursor = tickDirection.encode(data, cursor);
        cursor = instrumentValuationPrice.encode(data, cursor);
        cursor = priceScaleCode.encode(data, cursor);
        cursor = variationScaleCode.encode(data, cursor);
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
            case "FirstPrice" -> Optional.of(firstPrice);
            case "LastPrice" -> Optional.of(lastPrice);
            case "HighestPrice" -> Optional.of(highestPrice);
            case "LowestPrice" -> Optional.of(lowestPrice);
            case "CumulativeQuantity" -> Optional.of(cumulativeQuantity);
            case "Variation" -> Optional.of(variation);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "TypeOfLastPrice" -> Optional.of(typeOfLastPrice);
            case "TickDirection" -> Optional.of(tickDirection);
            case "InstrumentValuationPrice" -> Optional.of(instrumentValuationPrice);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            case "VariationScaleCode" -> Optional.of(variationScaleCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AuctionSummaryMessage message)) {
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
        if (!(other instanceof AuctionSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
