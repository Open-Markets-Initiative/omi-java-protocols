package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.CallPutBField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.IdentifierPrefixBField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.InstrumentNameBField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.IsDeltaOptionField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.SecondaryInstrumentNameBField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.StrikeField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.ExpiryDate;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.SecondaryExpiryDate;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Field;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.GroupEntry;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.PrintOptions;

/**
 * The OrderContract record a message holds.
 *
 * <p>Order Contract</p>
 */
public final class OrderContract implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "OrderContract";

    /**
     * Identifies the type of the contract.
     */
    private final IdentifierPrefixBField identifierPrefixB = new IdentifierPrefixBField();

    /**
     * The short name of the instrument.
     */
    private final InstrumentNameBField instrumentNameB = new InstrumentNameBField();

    /**
     * For option contracts, indicates the strike price.
     */
    private final StrikeField strike = new StrikeField();

    /**
     * Call (C) or Put (P) indicator for an option contract.
     */
    private final CallPutBField callPutB = new CallPutBField();

    /**
     * The Short Name of the second instrument traded for split contracts.
     */
    private final SecondaryInstrumentNameBField secondaryInstrumentNameB = new SecondaryInstrumentNameBField();

    /**
     * For option contracts, indicates if this is a Delta Neutral Option strategy.
     */
    private final IsDeltaOptionField isDeltaOption = new IsDeltaOptionField();

    /**
     * Expiry Date
     */
    private final ExpiryDate expiryDate = new ExpiryDate();

    /**
     * Secondary Expiry Date
     */
    private final SecondaryExpiryDate secondaryExpiryDate = new SecondaryExpiryDate();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(identifierPrefixB), expiryDate.fields(), List.<Field>of(instrumentNameB), List.<Field>of(strike), List.<Field>of(callPutB), secondaryExpiryDate.fields(), List.<Field>of(secondaryInstrumentNameB), List.<Field>of(isDeltaOption)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifies the type of the contract.
     *
     * @return the IdentifierPrefixB field
     */
    public IdentifierPrefixBField identifierPrefixB() {
        return identifierPrefixB;
    }

    /**
     * The short name of the instrument.
     *
     * @return the InstrumentNameB field
     */
    public InstrumentNameBField instrumentNameB() {
        return instrumentNameB;
    }

    /**
     * For option contracts, indicates the strike price.
     *
     * @return the Strike field
     */
    public StrikeField strike() {
        return strike;
    }

    /**
     * Call (C) or Put (P) indicator for an option contract.
     *
     * @return the CallPutB field
     */
    public CallPutBField callPutB() {
        return callPutB;
    }

    /**
     * The Short Name of the second instrument traded for split contracts.
     *
     * @return the SecondaryInstrumentNameB field
     */
    public SecondaryInstrumentNameBField secondaryInstrumentNameB() {
        return secondaryInstrumentNameB;
    }

    /**
     * For option contracts, indicates if this is a Delta Neutral Option strategy.
     *
     * @return the IsDeltaOption field
     */
    public IsDeltaOptionField isDeltaOption() {
        return isDeltaOption;
    }

    /**
     * Expiry Date
     *
     * @return the ExpiryDate record
     */
    public ExpiryDate expiryDate() {
        return expiryDate;
    }

    /**
     * Secondary Expiry Date
     *
     * @return the SecondaryExpiryDate record
     */
    public SecondaryExpiryDate secondaryExpiryDate() {
        return secondaryExpiryDate;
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
        if (!identifierPrefixB.parse(data, cursor)) {
            return false;
        }
        cursor += IdentifierPrefixBField.BYTE_LENGTH;
        if (!expiryDate.parseFrom(data, cursor, end - 32)) {
            return false;
        }
        cursor += expiryDate.byteLength();
        if (!instrumentNameB.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNameBField.BYTE_LENGTH;
        if (!strike.parse(data, cursor)) {
            return false;
        }
        cursor += StrikeField.BYTE_LENGTH;
        if (!callPutB.parse(data, cursor)) {
            return false;
        }
        cursor += CallPutBField.BYTE_LENGTH;
        if (!secondaryExpiryDate.parseFrom(data, cursor, end - 6)) {
            return false;
        }
        cursor += secondaryExpiryDate.byteLength();
        if (!secondaryInstrumentNameB.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryInstrumentNameBField.BYTE_LENGTH;
        return isDeltaOption.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = identifierPrefixB.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = instrumentNameB.encode(data, cursor);
        cursor = strike.encode(data, cursor);
        cursor = callPutB.encode(data, cursor);
        cursor = secondaryExpiryDate.encode(data, cursor);
        cursor = secondaryInstrumentNameB.encode(data, cursor);
        cursor = isDeltaOption.encode(data, cursor);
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
        expiryDate.clear();
        secondaryExpiryDate.clear();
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
            case "IdentifierPrefixB" -> Optional.of(identifierPrefixB);
            case "InstrumentNameB" -> Optional.of(instrumentNameB);
            case "Strike" -> Optional.of(strike);
            case "CallPutB" -> Optional.of(callPutB);
            case "SecondaryInstrumentNameB" -> Optional.of(secondaryInstrumentNameB);
            case "IsDeltaOption" -> Optional.of(isDeltaOption);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof OrderContract message)) {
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
        if (!(other instanceof OrderContract message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
