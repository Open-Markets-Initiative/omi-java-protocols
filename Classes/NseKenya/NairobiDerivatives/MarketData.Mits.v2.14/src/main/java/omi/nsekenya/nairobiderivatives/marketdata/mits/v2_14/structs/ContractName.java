package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.CallPutCField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.IdentifierPrefixIField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.IsDeltaOptionField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.StrikeField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.Date;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.InstrumentNameP;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.SecondaryDate;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.SecondaryInstrumentNameP;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Field;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.GroupEntry;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.PrintOptions;

/**
 * The ContractName record a message holds.
 *
 * <p>Contract Name</p>
 */
public final class ContractName implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "ContractName";

    /**
     * Defines the asset class of the contract.
     */
    private final IdentifierPrefixIField identifierPrefixI = new IdentifierPrefixIField();

    /**
     * For option contracts, indicates the strike price.
     */
    private final StrikeField strike = new StrikeField();

    /**
     * For option contracts, indicates if this is a Call or Put option contract.
     */
    private final CallPutCField callPutC = new CallPutCField();

    /**
     * For option contracts, indicates if this is a Delta Neutral Option strategy.
     */
    private final IsDeltaOptionField isDeltaOption = new IsDeltaOptionField();

    /**
     * Date
     */
    private final Date date = new Date();

    /**
     * Defines the instrument which represents this contract.
     */
    private final InstrumentNameP instrumentNameP = new InstrumentNameP();

    /**
     * Secondary Date
     */
    private final SecondaryDate secondaryDate = new SecondaryDate();

    /**
     * For strategy type products such as Product spreads, represents the instrument name of the second leg of the contract.
     */
    private final SecondaryInstrumentNameP secondaryInstrumentNameP = new SecondaryInstrumentNameP();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(identifierPrefixI), date.fields(), instrumentNameP.fields(), List.<Field>of(strike), List.<Field>of(callPutC), secondaryDate.fields(), secondaryInstrumentNameP.fields(), List.<Field>of(isDeltaOption)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Defines the asset class of the contract.
     *
     * @return the IdentifierPrefixI field
     */
    public IdentifierPrefixIField identifierPrefixI() {
        return identifierPrefixI;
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
     * For option contracts, indicates if this is a Call or Put option contract.
     *
     * @return the CallPutC field
     */
    public CallPutCField callPutC() {
        return callPutC;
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
     * Date
     *
     * @return the Date record
     */
    public Date date() {
        return date;
    }

    /**
     * Defines the instrument which represents this contract.
     *
     * @return the InstrumentNameP record
     */
    public InstrumentNameP instrumentNameP() {
        return instrumentNameP;
    }

    /**
     * Secondary Date
     *
     * @return the SecondaryDate record
     */
    public SecondaryDate secondaryDate() {
        return secondaryDate;
    }

    /**
     * For strategy type products such as Product spreads, represents the instrument name of the second leg of the contract.
     *
     * @return the SecondaryInstrumentNameP record
     */
    public SecondaryInstrumentNameP secondaryInstrumentNameP() {
        return secondaryInstrumentNameP;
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
        if (!identifierPrefixI.parse(data, cursor)) {
            return false;
        }
        cursor += IdentifierPrefixIField.BYTE_LENGTH;
        if (!date.parseFrom(data, cursor, end - 32)) {
            return false;
        }
        cursor += date.byteLength();
        if (!instrumentNameP.parseFrom(data, cursor, end - 27)) {
            return false;
        }
        cursor += instrumentNameP.byteLength();
        if (!strike.parse(data, cursor)) {
            return false;
        }
        cursor += StrikeField.BYTE_LENGTH;
        if (!callPutC.parse(data, cursor)) {
            return false;
        }
        cursor += CallPutCField.BYTE_LENGTH;
        if (!secondaryDate.parseFrom(data, cursor, end - 6)) {
            return false;
        }
        cursor += secondaryDate.byteLength();
        if (!secondaryInstrumentNameP.parseFrom(data, cursor, end - 1)) {
            return false;
        }
        cursor += secondaryInstrumentNameP.byteLength();
        return isDeltaOption.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = identifierPrefixI.encode(data, cursor);
        cursor = date.encode(data, cursor);
        cursor = instrumentNameP.encode(data, cursor);
        cursor = strike.encode(data, cursor);
        cursor = callPutC.encode(data, cursor);
        cursor = secondaryDate.encode(data, cursor);
        cursor = secondaryInstrumentNameP.encode(data, cursor);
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
        date.clear();
        instrumentNameP.clear();
        secondaryDate.clear();
        secondaryInstrumentNameP.clear();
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
            case "IdentifierPrefixI" -> Optional.of(identifierPrefixI);
            case "Strike" -> Optional.of(strike);
            case "CallPutC" -> Optional.of(callPutC);
            case "IsDeltaOption" -> Optional.of(isDeltaOption);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof ContractName message)) {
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
        if (!(other instanceof ContractName message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
