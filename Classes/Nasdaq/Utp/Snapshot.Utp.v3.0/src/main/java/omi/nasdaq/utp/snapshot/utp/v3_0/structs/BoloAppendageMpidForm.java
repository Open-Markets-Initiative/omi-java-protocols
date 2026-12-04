package omi.nasdaq.utp.snapshot.utp.v3_0.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.BoloAskPriceField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.BoloAskSizeField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.BoloBestAskMarketCenterField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.BoloBestAskMarketParticipantIdentifierField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.BoloBestBidMarketCenterField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.BoloBestBidMarketParticipantIdentifierField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.BoloBidPriceField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.BoloBidSizeField;
import omi.nasdaq.utp.snapshot.utp.v3_0.types.Field;
import omi.nasdaq.utp.snapshot.utp.v3_0.types.GroupEntry;
import omi.nasdaq.utp.snapshot.utp.v3_0.types.PrintOptions;

/**
 * The BoloAppendageMpidForm record a message holds.
 *
 * <p>BOLO Appendage MPID Form</p>
 */
public final class BoloAppendageMpidForm implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "BoloAppendageMpidForm";

    /**
     * BOLO Best Bid Market Center
     */
    private final BoloBestBidMarketCenterField boloBestBidMarketCenter = new BoloBestBidMarketCenterField();

    /**
     * BOLO Bid Price, 6 implied decimal places
     */
    private final BoloBidPriceField boloBidPrice = new BoloBidPriceField();

    /**
     * BOLO Bid Size
     */
    private final BoloBidSizeField boloBidSize = new BoloBidSizeField();

    /**
     * BOLO Best Ask Market Center
     */
    private final BoloBestAskMarketCenterField boloBestAskMarketCenter = new BoloBestAskMarketCenterField();

    /**
     * BOLO Ask Price, 6 implied decimal places
     */
    private final BoloAskPriceField boloAskPrice = new BoloAskPriceField();

    /**
     * BOLO Ask Size
     */
    private final BoloAskSizeField boloAskSize = new BoloAskSizeField();

    /**
     * BOLO Best Bid Market Participant Identifier (ADF MPID)
     */
    private final BoloBestBidMarketParticipantIdentifierField boloBestBidMarketParticipantIdentifier = new BoloBestBidMarketParticipantIdentifierField();

    /**
     * BOLO Best Ask Market Participant Identifier (ADF MPID)
     */
    private final BoloBestAskMarketParticipantIdentifierField boloBestAskMarketParticipantIdentifier = new BoloBestAskMarketParticipantIdentifierField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(boloBestBidMarketCenter, boloBidPrice, boloBidSize, boloBestAskMarketCenter, boloAskPrice, boloAskSize, boloBestBidMarketParticipantIdentifier, boloBestAskMarketParticipantIdentifier);

    private byte[] buffer;

    private boolean decoded;

    /**
     * BOLO Best Bid Market Center
     *
     * @return the BoloBestBidMarketCenter field
     */
    public BoloBestBidMarketCenterField boloBestBidMarketCenter() {
        return boloBestBidMarketCenter;
    }

    /**
     * BOLO Bid Price, 6 implied decimal places
     *
     * @return the BoloBidPrice field
     */
    public BoloBidPriceField boloBidPrice() {
        return boloBidPrice;
    }

    /**
     * BOLO Bid Size
     *
     * @return the BoloBidSize field
     */
    public BoloBidSizeField boloBidSize() {
        return boloBidSize;
    }

    /**
     * BOLO Best Ask Market Center
     *
     * @return the BoloBestAskMarketCenter field
     */
    public BoloBestAskMarketCenterField boloBestAskMarketCenter() {
        return boloBestAskMarketCenter;
    }

    /**
     * BOLO Ask Price, 6 implied decimal places
     *
     * @return the BoloAskPrice field
     */
    public BoloAskPriceField boloAskPrice() {
        return boloAskPrice;
    }

    /**
     * BOLO Ask Size
     *
     * @return the BoloAskSize field
     */
    public BoloAskSizeField boloAskSize() {
        return boloAskSize;
    }

    /**
     * BOLO Best Bid Market Participant Identifier (ADF MPID)
     *
     * @return the BoloBestBidMarketParticipantIdentifier field
     */
    public BoloBestBidMarketParticipantIdentifierField boloBestBidMarketParticipantIdentifier() {
        return boloBestBidMarketParticipantIdentifier;
    }

    /**
     * BOLO Best Ask Market Participant Identifier (ADF MPID)
     *
     * @return the BoloBestAskMarketParticipantIdentifier field
     */
    public BoloBestAskMarketParticipantIdentifierField boloBestAskMarketParticipantIdentifier() {
        return boloBestAskMarketParticipantIdentifier;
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
        if (!boloBestBidMarketCenter.parse(data, cursor)) {
            return false;
        }
        cursor += BoloBestBidMarketCenterField.BYTE_LENGTH;
        if (!boloBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BoloBidPriceField.BYTE_LENGTH;
        if (!boloBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BoloBidSizeField.BYTE_LENGTH;
        if (!boloBestAskMarketCenter.parse(data, cursor)) {
            return false;
        }
        cursor += BoloBestAskMarketCenterField.BYTE_LENGTH;
        if (!boloAskPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BoloAskPriceField.BYTE_LENGTH;
        if (!boloAskSize.parse(data, cursor)) {
            return false;
        }
        cursor += BoloAskSizeField.BYTE_LENGTH;
        if (!boloBestBidMarketParticipantIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += BoloBestBidMarketParticipantIdentifierField.BYTE_LENGTH;
        return boloBestAskMarketParticipantIdentifier.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = boloBestBidMarketCenter.encode(data, cursor);
        cursor = boloBidPrice.encode(data, cursor);
        cursor = boloBidSize.encode(data, cursor);
        cursor = boloBestAskMarketCenter.encode(data, cursor);
        cursor = boloAskPrice.encode(data, cursor);
        cursor = boloAskSize.encode(data, cursor);
        cursor = boloBestBidMarketParticipantIdentifier.encode(data, cursor);
        cursor = boloBestAskMarketParticipantIdentifier.encode(data, cursor);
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
            case "BoloBestBidMarketCenter" -> Optional.of(boloBestBidMarketCenter);
            case "BoloBidPrice" -> Optional.of(boloBidPrice);
            case "BoloBidSize" -> Optional.of(boloBidSize);
            case "BoloBestAskMarketCenter" -> Optional.of(boloBestAskMarketCenter);
            case "BoloAskPrice" -> Optional.of(boloAskPrice);
            case "BoloAskSize" -> Optional.of(boloAskSize);
            case "BoloBestBidMarketParticipantIdentifier" -> Optional.of(boloBestBidMarketParticipantIdentifier);
            case "BoloBestAskMarketParticipantIdentifier" -> Optional.of(boloBestAskMarketParticipantIdentifier);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof BoloAppendageMpidForm message)) {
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
        if (!(other instanceof BoloAppendageMpidForm message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
