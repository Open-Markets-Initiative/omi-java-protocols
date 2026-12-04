package omi.euronext.optiq.streampro.sbe.v6_65.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.ContractSymbolIndexField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.EmmField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.EventTimeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.MdSeqNumField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.MifidExecutionIdField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.StrategyCodeField;
import omi.euronext.optiq.streampro.sbe.v6_65.structs.LiSPackageStructureMessagePackageComponentsGroups;
import omi.euronext.optiq.streampro.sbe.v6_65.types.Field;
import omi.euronext.optiq.streampro.sbe.v6_65.types.Message;
import omi.euronext.optiq.streampro.sbe.v6_65.types.PrintOptions;

/**
 * Represents the LisPackageStructureMessage message from the StreamPro protocol.
 *
 * <p>LISPackageStructureMessage</p>
 */
public final class LisPackageStructureMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 77;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Lis Package Structure Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumField mdSeqNum = new MdSeqNumField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * eventTime
     */
    private final EventTimeField eventTime = new EventTimeField();

    /**
     * contractSymbolIndex
     */
    private final ContractSymbolIndexField contractSymbolIndex = new ContractSymbolIndexField();

    /**
     * mifidExecutionID
     */
    private final MifidExecutionIdField mifidExecutionId = new MifidExecutionIdField();

    /**
     * strategyCode
     */
    private final StrategyCodeField strategyCode = new StrategyCodeField();

    /**
     * PackageComponents Block
     */
    private final LiSPackageStructureMessagePackageComponentsGroups liSPackageStructureMessagePackageComponentsGroups = new LiSPackageStructureMessagePackageComponentsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNum, rebroadcastIndicator, emm, eventTime, contractSymbolIndex, mifidExecutionId, strategyCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * mDSeqNum
     *
     * @return the MdSeqNum field
     */
    public MdSeqNumField mdSeqNum() {
        return mdSeqNum;
    }

    /**
     * rebroadcastIndicator
     *
     * @return the RebroadcastIndicator field
     */
    public RebroadcastIndicatorField rebroadcastIndicator() {
        return rebroadcastIndicator;
    }

    /**
     * eMM
     *
     * @return the Emm field
     */
    public EmmField emm() {
        return emm;
    }

    /**
     * eventTime
     *
     * @return the EventTime field
     */
    public EventTimeField eventTime() {
        return eventTime;
    }

    /**
     * contractSymbolIndex
     *
     * @return the ContractSymbolIndex field
     */
    public ContractSymbolIndexField contractSymbolIndex() {
        return contractSymbolIndex;
    }

    /**
     * mifidExecutionID
     *
     * @return the MifidExecutionId field
     */
    public MifidExecutionIdField mifidExecutionId() {
        return mifidExecutionId;
    }

    /**
     * strategyCode
     *
     * @return the StrategyCode field
     */
    public StrategyCodeField strategyCode() {
        return strategyCode;
    }

    /**
     * PackageComponents Block
     *
     * @return the LiSPackageStructureMessagePackageComponentsGroups record
     */
    public LiSPackageStructureMessagePackageComponentsGroups liSPackageStructureMessagePackageComponentsGroups() {
        return liSPackageStructureMessagePackageComponentsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + liSPackageStructureMessagePackageComponentsGroups.byteLength() - LiSPackageStructureMessagePackageComponentsGroups.MINIMUM_BYTE_LENGTH;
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
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(eventTime.value());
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
        if (!mdSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MdSeqNumField.BYTE_LENGTH;
        if (!rebroadcastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RebroadcastIndicatorField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!eventTime.parse(data, cursor)) {
            return false;
        }
        cursor += EventTimeField.BYTE_LENGTH;
        if (!contractSymbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSymbolIndexField.BYTE_LENGTH;
        if (!mifidExecutionId.parse(data, cursor)) {
            return false;
        }
        cursor += MifidExecutionIdField.BYTE_LENGTH;
        if (!strategyCode.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyCodeField.BYTE_LENGTH;
        if (!liSPackageStructureMessagePackageComponentsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += liSPackageStructureMessagePackageComponentsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = mdSeqNum.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = eventTime.encode(data, cursor);
        cursor = contractSymbolIndex.encode(data, cursor);
        cursor = mifidExecutionId.encode(data, cursor);
        cursor = strategyCode.encode(data, cursor);
        cursor = liSPackageStructureMessagePackageComponentsGroups.encode(data, cursor);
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
        liSPackageStructureMessagePackageComponentsGroups.clear();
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
        return liSPackageStructureMessagePackageComponentsGroups.isRecognized();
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
        if (!liSPackageStructureMessagePackageComponentsGroups.isValid()) {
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
        if (!mdSeqNum.isDecoded()) {
            return Optional.of(mdSeqNum);
        }
        if (!rebroadcastIndicator.isDecoded()) {
            return Optional.of(rebroadcastIndicator);
        }
        if (!emm.isDecoded()) {
            return Optional.of(emm);
        }
        if (!eventTime.isDecoded()) {
            return Optional.of(eventTime);
        }
        if (!contractSymbolIndex.isDecoded()) {
            return Optional.of(contractSymbolIndex);
        }
        if (!mifidExecutionId.isDecoded()) {
            return Optional.of(mifidExecutionId);
        }
        if (!strategyCode.isDecoded()) {
            return Optional.of(strategyCode);
        }
        if (!liSPackageStructureMessagePackageComponentsGroups.isDecoded()) {
            return liSPackageStructureMessagePackageComponentsGroups.failedAt();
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
            case "MdSeqNum" -> Optional.of(mdSeqNum);
            case "RebroadcastIndicator" -> Optional.of(rebroadcastIndicator);
            case "Emm" -> Optional.of(emm);
            case "EventTime" -> Optional.of(eventTime);
            case "ContractSymbolIndex" -> Optional.of(contractSymbolIndex);
            case "MifidExecutionId" -> Optional.of(mifidExecutionId);
            case "StrategyCode" -> Optional.of(strategyCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LisPackageStructureMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(liSPackageStructureMessagePackageComponentsGroups.diffFields(message.liSPackageStructureMessagePackageComponentsGroups));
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
            liSPackageStructureMessagePackageComponentsGroups.toFormattedString(builder, options);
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
        liSPackageStructureMessagePackageComponentsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof LisPackageStructureMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && liSPackageStructureMessagePackageComponentsGroups.equals(message.liSPackageStructureMessagePackageComponentsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, liSPackageStructureMessagePackageComponentsGroups);
    }
}
