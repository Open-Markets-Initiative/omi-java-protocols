package omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.DayHighPriceDifferenceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.DayLowPriceDifferenceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastActiveTimeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastTradedPriceDifferenceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastUpdateTimeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.MbpBuyField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.MbpSellField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.OpenPriceDifferenceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.Token1Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.Token2Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.TotalTradedValueField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.TradedVolumeLongField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups.EnhncdMbpBuysEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups.EnhncdMbpBuysList;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups.EnhncdMbpSellsEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups.EnhncdMbpSellsList;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.structs.TotalOrderVolume;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.Message;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.PrintOptions;

/**
 * Represents the EnhancedSpreadMarketByPriceDeltaMessage message from the Broadcast protocol.
 *
 * <p>Broadcasts the spread book with wider volume fields</p>
 */
public final class EnhancedSpreadMarketByPriceDeltaMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 208;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Enhanced Spread Market By Price Delta Message";

    /**
     * The number of entries that EnhncdMbpBuys carries on the wire.
     */
    public static final int ENHNCD_MBP_BUYS_COUNT = 5;

    /**
     * The number of entries that EnhncdMbpSells carries on the wire.
     */
    public static final int ENHNCD_MBP_SELLS_COUNT = 5;

    /**
     * Token number of the first leg
     */
    private final Token1Field token1 = new Token1Field();

    /**
     * Token number of the second leg
     */
    private final Token2Field token2 = new Token2Field();

    /**
     * Number of buy levels carried
     */
    private final MbpBuyField mbpBuy = new MbpBuyField();

    /**
     * Number of sell levels carried
     */
    private final MbpSellField mbpSell = new MbpSellField();

    /**
     * Time the spread was last active
     */
    private final LastActiveTimeField lastActiveTime = new LastActiveTimeField();

    /**
     * Quantity traded
     */
    private final TradedVolumeLongField tradedVolumeLong = new TradedVolumeLongField();

    /**
     * Total value traded
     */
    private final TotalTradedValueField totalTradedValue = new TotalTradedValueField();

    /**
     * Opening price difference
     */
    private final OpenPriceDifferenceField openPriceDifference = new OpenPriceDifferenceField();

    /**
     * Highest price difference of the day
     */
    private final DayHighPriceDifferenceField dayHighPriceDifference = new DayHighPriceDifferenceField();

    /**
     * Lowest price difference of the day
     */
    private final DayLowPriceDifferenceField dayLowPriceDifference = new DayLowPriceDifferenceField();

    /**
     * Last traded price difference
     */
    private final LastTradedPriceDifferenceField lastTradedPriceDifference = new LastTradedPriceDifferenceField();

    /**
     * Time the record was last updated
     */
    private final LastUpdateTimeField lastUpdateTime = new LastUpdateTimeField();

    /**
     * Enhncd_MbpBuys
     */
    private final EnhncdMbpBuysList enhncdMbpBuys = new EnhncdMbpBuysList(ENHNCD_MBP_BUYS_COUNT);

    /**
     * Enhncd_MbpSells
     */
    private final EnhncdMbpSellsList enhncdMbpSells = new EnhncdMbpSellsList(ENHNCD_MBP_SELLS_COUNT);

    /**
     * TotalOrderVolume
     */
    private final TotalOrderVolume totalOrderVolume = new TotalOrderVolume();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(token1), List.<Field>of(token2), List.<Field>of(mbpBuy), List.<Field>of(mbpSell), List.<Field>of(lastActiveTime), List.<Field>of(tradedVolumeLong), List.<Field>of(totalTradedValue), totalOrderVolume.fields(), List.<Field>of(openPriceDifference), List.<Field>of(dayHighPriceDifference), List.<Field>of(dayLowPriceDifference), List.<Field>of(lastTradedPriceDifference), List.<Field>of(lastUpdateTime)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the first leg
     *
     * @return the Token1 field
     */
    public Token1Field token1() {
        return token1;
    }

    /**
     * Token number of the second leg
     *
     * @return the Token2 field
     */
    public Token2Field token2() {
        return token2;
    }

    /**
     * Number of buy levels carried
     *
     * @return the MbpBuy field
     */
    public MbpBuyField mbpBuy() {
        return mbpBuy;
    }

    /**
     * Number of sell levels carried
     *
     * @return the MbpSell field
     */
    public MbpSellField mbpSell() {
        return mbpSell;
    }

    /**
     * Time the spread was last active
     *
     * @return the LastActiveTime field
     */
    public LastActiveTimeField lastActiveTime() {
        return lastActiveTime;
    }

    /**
     * Quantity traded
     *
     * @return the TradedVolumeLong field
     */
    public TradedVolumeLongField tradedVolumeLong() {
        return tradedVolumeLong;
    }

    /**
     * Total value traded
     *
     * @return the TotalTradedValue field
     */
    public TotalTradedValueField totalTradedValue() {
        return totalTradedValue;
    }

    /**
     * Opening price difference
     *
     * @return the OpenPriceDifference field
     */
    public OpenPriceDifferenceField openPriceDifference() {
        return openPriceDifference;
    }

    /**
     * Highest price difference of the day
     *
     * @return the DayHighPriceDifference field
     */
    public DayHighPriceDifferenceField dayHighPriceDifference() {
        return dayHighPriceDifference;
    }

    /**
     * Lowest price difference of the day
     *
     * @return the DayLowPriceDifference field
     */
    public DayLowPriceDifferenceField dayLowPriceDifference() {
        return dayLowPriceDifference;
    }

    /**
     * Last traded price difference
     *
     * @return the LastTradedPriceDifference field
     */
    public LastTradedPriceDifferenceField lastTradedPriceDifference() {
        return lastTradedPriceDifference;
    }

    /**
     * Time the record was last updated
     *
     * @return the LastUpdateTime field
     */
    public LastUpdateTimeField lastUpdateTime() {
        return lastUpdateTime;
    }

    /**
     * Enhncd_MbpBuys
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the EnhncdMbpBuys entries
     */
    public EnhncdMbpBuysList enhncdMbpBuys() {
        return enhncdMbpBuys;
    }

    /**
     * Enhncd_MbpSells
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the EnhncdMbpSells entries
     */
    public EnhncdMbpSellsList enhncdMbpSells() {
        return enhncdMbpSells;
    }

    /**
     * TotalOrderVolume
     *
     * @return the TotalOrderVolume record
     */
    public TotalOrderVolume totalOrderVolume() {
        return totalOrderVolume;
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
        if (!token1.parse(data, cursor)) {
            return false;
        }
        cursor += Token1Field.BYTE_LENGTH;
        if (!token2.parse(data, cursor)) {
            return false;
        }
        cursor += Token2Field.BYTE_LENGTH;
        if (!mbpBuy.parse(data, cursor)) {
            return false;
        }
        cursor += MbpBuyField.BYTE_LENGTH;
        if (!mbpSell.parse(data, cursor)) {
            return false;
        }
        cursor += MbpSellField.BYTE_LENGTH;
        if (!lastActiveTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastActiveTimeField.BYTE_LENGTH;
        if (!tradedVolumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += TradedVolumeLongField.BYTE_LENGTH;
        if (!totalTradedValue.parse(data, cursor)) {
            return false;
        }
        cursor += TotalTradedValueField.BYTE_LENGTH;
        if (!enhncdMbpBuys.parse(data, cursor, end - 106, ENHNCD_MBP_BUYS_COUNT)) {
            return false;
        }
        cursor += enhncdMbpBuys.byteLength();
        if (!enhncdMbpSells.parse(data, cursor, end - 36, ENHNCD_MBP_SELLS_COUNT)) {
            return false;
        }
        cursor += enhncdMbpSells.byteLength();
        if (!totalOrderVolume.parseFrom(data, cursor, end - 20)) {
            return false;
        }
        cursor += totalOrderVolume.byteLength();
        if (!openPriceDifference.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPriceDifferenceField.BYTE_LENGTH;
        if (!dayHighPriceDifference.parse(data, cursor)) {
            return false;
        }
        cursor += DayHighPriceDifferenceField.BYTE_LENGTH;
        if (!dayLowPriceDifference.parse(data, cursor)) {
            return false;
        }
        cursor += DayLowPriceDifferenceField.BYTE_LENGTH;
        if (!lastTradedPriceDifference.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradedPriceDifferenceField.BYTE_LENGTH;
        return lastUpdateTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token1.encode(data, cursor);
        cursor = token2.encode(data, cursor);
        cursor = mbpBuy.encode(data, cursor);
        cursor = mbpSell.encode(data, cursor);
        cursor = lastActiveTime.encode(data, cursor);
        cursor = tradedVolumeLong.encode(data, cursor);
        cursor = totalTradedValue.encode(data, cursor);
        cursor = enhncdMbpBuys.encode(data, cursor);
        cursor = enhncdMbpSells.encode(data, cursor);
        cursor = totalOrderVolume.encode(data, cursor);
        cursor = openPriceDifference.encode(data, cursor);
        cursor = dayHighPriceDifference.encode(data, cursor);
        cursor = dayLowPriceDifference.encode(data, cursor);
        cursor = lastTradedPriceDifference.encode(data, cursor);
        cursor = lastUpdateTime.encode(data, cursor);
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
        enhncdMbpBuys.clear();
        enhncdMbpSells.clear();
        totalOrderVolume.clear();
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
        if (!enhncdMbpBuys.isRecognized()) {
            return false;
        }
        return enhncdMbpSells.isRecognized();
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
        if (!enhncdMbpBuys.isValid()) {
            return false;
        }
        if (!enhncdMbpSells.isValid()) {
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
        if (!token1.isDecoded()) {
            return Optional.of(token1);
        }
        if (!token2.isDecoded()) {
            return Optional.of(token2);
        }
        if (!mbpBuy.isDecoded()) {
            return Optional.of(mbpBuy);
        }
        if (!mbpSell.isDecoded()) {
            return Optional.of(mbpSell);
        }
        if (!lastActiveTime.isDecoded()) {
            return Optional.of(lastActiveTime);
        }
        if (!tradedVolumeLong.isDecoded()) {
            return Optional.of(tradedVolumeLong);
        }
        if (!totalTradedValue.isDecoded()) {
            return Optional.of(totalTradedValue);
        }
        if (!enhncdMbpBuys.isDecoded()) {
            return enhncdMbpBuys.failedEntry().flatMap(EnhncdMbpBuysEntry::failedAt);
        }
        if (!enhncdMbpSells.isDecoded()) {
            return enhncdMbpSells.failedEntry().flatMap(EnhncdMbpSellsEntry::failedAt);
        }
        if (!totalOrderVolume.isDecoded()) {
            return totalOrderVolume.failedAt();
        }
        if (!openPriceDifference.isDecoded()) {
            return Optional.of(openPriceDifference);
        }
        if (!dayHighPriceDifference.isDecoded()) {
            return Optional.of(dayHighPriceDifference);
        }
        if (!dayLowPriceDifference.isDecoded()) {
            return Optional.of(dayLowPriceDifference);
        }
        if (!lastTradedPriceDifference.isDecoded()) {
            return Optional.of(lastTradedPriceDifference);
        }
        if (!lastUpdateTime.isDecoded()) {
            return Optional.of(lastUpdateTime);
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
            case "Token1" -> Optional.of(token1);
            case "Token2" -> Optional.of(token2);
            case "MbpBuy" -> Optional.of(mbpBuy);
            case "MbpSell" -> Optional.of(mbpSell);
            case "LastActiveTime" -> Optional.of(lastActiveTime);
            case "TradedVolumeLong" -> Optional.of(tradedVolumeLong);
            case "TotalTradedValue" -> Optional.of(totalTradedValue);
            case "OpenPriceDifference" -> Optional.of(openPriceDifference);
            case "DayHighPriceDifference" -> Optional.of(dayHighPriceDifference);
            case "DayLowPriceDifference" -> Optional.of(dayLowPriceDifference);
            case "LastTradedPriceDifference" -> Optional.of(lastTradedPriceDifference);
            case "LastUpdateTime" -> Optional.of(lastUpdateTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EnhancedSpreadMarketByPriceDeltaMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(enhncdMbpBuys.diffFields(message.enhncdMbpBuys));
        changed.addAll(enhncdMbpSells.diffFields(message.enhncdMbpSells));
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
            enhncdMbpBuys.toFormattedString(builder, options);
            builder.append(", ");
            enhncdMbpSells.toFormattedString(builder, options);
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
        enhncdMbpBuys.toFormattedString(builder, nested);
        enhncdMbpSells.toFormattedString(builder, nested);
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
        if (!(other instanceof EnhancedSpreadMarketByPriceDeltaMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && enhncdMbpBuys.equals(message.enhncdMbpBuys) && enhncdMbpSells.equals(message.enhncdMbpSells);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, enhncdMbpBuys, enhncdMbpSells);
    }
}
