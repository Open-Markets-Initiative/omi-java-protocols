package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.DayHighPriceDifferenceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.DayLowPriceDifferenceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.LastActiveTimeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.LastTradedPriceDifferenceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.LastUpdateTimeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.MbpBuyField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.MbpSellField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.OpenPriceDifferenceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.Token1Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.Token2Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TotalTradedValueField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TradedVolumeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbpBuysEntry;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbpBuysList;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbpSellsEntry;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbpSellsList;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.structs.TotalOrderVolume;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.PrintOptions;

/**
 * Represents the SpreadMarketByPriceDeltaMessage message from the Broadcast protocol.
 *
 * <p>Broadcasts the best buy and sell prices of a spread combination</p>
 */
public final class SpreadMarketByPriceDeltaMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 164;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Spread Market By Price Delta Message";

    /**
     * The number of entries that MbpBuys carries on the wire.
     */
    public static final int MBP_BUYS_COUNT = 5;

    /**
     * The number of entries that MbpSells carries on the wire.
     */
    public static final int MBP_SELLS_COUNT = 5;

    /**
     * Token number of the security with the earlier expiry
     */
    private final Token1Field token1 = new Token1Field();

    /**
     * Token number of the security with the later expiry
     */
    private final Token2Field token2 = new Token2Field();

    /**
     * Total number of buys for the combination
     */
    private final MbpBuyField mbpBuy = new MbpBuyField();

    /**
     * Total number of sells for the combination
     */
    private final MbpSellField mbpSell = new MbpSellField();

    /**
     * Time the last activity was done
     */
    private final LastActiveTimeField lastActiveTime = new LastActiveTimeField();

    /**
     * Total number of trades today
     */
    private final TradedVolumeField tradedVolume = new TradedVolumeField();

    /**
     * Total value traded, divided by 10000 for the value in US dollars
     */
    private final TotalTradedValueField totalTradedValue = new TotalTradedValueField();

    /**
     * Price difference of the first spread trade of the day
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
     * Price difference of the latest spread trade
     */
    private final LastTradedPriceDifferenceField lastTradedPriceDifference = new LastTradedPriceDifferenceField();

    /**
     * Time the last activity was done
     */
    private final LastUpdateTimeField lastUpdateTime = new LastUpdateTimeField();

    /**
     * MbpBuys
     */
    private final MbpBuysList mbpBuys = new MbpBuysList(MBP_BUYS_COUNT);

    /**
     * MbpSells
     */
    private final MbpSellsList mbpSells = new MbpSellsList(MBP_SELLS_COUNT);

    /**
     * TotalOrderVolume
     */
    private final TotalOrderVolume totalOrderVolume = new TotalOrderVolume();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(token1), List.<Field>of(token2), List.<Field>of(mbpBuy), List.<Field>of(mbpSell), List.<Field>of(lastActiveTime), List.<Field>of(tradedVolume), List.<Field>of(totalTradedValue), totalOrderVolume.fields(), List.<Field>of(openPriceDifference), List.<Field>of(dayHighPriceDifference), List.<Field>of(dayLowPriceDifference), List.<Field>of(lastTradedPriceDifference), List.<Field>of(lastUpdateTime)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the security with the earlier expiry
     *
     * @return the Token1 field
     */
    public Token1Field token1() {
        return token1;
    }

    /**
     * Token number of the security with the later expiry
     *
     * @return the Token2 field
     */
    public Token2Field token2() {
        return token2;
    }

    /**
     * Total number of buys for the combination
     *
     * @return the MbpBuy field
     */
    public MbpBuyField mbpBuy() {
        return mbpBuy;
    }

    /**
     * Total number of sells for the combination
     *
     * @return the MbpSell field
     */
    public MbpSellField mbpSell() {
        return mbpSell;
    }

    /**
     * Time the last activity was done
     *
     * @return the LastActiveTime field
     */
    public LastActiveTimeField lastActiveTime() {
        return lastActiveTime;
    }

    /**
     * Total number of trades today
     *
     * @return the TradedVolume field
     */
    public TradedVolumeField tradedVolume() {
        return tradedVolume;
    }

    /**
     * Total value traded, divided by 10000 for the value in US dollars
     *
     * @return the TotalTradedValue field
     */
    public TotalTradedValueField totalTradedValue() {
        return totalTradedValue;
    }

    /**
     * Price difference of the first spread trade of the day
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
     * Price difference of the latest spread trade
     *
     * @return the LastTradedPriceDifference field
     */
    public LastTradedPriceDifferenceField lastTradedPriceDifference() {
        return lastTradedPriceDifference;
    }

    /**
     * Time the last activity was done
     *
     * @return the LastUpdateTime field
     */
    public LastUpdateTimeField lastUpdateTime() {
        return lastUpdateTime;
    }

    /**
     * MbpBuys
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MbpBuys entries
     */
    public MbpBuysList mbpBuys() {
        return mbpBuys;
    }

    /**
     * MbpSells
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MbpSells entries
     */
    public MbpSellsList mbpSells() {
        return mbpSells;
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
        if (!tradedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TradedVolumeField.BYTE_LENGTH;
        if (!totalTradedValue.parse(data, cursor)) {
            return false;
        }
        cursor += TotalTradedValueField.BYTE_LENGTH;
        if (!mbpBuys.parse(data, cursor, end - 86, MBP_BUYS_COUNT)) {
            return false;
        }
        cursor += mbpBuys.byteLength();
        if (!mbpSells.parse(data, cursor, end - 36, MBP_SELLS_COUNT)) {
            return false;
        }
        cursor += mbpSells.byteLength();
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
        cursor = tradedVolume.encode(data, cursor);
        cursor = totalTradedValue.encode(data, cursor);
        cursor = mbpBuys.encode(data, cursor);
        cursor = mbpSells.encode(data, cursor);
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
        mbpBuys.clear();
        mbpSells.clear();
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
        if (!mbpBuys.isRecognized()) {
            return false;
        }
        return mbpSells.isRecognized();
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
        if (!mbpBuys.isValid()) {
            return false;
        }
        if (!mbpSells.isValid()) {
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
        if (!tradedVolume.isDecoded()) {
            return Optional.of(tradedVolume);
        }
        if (!totalTradedValue.isDecoded()) {
            return Optional.of(totalTradedValue);
        }
        if (!mbpBuys.isDecoded()) {
            return mbpBuys.failedEntry().flatMap(MbpBuysEntry::failedAt);
        }
        if (!mbpSells.isDecoded()) {
            return mbpSells.failedEntry().flatMap(MbpSellsEntry::failedAt);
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
            case "TradedVolume" -> Optional.of(tradedVolume);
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
        if (!(other instanceof SpreadMarketByPriceDeltaMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mbpBuys.diffFields(message.mbpBuys));
        changed.addAll(mbpSells.diffFields(message.mbpSells));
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
            mbpBuys.toFormattedString(builder, options);
            builder.append(", ");
            mbpSells.toFormattedString(builder, options);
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
        mbpBuys.toFormattedString(builder, nested);
        mbpSells.toFormattedString(builder, nested);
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
        if (!(other instanceof SpreadMarketByPriceDeltaMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && mbpBuys.equals(message.mbpBuys) && mbpSells.equals(message.mbpSells);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mbpBuys, mbpSells);
    }
}
