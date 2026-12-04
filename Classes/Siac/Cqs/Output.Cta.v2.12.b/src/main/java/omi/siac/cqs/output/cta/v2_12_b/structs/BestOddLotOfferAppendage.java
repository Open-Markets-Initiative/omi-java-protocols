package omi.siac.cqs.output.cta.v2_12_b.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.siac.cqs.output.cta.v2_12_b.fields.OddLotBestOfferParticipantIdField;
import omi.siac.cqs.output.cta.v2_12_b.fields.OddLotBestOfferQuotePriceField;
import omi.siac.cqs.output.cta.v2_12_b.fields.OddLotBestOfferQuoteSizeField;
import omi.siac.cqs.output.cta.v2_12_b.fields.OddLotFinraBestOfferMarketMakerIdField;
import omi.siac.cqs.output.cta.v2_12_b.types.Field;
import omi.siac.cqs.output.cta.v2_12_b.types.GroupEntry;
import omi.siac.cqs.output.cta.v2_12_b.types.PrintOptions;

/**
 * The BestOddLotOfferAppendage record a message holds.
 *
 * <p>Best Odd Lot Offer Appendage</p>
 */
public final class BestOddLotOfferAppendage implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "BestOddLotOfferAppendage";

    /**
     * Identifies the Participant that submitted the Best Odd Lot Offer on a consolidated basis
     */
    private final OddLotBestOfferParticipantIdField oddLotBestOfferParticipantId = new OddLotBestOfferParticipantIdField();

    /**
     * Long, implied 6 decimal places. Represents the Best Odd Lot Offer Price on a consolidated basis
     */
    private final OddLotBestOfferQuotePriceField oddLotBestOfferQuotePrice = new OddLotBestOfferQuotePriceField();

    /**
     * Represents the Best Odd Lot Offer Size associated with the Best Offer Price on a consolidated basis
     */
    private final OddLotBestOfferQuoteSizeField oddLotBestOfferQuoteSize = new OddLotBestOfferQuoteSizeField();

    /**
     * Identifier of the FINRA ADF Market Maker that had the FINRA Best Odd Lot Offer
     */
    private final OddLotFinraBestOfferMarketMakerIdField oddLotFinraBestOfferMarketMakerId = new OddLotFinraBestOfferMarketMakerIdField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(oddLotBestOfferParticipantId, oddLotBestOfferQuotePrice, oddLotBestOfferQuoteSize, oddLotFinraBestOfferMarketMakerId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifies the Participant that submitted the Best Odd Lot Offer on a consolidated basis
     *
     * @return the OddLotBestOfferParticipantId field
     */
    public OddLotBestOfferParticipantIdField oddLotBestOfferParticipantId() {
        return oddLotBestOfferParticipantId;
    }

    /**
     * Long, implied 6 decimal places. Represents the Best Odd Lot Offer Price on a consolidated basis
     *
     * @return the OddLotBestOfferQuotePrice field
     */
    public OddLotBestOfferQuotePriceField oddLotBestOfferQuotePrice() {
        return oddLotBestOfferQuotePrice;
    }

    /**
     * Represents the Best Odd Lot Offer Size associated with the Best Offer Price on a consolidated basis
     *
     * @return the OddLotBestOfferQuoteSize field
     */
    public OddLotBestOfferQuoteSizeField oddLotBestOfferQuoteSize() {
        return oddLotBestOfferQuoteSize;
    }

    /**
     * Identifier of the FINRA ADF Market Maker that had the FINRA Best Odd Lot Offer
     *
     * @return the OddLotFinraBestOfferMarketMakerId field
     */
    public OddLotFinraBestOfferMarketMakerIdField oddLotFinraBestOfferMarketMakerId() {
        return oddLotFinraBestOfferMarketMakerId;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!oddLotBestOfferParticipantId.parse(data, cursor)) {
            return false;
        }
        cursor += OddLotBestOfferParticipantIdField.BYTE_LENGTH;
        if (!oddLotBestOfferQuotePrice.parse(data, cursor)) {
            return false;
        }
        cursor += OddLotBestOfferQuotePriceField.BYTE_LENGTH;
        if (!oddLotBestOfferQuoteSize.parse(data, cursor)) {
            return false;
        }
        cursor += OddLotBestOfferQuoteSizeField.BYTE_LENGTH;
        return oddLotFinraBestOfferMarketMakerId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = oddLotBestOfferParticipantId.encode(data, cursor);
        cursor = oddLotBestOfferQuotePrice.encode(data, cursor);
        cursor = oddLotBestOfferQuoteSize.encode(data, cursor);
        cursor = oddLotFinraBestOfferMarketMakerId.encode(data, cursor);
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
            case "OddLotBestOfferParticipantId" -> Optional.of(oddLotBestOfferParticipantId);
            case "OddLotBestOfferQuotePrice" -> Optional.of(oddLotBestOfferQuotePrice);
            case "OddLotBestOfferQuoteSize" -> Optional.of(oddLotBestOfferQuoteSize);
            case "OddLotFinraBestOfferMarketMakerId" -> Optional.of(oddLotFinraBestOfferMarketMakerId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof BestOddLotOfferAppendage message)) {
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
        if (!(other instanceof BestOddLotOfferAppendage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
