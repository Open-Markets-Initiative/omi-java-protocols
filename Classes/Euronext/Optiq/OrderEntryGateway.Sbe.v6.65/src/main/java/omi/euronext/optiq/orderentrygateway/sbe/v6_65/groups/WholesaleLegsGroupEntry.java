package omi.euronext.optiq.orderentrygateway.sbe.v6_65.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.BidQuantityField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.LegLastTradingDateField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.LegPriceField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.LegPutOrCallField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.LegRatioOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.LegSecurityTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.LegSideOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.LegStrikePriceField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.LegSymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.fields.OfferQuantityField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.types.GroupEntry;
import omi.euronext.optiq.orderentrygateway.sbe.v6_65.types.PrintOptions;

/**
 * One entry of the WholesaleLegsGroup repeating group.
 *
 * <p>WholesaleLegsRep</p>
 */
public final class WholesaleLegsGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * The width of this entry's fixed part, which its block length states on the wire.
     */
    public static final int ROOT_BYTE_LENGTH = 51;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "WholesaleLegsGroup";

    /**
     * legSymbolIndex
     */
    private final LegSymbolIndexField legSymbolIndex = new LegSymbolIndexField();

    /**
     * legPrice
     */
    private final LegPriceField legPrice = new LegPriceField();

    /**
     * bidQuantity
     */
    private final BidQuantityField bidQuantity = new BidQuantityField();

    /**
     * offerQuantity
     */
    private final OfferQuantityField offerQuantity = new OfferQuantityField();

    /**
     * legSide
     */
    private final LegSideOptionalField legSideOptional = new LegSideOptionalField();

    /**
     * legStrikePrice
     */
    private final LegStrikePriceField legStrikePrice = new LegStrikePriceField();

    /**
     * legRatio
     */
    private final LegRatioOptionalField legRatioOptional = new LegRatioOptionalField();

    /**
     * legPutOrCall
     */
    private final LegPutOrCallField legPutOrCall = new LegPutOrCallField();

    /**
     * legSecurityType
     */
    private final LegSecurityTypeField legSecurityType = new LegSecurityTypeField();

    /**
     * legLastTradingDate
     */
    private final LegLastTradingDateField legLastTradingDate = new LegLastTradingDateField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(legSymbolIndex, legPrice, bidQuantity, offerQuantity, legSideOptional, legStrikePrice, legRatioOptional, legPutOrCall, legSecurityType, legLastTradingDate);

    private byte[] buffer;

    private boolean decoded;

    /**
     * legSymbolIndex
     *
     * @return the LegSymbolIndex field
     */
    public LegSymbolIndexField legSymbolIndex() {
        return legSymbolIndex;
    }

    /**
     * legPrice
     *
     * @return the LegPrice field
     */
    public LegPriceField legPrice() {
        return legPrice;
    }

    /**
     * bidQuantity
     *
     * @return the BidQuantity field
     */
    public BidQuantityField bidQuantity() {
        return bidQuantity;
    }

    /**
     * offerQuantity
     *
     * @return the OfferQuantity field
     */
    public OfferQuantityField offerQuantity() {
        return offerQuantity;
    }

    /**
     * legSide
     *
     * @return the LegSideOptional field
     */
    public LegSideOptionalField legSideOptional() {
        return legSideOptional;
    }

    /**
     * legStrikePrice
     *
     * @return the LegStrikePrice field
     */
    public LegStrikePriceField legStrikePrice() {
        return legStrikePrice;
    }

    /**
     * legRatio
     *
     * @return the LegRatioOptional field
     */
    public LegRatioOptionalField legRatioOptional() {
        return legRatioOptional;
    }

    /**
     * legPutOrCall
     *
     * @return the LegPutOrCall field
     */
    public LegPutOrCallField legPutOrCall() {
        return legPutOrCall;
    }

    /**
     * legSecurityType
     *
     * @return the LegSecurityType field
     */
    public LegSecurityTypeField legSecurityType() {
        return legSecurityType;
    }

    /**
     * legLastTradingDate
     *
     * @return the LegLastTradingDate field
     */
    public LegLastTradingDateField legLastTradingDate() {
        return legLastTradingDate;
    }

    private int wireBlock = ROOT_BYTE_LENGTH;

    private byte[] blockTrailer = new byte[0];

    /**
     * Sets the width the wire gives this entry's fixed part, as the list holding it states.
     *
     * @param wireBlock the width in bytes
     */
    public void wireBlock(int wireBlock) {
        this.wireBlock = wireBlock;
    }

    /**
     * Returns the bytes of this entry's known fields that lie wholly inside its block.
     *
     * @return the width in bytes; a field past it is absent
     */
    public int knownBytes() {
        if (wireBlock >= 51) {
            return 51;
        }
        if (wireBlock >= 43) {
            return 43;
        }
        if (wireBlock >= 42) {
            return 42;
        }
        if (wireBlock >= 41) {
            return 41;
        }
        if (wireBlock >= 37) {
            return 37;
        }
        if (wireBlock >= 29) {
            return 29;
        }
        if (wireBlock >= 28) {
            return 28;
        }
        if (wireBlock >= 20) {
            return 20;
        }
        if (wireBlock >= 12) {
            return 12;
        }
        if (wireBlock >= 4) {
            return 4;
        }
        return 0;
    }

    /**
     * Returns what this entry's block held past the fields this class knows.
     *
     * @return a copy of those bytes, empty when the block held no more
     */
    public byte[] blockTrailer() {
        return blockTrailer.clone();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        return parseBlock(data, offset, end, ROOT_BYTE_LENGTH);
    }

    /**
     * Decodes this entry given the width the wire states for its fixed part.
     *
     * @param data   the buffer to decode from
     * @param offset the index of this entry's first byte
     * @param end    the index just past the last byte this entry may read
     * @param block  the width of the fixed part
     * @return true when every field inside the block, and what follows it, decoded
     */
    public boolean parseBlock(byte[] data, int offset, int end, int block) {
        clear();
        this.wireBlock = block;
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock) {
            return false;
        }

        int cursor = offset;
        int known = knownBytes();
        if (known >= 4) {
            if (!legSymbolIndex.parse(data, cursor)) {
                return false;
            }
            cursor += LegSymbolIndexField.BYTE_LENGTH;
        }
        if (known >= 12) {
            if (!legPrice.parse(data, cursor)) {
                return false;
            }
            cursor += LegPriceField.BYTE_LENGTH;
        }
        if (known >= 20) {
            if (!bidQuantity.parse(data, cursor)) {
                return false;
            }
            cursor += BidQuantityField.BYTE_LENGTH;
        }
        if (known >= 28) {
            if (!offerQuantity.parse(data, cursor)) {
                return false;
            }
            cursor += OfferQuantityField.BYTE_LENGTH;
        }
        if (known >= 29) {
            if (!legSideOptional.parse(data, cursor)) {
                return false;
            }
            cursor += LegSideOptionalField.BYTE_LENGTH;
        }
        if (known >= 37) {
            if (!legStrikePrice.parse(data, cursor)) {
                return false;
            }
            cursor += LegStrikePriceField.BYTE_LENGTH;
        }
        if (known >= 41) {
            if (!legRatioOptional.parse(data, cursor)) {
                return false;
            }
            cursor += LegRatioOptionalField.BYTE_LENGTH;
        }
        if (known >= 42) {
            if (!legPutOrCall.parse(data, cursor)) {
                return false;
            }
            cursor += LegPutOrCallField.BYTE_LENGTH;
        }
        if (known >= 43) {
            if (!legSecurityType.parse(data, cursor)) {
                return false;
            }
            cursor += LegSecurityTypeField.BYTE_LENGTH;
        }
        if (known >= 51) {
            if (!legLastTradingDate.parse(data, cursor)) {
                return false;
            }
            cursor += LegLastTradingDateField.BYTE_LENGTH;
        }
        if (wireBlock > known) {
            this.blockTrailer = Arrays.copyOfRange(data, offset + known, offset + wireBlock);
        }
        cursor = offset + wireBlock;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        int known = knownBytes();
        if (known >= 4) {
            cursor = legSymbolIndex.encode(data, cursor);
        }
        if (known >= 12) {
            cursor = legPrice.encode(data, cursor);
        }
        if (known >= 20) {
            cursor = bidQuantity.encode(data, cursor);
        }
        if (known >= 28) {
            cursor = offerQuantity.encode(data, cursor);
        }
        if (known >= 29) {
            cursor = legSideOptional.encode(data, cursor);
        }
        if (known >= 37) {
            cursor = legStrikePrice.encode(data, cursor);
        }
        if (known >= 41) {
            cursor = legRatioOptional.encode(data, cursor);
        }
        if (known >= 42) {
            cursor = legPutOrCall.encode(data, cursor);
        }
        if (known >= 43) {
            cursor = legSecurityType.encode(data, cursor);
        }
        if (known >= 51) {
            cursor = legLastTradingDate.encode(data, cursor);
        }
        int kept = Math.min(blockTrailer.length, wireBlock - known);
        System.arraycopy(blockTrailer, 0, data, offset + known, kept);
        Arrays.fill(data, offset + known + kept, offset + wireBlock, (byte) 0);
        cursor = offset + wireBlock;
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
        this.blockTrailer = new byte[0];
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
            if ((!decoded || field.hasValue()) && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if ((!decoded || field.hasValue()) && !field.isValid()) {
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
            case "LegSymbolIndex" -> Optional.of(legSymbolIndex);
            case "LegPrice" -> Optional.of(legPrice);
            case "BidQuantity" -> Optional.of(bidQuantity);
            case "OfferQuantity" -> Optional.of(offerQuantity);
            case "LegSideOptional" -> Optional.of(legSideOptional);
            case "LegStrikePrice" -> Optional.of(legStrikePrice);
            case "LegRatioOptional" -> Optional.of(legRatioOptional);
            case "LegPutOrCall" -> Optional.of(legPutOrCall);
            case "LegSecurityType" -> Optional.of(legSecurityType);
            case "LegLastTradingDate" -> Optional.of(legLastTradingDate);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof WholesaleLegsGroupEntry message)) {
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
        if (!(other instanceof WholesaleLegsGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
