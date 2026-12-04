package omi.euronext.optiq.orderentrygateway.sbe.v5_56.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.BookInField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.BookOutTimeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.EmmField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.MsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.OegInFromMeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.OegOutToMemberField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.QuoteReqIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.structs.RfqCounterpartsGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v5_56.types.PrintOptions;

/**
 * Represents the RfqAuditMessage message from the OrderEntryGateway protocol.
 *
 * <p>RFQAuditMessage</p>
 */
public final class RfqAuditMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 59;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Rfq Audit Message";

    /**
     * msgSeqNum
     */
    private final MsgSeqNumField msgSeqNum = new MsgSeqNumField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * bookIn
     */
    private final BookInField bookIn = new BookInField();

    /**
     * bookOUTTime
     */
    private final BookOutTimeField bookOutTime = new BookOutTimeField();

    /**
     * oEGINFromME
     */
    private final OegInFromMeField oegInFromMe = new OegInFromMeField();

    /**
     * oEGOUTToMember
     */
    private final OegOutToMemberField oegOutToMember = new OegOutToMemberField();

    /**
     * quoteReqID
     */
    private final QuoteReqIdField quoteReqId = new QuoteReqIdField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * RFQCounterparts Block
     */
    private final RfqCounterpartsGroups rfqCounterpartsGroups = new RfqCounterpartsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(msgSeqNum, firmId, bookIn, bookOutTime, oegInFromMe, oegOutToMember, quoteReqId, symbolIndex, emm);

    private byte[] buffer;

    private boolean decoded;

    /**
     * msgSeqNum
     *
     * @return the MsgSeqNum field
     */
    public MsgSeqNumField msgSeqNum() {
        return msgSeqNum;
    }

    /**
     * firmID
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * bookIn
     *
     * @return the BookIn field
     */
    public BookInField bookIn() {
        return bookIn;
    }

    /**
     * bookOUTTime
     *
     * @return the BookOutTime field
     */
    public BookOutTimeField bookOutTime() {
        return bookOutTime;
    }

    /**
     * oEGINFromME
     *
     * @return the OegInFromMe field
     */
    public OegInFromMeField oegInFromMe() {
        return oegInFromMe;
    }

    /**
     * oEGOUTToMember
     *
     * @return the OegOutToMember field
     */
    public OegOutToMemberField oegOutToMember() {
        return oegOutToMember;
    }

    /**
     * quoteReqID
     *
     * @return the QuoteReqId field
     */
    public QuoteReqIdField quoteReqId() {
        return quoteReqId;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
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
     * RFQCounterparts Block
     *
     * @return the RfqCounterpartsGroups record
     */
    public RfqCounterpartsGroups rfqCounterpartsGroups() {
        return rfqCounterpartsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + rfqCounterpartsGroups.byteLength() - RfqCounterpartsGroups.MINIMUM_BYTE_LENGTH;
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
        return Optional.ofNullable(bookIn.value());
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
        if (!msgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MsgSeqNumField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!bookIn.parse(data, cursor)) {
            return false;
        }
        cursor += BookInField.BYTE_LENGTH;
        if (!bookOutTime.parse(data, cursor)) {
            return false;
        }
        cursor += BookOutTimeField.BYTE_LENGTH;
        if (!oegInFromMe.parse(data, cursor)) {
            return false;
        }
        cursor += OegInFromMeField.BYTE_LENGTH;
        if (!oegOutToMember.parse(data, cursor)) {
            return false;
        }
        cursor += OegOutToMemberField.BYTE_LENGTH;
        if (!quoteReqId.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteReqIdField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!rfqCounterpartsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += rfqCounterpartsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = msgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = bookIn.encode(data, cursor);
        cursor = bookOutTime.encode(data, cursor);
        cursor = oegInFromMe.encode(data, cursor);
        cursor = oegOutToMember.encode(data, cursor);
        cursor = quoteReqId.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = rfqCounterpartsGroups.encode(data, cursor);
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
        rfqCounterpartsGroups.clear();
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
        return rfqCounterpartsGroups.isRecognized();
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
        if (!rfqCounterpartsGroups.isValid()) {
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
        if (!msgSeqNum.isDecoded()) {
            return Optional.of(msgSeqNum);
        }
        if (!firmId.isDecoded()) {
            return Optional.of(firmId);
        }
        if (!bookIn.isDecoded()) {
            return Optional.of(bookIn);
        }
        if (!bookOutTime.isDecoded()) {
            return Optional.of(bookOutTime);
        }
        if (!oegInFromMe.isDecoded()) {
            return Optional.of(oegInFromMe);
        }
        if (!oegOutToMember.isDecoded()) {
            return Optional.of(oegOutToMember);
        }
        if (!quoteReqId.isDecoded()) {
            return Optional.of(quoteReqId);
        }
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!emm.isDecoded()) {
            return Optional.of(emm);
        }
        if (!rfqCounterpartsGroups.isDecoded()) {
            return rfqCounterpartsGroups.failedAt();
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
            case "MsgSeqNum" -> Optional.of(msgSeqNum);
            case "FirmId" -> Optional.of(firmId);
            case "BookIn" -> Optional.of(bookIn);
            case "BookOutTime" -> Optional.of(bookOutTime);
            case "OegInFromMe" -> Optional.of(oegInFromMe);
            case "OegOutToMember" -> Optional.of(oegOutToMember);
            case "QuoteReqId" -> Optional.of(quoteReqId);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "Emm" -> Optional.of(emm);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RfqAuditMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(rfqCounterpartsGroups.diffFields(message.rfqCounterpartsGroups));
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
            rfqCounterpartsGroups.toFormattedString(builder, options);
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
        rfqCounterpartsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof RfqAuditMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && rfqCounterpartsGroups.equals(message.rfqCounterpartsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, rfqCounterpartsGroups);
    }
}
