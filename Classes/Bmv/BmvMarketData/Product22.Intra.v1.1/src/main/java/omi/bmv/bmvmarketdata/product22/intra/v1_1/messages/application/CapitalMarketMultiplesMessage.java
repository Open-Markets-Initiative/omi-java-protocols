package omi.bmv.bmvmarketdata.product22.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.BusinessLineField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F1PUField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F1PUeField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F1PUnocField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F1PVlField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F1VeUaiidaField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F2PUField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F2PUeField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F2PUnocField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F2PVlField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.F2VeUaiidaField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.InstrumentIdField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.MultipleTypeField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.PUField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.PVlField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.PfepaMultipleField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.PflepaMultipleField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.RegistryNumberField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.SectorField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.SubLineField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.SubsectorField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.fields.VeUaiidaMultipleField;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product22.intra.v1_1.types.PrintOptions;

/**
 * Represents the CapitalMarketMultiplesMessage message from the Product22 protocol.
 *
 * <p>Capital Market Multiples</p>
 */
public final class CapitalMarketMultiplesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 130;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Capital Market Multiples Message";

    /**
     * Unique code during instruments life For the sector multiples a null is sent (represented by the maximum possible value for this type of value, in this case it is 2,147,483,647)
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * "E"=Multiple of market by transmitter, "S"=Multiple of market by sector
     */
    private final MultipleTypeField multipleType = new MultipleTypeField();

    /**
     * Registries sent number
     */
    private final RegistryNumberField registryNumber = new RegistryNumberField();

    /**
     * Sector
     */
    private final SectorField sector = new SectorField();

    /**
     * Subsector
     */
    private final SubsectorField subsector = new SubsectorField();

    /**
     * Business Line
     */
    private final BusinessLineField businessLine = new BusinessLineField();

    /**
     * Sub-Line
     */
    private final SubLineField subLine = new SubLineField();

    /**
     * P/FLEPA Multiple
     */
    private final PflepaMultipleField pflepaMultiple = new PflepaMultipleField();

    /**
     * P/FEPA Multiple
     */
    private final PfepaMultipleField pfepaMultiple = new PfepaMultipleField();

    /**
     * VE-UAIIDA Multiple
     */
    private final VeUaiidaMultipleField veUaiidaMultiple = new VeUaiidaMultipleField();

    /**
     * P U
     */
    private final PUField pU = new PUField();

    /**
     * P VL
     */
    private final PVlField pVl = new PVlField();

    /**
     * F1_P_UNOC
     */
    private final F1PUnocField f1PUnoc = new F1PUnocField();

    /**
     * F2_P_UNOC
     */
    private final F2PUnocField f2PUnoc = new F2PUnocField();

    /**
     * F1_P_UE
     */
    private final F1PUeField f1PUe = new F1PUeField();

    /**
     * F2_P_UE
     */
    private final F2PUeField f2PUe = new F2PUeField();

    /**
     * F1_VE_UAIIDA
     */
    private final F1VeUaiidaField f1VeUaiida = new F1VeUaiidaField();

    /**
     * F2_VE_UAIIDA
     */
    private final F2VeUaiidaField f2VeUaiida = new F2VeUaiidaField();

    /**
     * F1_P_U
     */
    private final F1PUField f1PU = new F1PUField();

    /**
     * F2_P_U
     */
    private final F2PUField f2PU = new F2PUField();

    /**
     * F1_P_VL
     */
    private final F1PVlField f1PVl = new F1PVlField();

    /**
     * F2_P_VL
     */
    private final F2PVlField f2PVl = new F2PVlField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentId, multipleType, registryNumber, sector, subsector, businessLine, subLine, pflepaMultiple, pfepaMultiple, veUaiidaMultiple, pU, pVl, f1PUnoc, f2PUnoc, f1PUe, f2PUe, f1VeUaiida, f2VeUaiida, f1PU, f2PU, f1PVl, f2PVl);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique code during instruments life For the sector multiples a null is sent (represented by the maximum possible value for this type of value, in this case it is 2,147,483,647)
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * "E"=Multiple of market by transmitter, "S"=Multiple of market by sector
     *
     * @return the MultipleType field
     */
    public MultipleTypeField multipleType() {
        return multipleType;
    }

    /**
     * Registries sent number
     *
     * @return the RegistryNumber field
     */
    public RegistryNumberField registryNumber() {
        return registryNumber;
    }

    /**
     * Sector
     *
     * @return the Sector field
     */
    public SectorField sector() {
        return sector;
    }

    /**
     * Subsector
     *
     * @return the Subsector field
     */
    public SubsectorField subsector() {
        return subsector;
    }

    /**
     * Business Line
     *
     * @return the BusinessLine field
     */
    public BusinessLineField businessLine() {
        return businessLine;
    }

    /**
     * Sub-Line
     *
     * @return the SubLine field
     */
    public SubLineField subLine() {
        return subLine;
    }

    /**
     * P/FLEPA Multiple
     *
     * @return the PflepaMultiple field
     */
    public PflepaMultipleField pflepaMultiple() {
        return pflepaMultiple;
    }

    /**
     * P/FEPA Multiple
     *
     * @return the PfepaMultiple field
     */
    public PfepaMultipleField pfepaMultiple() {
        return pfepaMultiple;
    }

    /**
     * VE-UAIIDA Multiple
     *
     * @return the VeUaiidaMultiple field
     */
    public VeUaiidaMultipleField veUaiidaMultiple() {
        return veUaiidaMultiple;
    }

    /**
     * P U
     *
     * @return the PU field
     */
    public PUField pU() {
        return pU;
    }

    /**
     * P VL
     *
     * @return the PVl field
     */
    public PVlField pVl() {
        return pVl;
    }

    /**
     * F1_P_UNOC
     *
     * @return the F1PUnoc field
     */
    public F1PUnocField f1PUnoc() {
        return f1PUnoc;
    }

    /**
     * F2_P_UNOC
     *
     * @return the F2PUnoc field
     */
    public F2PUnocField f2PUnoc() {
        return f2PUnoc;
    }

    /**
     * F1_P_UE
     *
     * @return the F1PUe field
     */
    public F1PUeField f1PUe() {
        return f1PUe;
    }

    /**
     * F2_P_UE
     *
     * @return the F2PUe field
     */
    public F2PUeField f2PUe() {
        return f2PUe;
    }

    /**
     * F1_VE_UAIIDA
     *
     * @return the F1VeUaiida field
     */
    public F1VeUaiidaField f1VeUaiida() {
        return f1VeUaiida;
    }

    /**
     * F2_VE_UAIIDA
     *
     * @return the F2VeUaiida field
     */
    public F2VeUaiidaField f2VeUaiida() {
        return f2VeUaiida;
    }

    /**
     * F1_P_U
     *
     * @return the F1PU field
     */
    public F1PUField f1PU() {
        return f1PU;
    }

    /**
     * F2_P_U
     *
     * @return the F2PU field
     */
    public F2PUField f2PU() {
        return f2PU;
    }

    /**
     * F1_P_VL
     *
     * @return the F1PVl field
     */
    public F1PVlField f1PVl() {
        return f1PVl;
    }

    /**
     * F2_P_VL
     *
     * @return the F2PVl field
     */
    public F2PVlField f2PVl() {
        return f2PVl;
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
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!multipleType.parse(data, cursor)) {
            return false;
        }
        cursor += MultipleTypeField.BYTE_LENGTH;
        if (!registryNumber.parse(data, cursor)) {
            return false;
        }
        cursor += RegistryNumberField.BYTE_LENGTH;
        if (!sector.parse(data, cursor)) {
            return false;
        }
        cursor += SectorField.BYTE_LENGTH;
        if (!subsector.parse(data, cursor)) {
            return false;
        }
        cursor += SubsectorField.BYTE_LENGTH;
        if (!businessLine.parse(data, cursor)) {
            return false;
        }
        cursor += BusinessLineField.BYTE_LENGTH;
        if (!subLine.parse(data, cursor)) {
            return false;
        }
        cursor += SubLineField.BYTE_LENGTH;
        if (!pflepaMultiple.parse(data, cursor)) {
            return false;
        }
        cursor += PflepaMultipleField.BYTE_LENGTH;
        if (!pfepaMultiple.parse(data, cursor)) {
            return false;
        }
        cursor += PfepaMultipleField.BYTE_LENGTH;
        if (!veUaiidaMultiple.parse(data, cursor)) {
            return false;
        }
        cursor += VeUaiidaMultipleField.BYTE_LENGTH;
        if (!pU.parse(data, cursor)) {
            return false;
        }
        cursor += PUField.BYTE_LENGTH;
        if (!pVl.parse(data, cursor)) {
            return false;
        }
        cursor += PVlField.BYTE_LENGTH;
        if (!f1PUnoc.parse(data, cursor)) {
            return false;
        }
        cursor += F1PUnocField.BYTE_LENGTH;
        if (!f2PUnoc.parse(data, cursor)) {
            return false;
        }
        cursor += F2PUnocField.BYTE_LENGTH;
        if (!f1PUe.parse(data, cursor)) {
            return false;
        }
        cursor += F1PUeField.BYTE_LENGTH;
        if (!f2PUe.parse(data, cursor)) {
            return false;
        }
        cursor += F2PUeField.BYTE_LENGTH;
        if (!f1VeUaiida.parse(data, cursor)) {
            return false;
        }
        cursor += F1VeUaiidaField.BYTE_LENGTH;
        if (!f2VeUaiida.parse(data, cursor)) {
            return false;
        }
        cursor += F2VeUaiidaField.BYTE_LENGTH;
        if (!f1PU.parse(data, cursor)) {
            return false;
        }
        cursor += F1PUField.BYTE_LENGTH;
        if (!f2PU.parse(data, cursor)) {
            return false;
        }
        cursor += F2PUField.BYTE_LENGTH;
        if (!f1PVl.parse(data, cursor)) {
            return false;
        }
        cursor += F1PVlField.BYTE_LENGTH;
        return f2PVl.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentId.encode(data, cursor);
        cursor = multipleType.encode(data, cursor);
        cursor = registryNumber.encode(data, cursor);
        cursor = sector.encode(data, cursor);
        cursor = subsector.encode(data, cursor);
        cursor = businessLine.encode(data, cursor);
        cursor = subLine.encode(data, cursor);
        cursor = pflepaMultiple.encode(data, cursor);
        cursor = pfepaMultiple.encode(data, cursor);
        cursor = veUaiidaMultiple.encode(data, cursor);
        cursor = pU.encode(data, cursor);
        cursor = pVl.encode(data, cursor);
        cursor = f1PUnoc.encode(data, cursor);
        cursor = f2PUnoc.encode(data, cursor);
        cursor = f1PUe.encode(data, cursor);
        cursor = f2PUe.encode(data, cursor);
        cursor = f1VeUaiida.encode(data, cursor);
        cursor = f2VeUaiida.encode(data, cursor);
        cursor = f1PU.encode(data, cursor);
        cursor = f2PU.encode(data, cursor);
        cursor = f1PVl.encode(data, cursor);
        cursor = f2PVl.encode(data, cursor);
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
            case "InstrumentId" -> Optional.of(instrumentId);
            case "MultipleType" -> Optional.of(multipleType);
            case "RegistryNumber" -> Optional.of(registryNumber);
            case "Sector" -> Optional.of(sector);
            case "Subsector" -> Optional.of(subsector);
            case "BusinessLine" -> Optional.of(businessLine);
            case "SubLine" -> Optional.of(subLine);
            case "PflepaMultiple" -> Optional.of(pflepaMultiple);
            case "PfepaMultiple" -> Optional.of(pfepaMultiple);
            case "VeUaiidaMultiple" -> Optional.of(veUaiidaMultiple);
            case "PU" -> Optional.of(pU);
            case "PVl" -> Optional.of(pVl);
            case "F1PUnoc" -> Optional.of(f1PUnoc);
            case "F2PUnoc" -> Optional.of(f2PUnoc);
            case "F1PUe" -> Optional.of(f1PUe);
            case "F2PUe" -> Optional.of(f2PUe);
            case "F1VeUaiida" -> Optional.of(f1VeUaiida);
            case "F2VeUaiida" -> Optional.of(f2VeUaiida);
            case "F1PU" -> Optional.of(f1PU);
            case "F2PU" -> Optional.of(f2PU);
            case "F1PVl" -> Optional.of(f1PVl);
            case "F2PVl" -> Optional.of(f2PVl);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CapitalMarketMultiplesMessage message)) {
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
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof CapitalMarketMultiplesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
