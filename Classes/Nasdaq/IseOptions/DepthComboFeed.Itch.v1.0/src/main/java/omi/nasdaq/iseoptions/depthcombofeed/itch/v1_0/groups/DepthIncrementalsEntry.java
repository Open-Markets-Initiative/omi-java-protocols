package omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.CustSizeField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.DepthSideField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.LevelField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.NttSizeField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.PriceField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.ProCustSizeField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.SizeField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.UpdateActionField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.types.Field;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.types.GroupEntry;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.types.PrintOptions;

/**
 * One entry of the DepthIncrementals repeating group.
 *
 * <p>One update of one side of one price level. The Price, Size, Cust Size, ProCust Size and NTTSize fields are present for New and Change Update Actions only; if Update Action is Delete or Delete From they are absent, so the entry is 23 or 3 bytes long.</p>
 */
public final class DepthIncrementalsEntry implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 3;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "DepthIncrementals";

    /**
     * What the update does to the price level
     */
    private final UpdateActionField updateAction = new UpdateActionField();

    /**
     * The side of the book the update is on
     */
    private final DepthSideField depthSide = new DepthSideField();

    /**
     * The numeric order of the price level, where “1” is the (best) price level. With is feed, this field has a value from 1 to 5 inclusive.
     */
    private final LevelField level = new LevelField();

    /**
     * Price level’s price (fixed point format with 6 whole number places followed by 4 decimal digits). Present for New and Change Update Actions only.
     */
    private final PriceField price = new PriceField();

    /**
     * Last traded quantity.
     */
    private final SizeField size = new SizeField();

    /**
     * Aggregated Customer Professional quantity in the price level. Present for New and Change Update Actions only.
     */
    private final CustSizeField custSize = new CustSizeField();

    /**
     * Aggregated Customer quantity in the price level. Present for New and Change Update Actions only.
     */
    private final ProCustSizeField proCustSize = new ProCustSizeField();

    /**
     * Limit size that can’t be traded through. Present for New and Change Update Actions only.
     */
    private final NttSizeField nttSize = new NttSizeField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(updateAction, depthSide, level, price, size, custSize, proCustSize, nttSize);

    private byte[] buffer;

    private boolean decoded;

    /**
     * What the update does to the price level
     *
     * @return the UpdateAction field
     */
    public UpdateActionField updateAction() {
        return updateAction;
    }

    /**
     * The side of the book the update is on
     *
     * @return the DepthSide field
     */
    public DepthSideField depthSide() {
        return depthSide;
    }

    /**
     * The numeric order of the price level, where “1” is the (best) price level. With is feed, this field has a value from 1 to 5 inclusive.
     *
     * @return the Level field
     */
    public LevelField level() {
        return level;
    }

    /**
     * Price level’s price (fixed point format with 6 whole number places followed by 4 decimal digits). Present for New and Change Update Actions only.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Last traded quantity.
     *
     * @return the Size field
     */
    public SizeField size() {
        return size;
    }

    /**
     * Aggregated Customer Professional quantity in the price level. Present for New and Change Update Actions only.
     *
     * @return the CustSize field
     */
    public CustSizeField custSize() {
        return custSize;
    }

    /**
     * Aggregated Customer quantity in the price level. Present for New and Change Update Actions only.
     *
     * @return the ProCustSize field
     */
    public ProCustSizeField proCustSize() {
        return proCustSize;
    }

    /**
     * Limit size that can’t be traded through. Present for New and Change Update Actions only.
     *
     * @return the NttSize field
     */
    public NttSizeField nttSize() {
        return nttSize;
    }

    /**
     * Returns whether the fields before the Price put it on the wire.
     *
     * <p>Decode reads the Price where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the Price is on the wire
     */
    public boolean pricePresent() {
        return (updateAction.rawValue() == 'N') || (updateAction.rawValue() == 'C');
    }

    /**
     * Returns whether the fields before the Size put it on the wire.
     *
     * <p>Decode reads the Size where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the Size is on the wire
     */
    public boolean sizePresent() {
        return (updateAction.rawValue() == 'N') || (updateAction.rawValue() == 'C');
    }

    /**
     * Returns whether the fields before the CustSize put it on the wire.
     *
     * <p>Decode reads the CustSize where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the CustSize is on the wire
     */
    public boolean custSizePresent() {
        return (updateAction.rawValue() == 'N') || (updateAction.rawValue() == 'C');
    }

    /**
     * Returns whether the fields before the ProCustSize put it on the wire.
     *
     * <p>Decode reads the ProCustSize where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the ProCustSize is on the wire
     */
    public boolean proCustSizePresent() {
        return (updateAction.rawValue() == 'N') || (updateAction.rawValue() == 'C');
    }

    /**
     * Returns whether the fields before the NttSize put it on the wire.
     *
     * <p>Decode reads the NttSize where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NttSize is on the wire
     */
    public boolean nttSizePresent() {
        return (updateAction.rawValue() == 'N') || (updateAction.rawValue() == 'C');
    }

    private boolean onWire(Field field) {
        return (field != price || pricePresent()) && (field != size || sizePresent()) && (field != custSize || custSizePresent()) && (field != proCustSize || proCustSizePresent()) && (field != nttSize || nttSizePresent());
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + (pricePresent() ? PriceField.BYTE_LENGTH : 0) + (sizePresent() ? SizeField.BYTE_LENGTH : 0) + (custSizePresent() ? CustSizeField.BYTE_LENGTH : 0) + (proCustSizePresent() ? ProCustSizeField.BYTE_LENGTH : 0) + (nttSizePresent() ? NttSizeField.BYTE_LENGTH : 0);
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!updateAction.parse(data, cursor)) {
            return false;
        }
        cursor += UpdateActionField.BYTE_LENGTH;
        if (!depthSide.parse(data, cursor)) {
            return false;
        }
        cursor += DepthSideField.BYTE_LENGTH;
        if (!level.parse(data, cursor)) {
            return false;
        }
        cursor += LevelField.BYTE_LENGTH;
        if (pricePresent()) {
            if (end - cursor < PriceField.BYTE_LENGTH || !price.parse(data, cursor)) {
                return false;
            }
            cursor += PriceField.BYTE_LENGTH;
        }
        if (end - cursor < 0) {
            return false;
        }
        if (sizePresent()) {
            if (end - cursor < SizeField.BYTE_LENGTH || !size.parse(data, cursor)) {
                return false;
            }
            cursor += SizeField.BYTE_LENGTH;
        }
        if (end - cursor < 0) {
            return false;
        }
        if (custSizePresent()) {
            if (end - cursor < CustSizeField.BYTE_LENGTH || !custSize.parse(data, cursor)) {
                return false;
            }
            cursor += CustSizeField.BYTE_LENGTH;
        }
        if (end - cursor < 0) {
            return false;
        }
        if (proCustSizePresent()) {
            if (end - cursor < ProCustSizeField.BYTE_LENGTH || !proCustSize.parse(data, cursor)) {
                return false;
            }
            cursor += ProCustSizeField.BYTE_LENGTH;
        }
        if (end - cursor < 0) {
            return false;
        }
        if (nttSizePresent()) {
            if (end - cursor < NttSizeField.BYTE_LENGTH || !nttSize.parse(data, cursor)) {
                return false;
            }
            cursor += NttSizeField.BYTE_LENGTH;
        }

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (pricePresent() != price.hasValue()) {
            throw new IllegalStateException(price.hasValue() ? "price holds a value the fields before it leave off the wire" : "price holds no value, though the fields before it put it on the wire");
        }
        if (sizePresent() != size.hasValue()) {
            throw new IllegalStateException(size.hasValue() ? "size holds a value the fields before it leave off the wire" : "size holds no value, though the fields before it put it on the wire");
        }
        if (custSizePresent() != custSize.hasValue()) {
            throw new IllegalStateException(custSize.hasValue() ? "custSize holds a value the fields before it leave off the wire" : "custSize holds no value, though the fields before it put it on the wire");
        }
        if (proCustSizePresent() != proCustSize.hasValue()) {
            throw new IllegalStateException(proCustSize.hasValue() ? "proCustSize holds a value the fields before it leave off the wire" : "proCustSize holds no value, though the fields before it put it on the wire");
        }
        if (nttSizePresent() != nttSize.hasValue()) {
            throw new IllegalStateException(nttSize.hasValue() ? "nttSize holds a value the fields before it leave off the wire" : "nttSize holds no value, though the fields before it put it on the wire");
        }
        int cursor = offset;
        cursor = updateAction.encode(data, cursor);
        cursor = depthSide.encode(data, cursor);
        cursor = level.encode(data, cursor);
        if (pricePresent()) {
            cursor = price.encode(data, cursor);
        }
        if (sizePresent()) {
            cursor = size.encode(data, cursor);
        }
        if (custSizePresent()) {
            cursor = custSize.encode(data, cursor);
        }
        if (proCustSizePresent()) {
            cursor = proCustSize.encode(data, cursor);
        }
        if (nttSizePresent()) {
            cursor = nttSize.encode(data, cursor);
        }
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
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
        for (Field field : fields()) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields()) {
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
        return fields.stream().filter(this::onWire).toList();
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "UpdateAction" -> Optional.of(updateAction);
            case "DepthSide" -> Optional.of(depthSide);
            case "Level" -> Optional.of(level);
            case "Price" -> Optional.of(price);
            case "Size" -> Optional.of(size);
            case "CustSize" -> Optional.of(custSize);
            case "ProCustSize" -> Optional.of(proCustSize);
            case "NttSize" -> Optional.of(nttSize);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof DepthIncrementalsEntry message)) {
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

        List<Field> onWire = fields();
        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < onWire.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                onWire.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : onWire) {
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
        if (!(other instanceof DepthIncrementalsEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
