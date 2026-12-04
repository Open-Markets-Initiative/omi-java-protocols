package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.AskPriceLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.AskSizeLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.BidPriceLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.BidSizeLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.MarketLevelBitfieldField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.MarketLevelField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.NumberOfAskOrdersLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.NumberOfBidOrdersLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.GroupEntry;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * One entry of the MarketDepthLongLevel repeating group.
 *
 * <p>Market Depth Long Level</p>
 */
public final class MarketDepthLongLevelEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketDepthLongLevel";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 2, 6 };

    /**
     * Market Depth Levels
     */
    private final MarketLevelField marketLevel = new MarketLevelField();

    /**
     * Market Level Bitfield, Bit 0 first
     */
    private final MarketLevelBitfieldField marketLevelBitfield = new MarketLevelBitfieldField();

    /**
     * Bid price for option (or complex order instrument) – represents the Top of Book Price
     */
    private final BidPriceLongField bidPriceLong = new BidPriceLongField();

    /**
     * Total Bid Size eligible to trade at the Opening Price
     */
    private final BidSizeLongField bidSizeLong = new BidSizeLongField();

    /**
     * Number of Bid orders at this Bid Price
     */
    private final NumberOfBidOrdersLongField numberOfBidOrdersLong = new NumberOfBidOrdersLongField();

    /**
     * Ask price for option (or complex order instrument) – represents the Top of Book Price
     */
    private final AskPriceLongField askPriceLong = new AskPriceLongField();

    /**
     * Total Ask Size eligible to trade at the Opening Price
     */
    private final AskSizeLongField askSizeLong = new AskSizeLongField();

    /**
     * Number of Ask orders at this Ask Price
     */
    private final NumberOfAskOrdersLongField numberOfAskOrdersLong = new NumberOfAskOrdersLongField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketLevel, marketLevelBitfield, bidPriceLong, bidSizeLong, numberOfBidOrdersLong, askPriceLong, askSizeLong, numberOfAskOrdersLong);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market Depth Levels
     *
     * @return the MarketLevel field
     */
    public MarketLevelField marketLevel() {
        return marketLevel;
    }

    /**
     * Market Level Bitfield, Bit 0 first
     *
     * @return the MarketLevelBitfield field
     */
    public MarketLevelBitfieldField marketLevelBitfield() {
        return marketLevelBitfield;
    }

    /**
     * Bid price for option (or complex order instrument) – represents the Top of Book Price
     *
     * @return the BidPriceLong field
     */
    public BidPriceLongField bidPriceLong() {
        return bidPriceLong;
    }

    /**
     * Total Bid Size eligible to trade at the Opening Price
     *
     * @return the BidSizeLong field
     */
    public BidSizeLongField bidSizeLong() {
        return bidSizeLong;
    }

    /**
     * Number of Bid orders at this Bid Price
     *
     * @return the NumberOfBidOrdersLong field
     */
    public NumberOfBidOrdersLongField numberOfBidOrdersLong() {
        return numberOfBidOrdersLong;
    }

    /**
     * Ask price for option (or complex order instrument) – represents the Top of Book Price
     *
     * @return the AskPriceLong field
     */
    public AskPriceLongField askPriceLong() {
        return askPriceLong;
    }

    /**
     * Total Ask Size eligible to trade at the Opening Price
     *
     * @return the AskSizeLong field
     */
    public AskSizeLongField askSizeLong() {
        return askSizeLong;
    }

    /**
     * Number of Ask orders at this Ask Price
     *
     * @return the NumberOfAskOrdersLong field
     */
    public NumberOfAskOrdersLongField numberOfAskOrdersLong() {
        return numberOfAskOrdersLong;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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
        if (!marketLevel.parse(data, cursor)) {
            return false;
        }
        cursor += MarketLevelField.BYTE_LENGTH;
        if (!marketLevelBitfield.parse(data, cursor)) {
            return false;
        }
        cursor += MarketLevelBitfieldField.BYTE_LENGTH;
        cursor += 6; // padding
        if (!bidPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceLongField.BYTE_LENGTH;
        if (!bidSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeLongField.BYTE_LENGTH;
        if (!numberOfBidOrdersLong.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfBidOrdersLongField.BYTE_LENGTH;
        if (!askPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceLongField.BYTE_LENGTH;
        if (!askSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeLongField.BYTE_LENGTH;
        return numberOfAskOrdersLong.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marketLevel.encode(data, cursor);
        cursor = marketLevelBitfield.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 2, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
        cursor = bidPriceLong.encode(data, cursor);
        cursor = bidSizeLong.encode(data, cursor);
        cursor = numberOfBidOrdersLong.encode(data, cursor);
        cursor = askPriceLong.encode(data, cursor);
        cursor = askSizeLong.encode(data, cursor);
        cursor = numberOfAskOrdersLong.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "MarketLevel" -> Optional.of(marketLevel);
            case "MarketLevelBitfield" -> Optional.of(marketLevelBitfield);
            case "BidPriceLong" -> Optional.of(bidPriceLong);
            case "BidSizeLong" -> Optional.of(bidSizeLong);
            case "NumberOfBidOrdersLong" -> Optional.of(numberOfBidOrdersLong);
            case "AskPriceLong" -> Optional.of(askPriceLong);
            case "AskSizeLong" -> Optional.of(askSizeLong);
            case "NumberOfAskOrdersLong" -> Optional.of(numberOfAskOrdersLong);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MarketDepthLongLevelEntry message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof MarketDepthLongLevelEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
