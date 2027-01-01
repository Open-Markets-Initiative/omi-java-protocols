package omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.BbTotalBuyFlagField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.BbTotalSellFlagField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.ClosingPriceField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.HighPriceField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.LowPriceField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.MboMbpIndicatorField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.OpenPriceField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.TotalBuyQuantityField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.TotalSellQuantityField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.groups.MbpInformationEntry;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.groups.MbpInformationList;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.structs.InteractiveMboData;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.types.Field;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.types.Message;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.types.PrintOptions;

/**
 * Represents the MarketByOrderAndMarketByPriceMessage message from the Broadcast protocol.
 *
 * <p>Carries the best buy orders and the best sell orders of a security</p>
 */
public final class MarketByOrderAndMarketByPriceMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 442;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market By Order And Market By Price Message";

    /**
     * The number of entries that MbpInformation carries on the wire.
     */
    public static final int MBP_INFORMATION_COUNT = 10;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 21, 1, 438, 4 };

    /**
     * Whether there is a buyback or market maker order on the buy side.
     */
    private final BbTotalBuyFlagField bbTotalBuyFlag = new BbTotalBuyFlagField();

    /**
     * Currently set to zero.
     */
    private final BbTotalSellFlagField bbTotalSellFlag = new BbTotalSellFlagField();

    /**
     * Total quantity of buy orders in the security.
     */
    private final TotalBuyQuantityField totalBuyQuantity = new TotalBuyQuantityField();

    /**
     * Total quantity of sell orders in the security.
     */
    private final TotalSellQuantityField totalSellQuantity = new TotalSellQuantityField();

    /**
     * Flags indicating buy, sell and whether the latest trade is less or greater than the previous one
     */
    private final MboMbpIndicatorField mboMbpIndicator = new MboMbpIndicatorField();

    /**
     * Closing price of the security.
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Open price of the security.
     */
    private final OpenPriceField openPrice = new OpenPriceField();

    /**
     * Highest trade price.
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest trade price.
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * MBP INFORMATION
     */
    private final MbpInformationList mbpInformation = new MbpInformationList(MBP_INFORMATION_COUNT);

    /**
     * INTERACTIVE MBO DATA
     */
    private final InteractiveMboData interactiveMboData = new InteractiveMboData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(bbTotalBuyFlag, bbTotalSellFlag, totalBuyQuantity, totalSellQuantity, mboMbpIndicator, closingPrice, openPrice, highPrice, lowPrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Whether there is a buyback or market maker order on the buy side.
     *
     * @return the BbTotalBuyFlag field
     */
    public BbTotalBuyFlagField bbTotalBuyFlag() {
        return bbTotalBuyFlag;
    }

    /**
     * Currently set to zero.
     *
     * @return the BbTotalSellFlag field
     */
    public BbTotalSellFlagField bbTotalSellFlag() {
        return bbTotalSellFlag;
    }

    /**
     * Total quantity of buy orders in the security.
     *
     * @return the TotalBuyQuantity field
     */
    public TotalBuyQuantityField totalBuyQuantity() {
        return totalBuyQuantity;
    }

    /**
     * Total quantity of sell orders in the security.
     *
     * @return the TotalSellQuantity field
     */
    public TotalSellQuantityField totalSellQuantity() {
        return totalSellQuantity;
    }

    /**
     * Flags indicating buy, sell and whether the latest trade is less or greater than the previous one
     *
     * @return the MboMbpIndicator field
     */
    public MboMbpIndicatorField mboMbpIndicator() {
        return mboMbpIndicator;
    }

    /**
     * Closing price of the security.
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Open price of the security.
     *
     * @return the OpenPrice field
     */
    public OpenPriceField openPrice() {
        return openPrice;
    }

    /**
     * Highest trade price.
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest trade price.
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * MBP INFORMATION
     *
     * <p>This list always holds 10 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MbpInformation entries
     */
    public MbpInformationList mbpInformation() {
        return mbpInformation;
    }

    /**
     * INTERACTIVE MBO DATA
     *
     * @return the InteractiveMboData record
     */
    public InteractiveMboData interactiveMboData() {
        return interactiveMboData;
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
        if (!interactiveMboData.parseFrom(data, cursor, end - 202)) {
            return false;
        }
        cursor += interactiveMboData.byteLength();
        if (!mbpInformation.parse(data, cursor, end - 42, MBP_INFORMATION_COUNT)) {
            return false;
        }
        cursor += mbpInformation.byteLength();
        if (!bbTotalBuyFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BbTotalBuyFlagField.BYTE_LENGTH;
        if (!bbTotalSellFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BbTotalSellFlagField.BYTE_LENGTH;
        if (!totalBuyQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBuyQuantityField.BYTE_LENGTH;
        if (!totalSellQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSellQuantityField.BYTE_LENGTH;
        if (!mboMbpIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MboMbpIndicatorField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!openPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPriceField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = interactiveMboData.encode(data, cursor);
        cursor = mbpInformation.encode(data, cursor);
        cursor = bbTotalBuyFlag.encode(data, cursor);
        cursor = bbTotalSellFlag.encode(data, cursor);
        cursor = totalBuyQuantity.encode(data, cursor);
        cursor = totalSellQuantity.encode(data, cursor);
        cursor = mboMbpIndicator.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = openPrice.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        if (buffer != null && buffer.length >= 442) {
            System.arraycopy(buffer, 438, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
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
        interactiveMboData.clear();
        mbpInformation.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        if (!interactiveMboData.isRecognized()) {
            return false;
        }
        return mbpInformation.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!interactiveMboData.isValid()) {
            return false;
        }
        if (!mbpInformation.isValid()) {
            return false;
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
        if (!interactiveMboData.isDecoded()) {
            return interactiveMboData.failedAt();
        }
        if (!mbpInformation.isDecoded()) {
            return mbpInformation.failedEntry().flatMap(MbpInformationEntry::failedAt);
        }
        if (!bbTotalBuyFlag.isDecoded()) {
            return Optional.of(bbTotalBuyFlag);
        }
        if (!bbTotalSellFlag.isDecoded()) {
            return Optional.of(bbTotalSellFlag);
        }
        if (!totalBuyQuantity.isDecoded()) {
            return Optional.of(totalBuyQuantity);
        }
        if (!totalSellQuantity.isDecoded()) {
            return Optional.of(totalSellQuantity);
        }
        if (!mboMbpIndicator.isDecoded()) {
            return Optional.of(mboMbpIndicator);
        }
        if (!closingPrice.isDecoded()) {
            return Optional.of(closingPrice);
        }
        if (!openPrice.isDecoded()) {
            return Optional.of(openPrice);
        }
        if (!highPrice.isDecoded()) {
            return Optional.of(highPrice);
        }
        if (!lowPrice.isDecoded()) {
            return Optional.of(lowPrice);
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
            case "BbTotalBuyFlag" -> Optional.of(bbTotalBuyFlag);
            case "BbTotalSellFlag" -> Optional.of(bbTotalSellFlag);
            case "TotalBuyQuantity" -> Optional.of(totalBuyQuantity);
            case "TotalSellQuantity" -> Optional.of(totalSellQuantity);
            case "MboMbpIndicator" -> Optional.of(mboMbpIndicator);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "OpenPrice" -> Optional.of(openPrice);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketByOrderAndMarketByPriceMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(interactiveMboData.diffFields(message.interactiveMboData));
        changed.addAll(mbpInformation.diffFields(message.mbpInformation));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            interactiveMboData.toFormattedString(builder, options);
            builder.append(", ");
            mbpInformation.toFormattedString(builder, options);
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
        interactiveMboData.toFormattedString(builder, nested);
        mbpInformation.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketByOrderAndMarketByPriceMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && interactiveMboData.equals(message.interactiveMboData) && mbpInformation.equals(message.mbpInformation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, interactiveMboData, mbpInformation);
    }
}
